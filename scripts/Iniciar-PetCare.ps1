param(
    [string]$Xampp = 'C:\xampp',
    [ValidateRange(1, 65535)][int]$Puerto = $(if ($env:SERVER_PORT) { $env:SERVER_PORT } elseif ($env:PETCARE_PORT) { $env:PETCARE_PORT } else { 8080 }),
    [string]$JavaHome = $env:JAVA_HOME
)

$ErrorActionPreference = 'Stop'

if ($JavaHome) {
    if (-not (Test-Path -LiteralPath (Join-Path $JavaHome 'bin/javac.exe'))) {
        throw 'JavaHome debe apuntar a la carpeta de un JDK 17 o posterior.'
    }
    $env:JAVA_HOME = $JavaHome
}

function Test-PuertoMySql([int]$PuertoMySql) {
    $cliente = New-Object System.Net.Sockets.TcpClient
    try {
        $conexion = $cliente.BeginConnect('127.0.0.1', $PuertoMySql, $null, $null)
        if (-not $conexion.AsyncWaitHandle.WaitOne(500)) { return $false }
        $cliente.EndConnect($conexion)
        return $true
    } catch [System.Net.Sockets.SocketException] {
        return $false
    } finally {
        $cliente.Dispose()
    }
}

$mavenOptsOriginal = $env:MAVEN_OPTS
Push-Location -LiteralPath (Split-Path $PSScriptRoot)
try {
    if ($env:PETCARE_DB_HOST -and $env:PETCARE_DB_HOST -notin @('localhost', '127.0.0.1')) {
        throw 'Este script prepara XAMPP local. Usa PETCARE_DB_HOST=127.0.0.1 o elimina esa variable.'
    }

    $puertoMySql = 3306
    if ($env:PETCARE_DB_PORT -and (-not [int]::TryParse($env:PETCARE_DB_PORT, [ref]$puertoMySql) -or
            $puertoMySql -lt 1 -or $puertoMySql -gt 65535)) {
        throw 'PETCARE_DB_PORT debe ser un puerto entre 1 y 65535.'
    }
    $baseDatos = if ($env:PETCARE_DB_NAME) { $env:PETCARE_DB_NAME } else { 'petcare_agenda' }
    if ($baseDatos -notmatch '\A[a-zA-Z0-9_]{1,64}\z' -or $baseDatos -ieq 'petcare_agenda_pruebas') {
        throw 'PETCARE_DB_NAME debe usar letras, numeros o guion bajo y ser distinta de petcare_agenda_pruebas.'
    }

    $mysql = Join-Path $Xampp 'mysql\bin\mysql.exe'
    $servidor = Join-Path $Xampp 'mysql\bin\mysqld.exe'
    $config = Join-Path $Xampp 'mysql\bin\my.ini'
    $panel = Join-Path $Xampp 'xampp-control.exe'
    foreach ($archivo in @($mysql, $servidor, $config, $panel)) {
        if (-not (Test-Path -LiteralPath $archivo -PathType Leaf)) {
            throw "No se encontro $archivo. Indica la carpeta de XAMPP con -Xampp."
        }
    }

    if (-not (Test-PuertoMySql $puertoMySql)) {
        Write-Host "Iniciando MySQL de XAMPP en el puerto $puertoMySql..."
        $argumentos = @(('--defaults-file="' + $config + '"'), '--standalone', "--port=$puertoMySql")
        $proceso = Start-Process -FilePath $servidor -ArgumentList $argumentos -WorkingDirectory $Xampp -WindowStyle Hidden -PassThru
        $limite = (Get-Date).AddSeconds(30)
        while (-not (Test-PuertoMySql $puertoMySql)) {
            if ($proceso.HasExited -or (Get-Date) -ge $limite) {
                throw "MySQL no arranco en el puerto $puertoMySql. Revisa el registro en la carpeta mysql\data de XAMPP."
            }
            Start-Sleep -Milliseconds 500
        }
    } else {
        Write-Host "El puerto $puertoMySql ya esta abierto. Verificando la conexion MySQL existente..."
    }

    if (-not (Get-Process -Name 'xampp-control' -ErrorAction SilentlyContinue)) {
        Start-Process -FilePath $panel -WorkingDirectory $Xampp -WindowStyle Hidden
    }

    Write-Host 'Preparando las bases de PetCare y de pruebas...'
    $usuario = if ($env:PETCARE_DB_USER) { $env:PETCARE_DB_USER } else { 'root' }
    $sql = Get-Content -LiteralPath (Join-Path $PSScriptRoot 'crear-base.sql') -Raw
    if ($baseDatos -ine 'petcare_agenda') {
        $sql += "`nCREATE DATABASE IF NOT EXISTS ``$baseDatos`` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;"
    }

    $claveAnterior = $env:MYSQL_PWD
    try {
        $env:MYSQL_PWD = $env:PETCARE_DB_PASSWORD
        $sql | & $mysql '--no-defaults' '--protocol=TCP' '--host=127.0.0.1' "--port=$puertoMySql" "--user=$usuario" '--connect-timeout=5' '--batch'
        if ($LASTEXITCODE -ne 0) {
            throw 'No se pudieron preparar las bases. Revisa el puerto y las variables PETCARE_DB_USER y PETCARE_DB_PASSWORD.'
        }
    } finally {
        $env:MYSQL_PWD = $claveAnterior
    }

    Write-Host 'Ejecutando Maven clean install, incluidas las pruebas...'
    & .\mvnw.cmd clean install | Tee-Object -Variable salidaMaven
    if ($LASTEXITCODE -ne 0 -and
            ($salidaMaven -match 'PKIX path building failed|certificate_unknown') -and
            $mavenOptsOriginal -notmatch 'javax\.net\.ssl\.trustStore') {
        Write-Host 'Maven no confia en el certificado recibido. Reintentando con los certificados de Windows...'
        $env:MAVEN_OPTS = "$mavenOptsOriginal -Djavax.net.ssl.trustStoreType=Windows-ROOT -Djavax.net.ssl.trustStore=NONE".Trim()
        & .\mvnw.cmd -U clean install
    }
    if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

    Write-Host "Iniciando PetCare en http://localhost:$Puerto ..."
    & .\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--server.port=$Puerto"
    exit $LASTEXITCODE
} catch {
    Write-Error -Message $_.Exception.Message -ErrorAction Continue
    exit 1
} finally {
    $env:MAVEN_OPTS = $mavenOptsOriginal
    Pop-Location
}
