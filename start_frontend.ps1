<#
Start a simple static server for the Frontend folder. Tries Python's http.server if available,
otherwise opens index.html in the default browser.
Run from repository root.
#>

$frontendDir = Join-Path $PSScriptRoot 'Frontend'
$pidFile = Join-Path $PSScriptRoot 'frontend_pid.txt'

# Try python, python3, or py launcher
$pyCmd = (Get-Command python -ErrorAction SilentlyContinue) 
if (-not $pyCmd) { $pyCmd = (Get-Command python3 -ErrorAction SilentlyContinue) }
if (-not $pyCmd) { $pyCmd = (Get-Command py -ErrorAction SilentlyContinue) }

if ($pyCmd) {
    $py = $pyCmd.Source
    Write-Output "Starting Python HTTP server in $frontendDir on port 5500 using $($pyCmd.Name)"
    if ($pyCmd.Name -eq 'py') {
        $args = '-3','-m','http.server','5500'
    } else {
        $args = '-m','http.server','5500'
    }
    $proc = Start-Process -FilePath $py -ArgumentList $args -WorkingDirectory $frontendDir -PassThru -WindowStyle Minimized
    if ($proc) { $proc.Id | Out-File -FilePath $pidFile -Encoding ASCII; Write-Output "Server PID $($proc.Id) written to $pidFile" }
    Write-Output "Open http://localhost:5500 in your browser"
} else {
    Write-Warning "Python not found - opening index.html directly (may block Fetch due to file:// origin)."
    $index = Join-Path $frontendDir 'index.html'
    if (Test-Path $index) {
        Start-Process $index
    } else {
        Write-Warning "index.html not found in ${frontendDir}"
    }
}
