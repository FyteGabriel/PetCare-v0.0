param([int]$Puerto = 8080)
$ErrorActionPreference = 'Stop'
Set-Location -LiteralPath (Split-Path $PSScriptRoot)

$java = if ($env:JAVA_HOME) { Join-Path $env:JAVA_HOME 'bin/java.exe' } else { 'java' }
& .\mvnw.cmd '-DskipTests' package
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

& $java -jar 'target/petcare-0.0.1-SNAPSHOT.war' "--server.port=$Puerto"
exit $LASTEXITCODE
