<#
Stop all backend services that were started with start.ps1. Uses service_pids.json.
Run this from repository root.
#>

$pidFile = Join-Path $PSScriptRoot 'service_pids.json'
if (Test-Path $pidFile) {
    try {
        $json = Get-Content $pidFile -Raw | ConvertFrom-Json
        foreach ($prop in $json.PSObject.Properties) {
            $id = $prop.Value
            Write-Output "Stopping $($prop.Name) PID $id"
            try { Stop-Process -Id $id -Force -ErrorAction SilentlyContinue } catch {}
        }
        Remove-Item $pidFile -Force
        Write-Output "Stopped processes and removed $pidFile"
    } catch {
        Write-Warning "Failed to read/stop from ${pidFile}: $_"
    }
} else {
    Write-Output "No ${pidFile} found - attempting to free known ports as fallback"
    $ports = 8080,8081,8086,8087,8088,8761
    foreach ($p in $ports) {
        $pids = Get-NetTCPConnection -LocalPort $p -ErrorAction SilentlyContinue | Select-Object -ExpandProperty OwningProcess -Unique
        if ($pids) {
            foreach ($pid in $pids) {
                Write-Output "Stopping PID $pid on port $p"
                try { Stop-Process -Id $pid -Force -ErrorAction SilentlyContinue } catch {}
            }
        }
    }
}
