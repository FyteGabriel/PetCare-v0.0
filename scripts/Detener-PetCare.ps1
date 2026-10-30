$ErrorActionPreference='Stop'
$projectRoot=Split-Path $PSScriptRoot
$pidFile=Join-Path $projectRoot 'target\petcare-local.pid'
if(-not (Test-Path -LiteralPath $pidFile)) {
    Write-Host 'Si iniciaste PetCare desde una consola, detén esa ejecución con Ctrl+C.'
    return
}
$petcareProcessId=[int](Get-Content -LiteralPath $pidFile -Raw)
$processInfo=Get-CimInstance Win32_Process -Filter "ProcessId=$petcareProcessId"
$warPath=Join-Path $projectRoot 'target\petcare-0.0.1-SNAPSHOT.war'
if($processInfo -and $processInfo.CommandLine.IndexOf($warPath,[StringComparison]::OrdinalIgnoreCase) -ge 0) {
    Stop-Process -Id $petcareProcessId
    Remove-Item -LiteralPath $pidFile
    Write-Host 'PetCare detenido. La información sigue guardada en MariaDB.'
} elseif(-not $processInfo) {
    Remove-Item -LiteralPath $pidFile
    Write-Host 'PetCare ya estaba detenido.'
} else {
    throw 'El identificador corresponde a otro proceso. No se ha detenido.'
}
