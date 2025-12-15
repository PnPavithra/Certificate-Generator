<#
Start all backend services in order and save PIDs to service_pids.json.
Run this from the repository root (where this script lives).
#>

$services = @(
    @{ name='EurekaServer'; path='EurekaServer' },
    @{ name='StudentService'; path='StudentService' },
    @{ name='CertificateService'; path='CertificateService' },
    @{ name='EmailService'; path='EmailService' },
    @{ name='PDFGeneratorService'; path='PDFGeneratorService' },
    @{ name='APIGateway'; path='APIGateway' }
)

$pidFile = Join-Path $PSScriptRoot 'service_pids.json'
$pids = @{}

Write-Output "Starting services..."
foreach ($s in $services) {
    $wd = Join-Path $PSScriptRoot $s.path
    $mvn = Join-Path $wd 'mvnw.cmd'
    if (-not (Test-Path $mvn)) {
        Write-Warning "mvnw.cmd not found in $wd - skipping $($s.name)"
        continue
    }

    Write-Output "Starting $($s.name) in $wd"
    $proc = Start-Process -FilePath $mvn -ArgumentList 'spring-boot:run' -WorkingDirectory $wd -PassThru -WindowStyle Minimized
    if ($proc) { $pids[$s.name] = $proc.Id }
    Start-Sleep -Seconds 6
}

$pids | ConvertTo-Json | Out-File -FilePath $pidFile -Encoding UTF8
Write-Output "Started services. PIDs written to $pidFile"
