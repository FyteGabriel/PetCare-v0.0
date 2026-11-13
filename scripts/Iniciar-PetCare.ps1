param([int]$Puerto = 8080)
$ErrorActionPreference = 'Stop'
Set-Location -LiteralPath (Split-Path $PSScriptRoot)

$java = if ($env:JAVA_HOME) { Join-Path $env:JAVA_HOME 'bin/java.exe' } else { 'java' }
$war = 'target/petcare-0.0.1-SNAPSHOT.war'
if (-not (Test-Path -LiteralPath $war)) {
    throw 'Primero ejecuta Maven package con Java 17.'
}

& $java -jar $war "--server.port=$Puerto"
