param([int]$Puerto=8080)
$ErrorActionPreference='Stop'
$projectRoot=Split-Path $PSScriptRoot
Set-Location -LiteralPath $projectRoot
if(-not (Test-Path -LiteralPath 'config\local.properties') -and -not $env:PETCARE_DB_PASSWORD) {
    throw 'Configura config\local.properties usando el ejemplo, o define PETCARE_DB_PASSWORD.'
}
$java17=Join-Path $env:USERPROFILE '.jdks\temurin-17.0.20.1\bin\java.exe'
if(-not (Test-Path -LiteralPath $java17)) { $java17=(Get-Command java -ErrorAction Stop).Source }
if(-not (Test-Path -LiteralPath 'target\petcare-0.0.1-SNAPSHOT.war')) { throw 'Primero compila con .\mvnw.cmd clean verify usando Java 17.' }
& $java17 -jar 'target\petcare-0.0.1-SNAPSHOT.war' "--server.port=$Puerto"
