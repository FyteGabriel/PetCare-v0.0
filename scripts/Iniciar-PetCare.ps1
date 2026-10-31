param([int]$Puerto = 8080)
$ErrorActionPreference = 'Stop'
$projectRoot = Split-Path $PSScriptRoot
Set-Location -LiteralPath $projectRoot

if (-not (Test-Path -LiteralPath 'config/local.properties') -and -not $env:PETCARE_DB_USER) {
    throw 'Copia config/local.properties.example a config/local.properties y configura MySQL.'
}

if ($env:JAVA_HOME) {
    $java = Join-Path $env:JAVA_HOME 'bin/java.exe'
    if (-not (Test-Path -LiteralPath $java)) { throw 'JAVA_HOME no apunta a un JDK válido.' }
} else {
    $java = (Get-Command java -ErrorAction Stop).Source
}

if (-not (Test-Path -LiteralPath 'target/petcare-0.0.1-SNAPSHOT.war')) {
    throw 'Primero ejecuta .\mvnw.cmd clean verify con Java 17.'
}
& $java -jar 'target/petcare-0.0.1-SNAPSHOT.war' "--server.port=$Puerto"
