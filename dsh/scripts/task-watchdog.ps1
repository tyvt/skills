<#
.SYNOPSIS
    Long-task watchdog: run a command with forced logging + heartbeat state file.

.DESCRIPTION
    Wraps any command that may take longer than ~1 minute (build, full test suite,
    bulk queries, long orchestration) so it is never silently blocking:

      * writes a JSON state file  .task-state\<Name>.state.json
        { name, pid, startTs, lastHeartbeat, status, logPath, exitCode, endTs }
      * appends all command output to .task-state\<Name>.log
      * every -IntervalSeconds (default 30) prints a heartbeat line
        "[watchdog HH:mm:ss] <Name> running <elapsed>s" and refreshes lastHeartbeat
      * if nothing is heard for -StallSeconds (default 120) prints
        "[watchdog] STALL <Name> no output for <n>s ..."

    Designed to be launched with run_in_background: true so the controller can
    poll it via job_output every ~30s.

.PARAMETER Name
    Task name (used for default log/state file names).

.PARAMETER Command
    The command to execute (a string run via Invoke-Expression, or a scriptblock).

.PARAMETER LogPath
    Log file. Default: .task-state\<Name>.log

.PARAMETER StatePath
    State JSON file. Default: .task-state\<Name>.state.json

.PARAMETER IntervalSeconds
    Heartbeat interval in seconds. Default: 30

.PARAMETER StallSeconds
    Seconds without output/heartbeat before a STALL warning. Default: 120

.EXAMPLE
    pwsh -NoProfile -File .\dsh\scripts\task-watchdog.ps1 -Name demo `
        -Command 'Start-Sleep -Seconds 65; Write-Output done' -IntervalSeconds 10
#>
[CmdletBinding()]
param(
    [Parameter(Mandatory = $true)]
    [string]$Name,

    [Parameter(Mandatory = $true)]
    [string]$Command,

    [string]$LogPath,

    [string]$StatePath,

    [int]$IntervalSeconds = 30,

    [int]$StallSeconds = 120
)

Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'

# ---- resolve defaults -------------------------------------------------------
if ([string]::IsNullOrWhiteSpace($LogPath)) {
    $LogPath = Join-Path (Join-Path (Get-Location) '.task-state') ($Name + '.log')
}
if ([string]::IsNullOrWhiteSpace($StatePath)) {
    $StatePath = Join-Path (Join-Path (Get-Location) '.task-state') ($Name + '.state.json')
}

$logDir = Split-Path -Parent $LogPath
if ($logDir -and -not (Test-Path -LiteralPath $logDir)) {
    New-Item -ItemType Directory -Path $logDir -Force | Out-Null
}
$stateDir = Split-Path -Parent $StatePath
if ($stateDir -and -not (Test-Path -LiteralPath $stateDir)) {
    New-Item -ItemType Directory -Path $stateDir -Force | Out-Null
}

# ---- helpers ----------------------------------------------------------------
function Get-IsoNow { (Get-Date).ToString('o') }

function Write-State {
    param(
        [string]$Status,
        [string]$StartTs,
        [string]$LastHeartbeat,
        [object]$ExitCode,
        [object]$EndTs
    )
    $obj = [ordered]@{
        name          = $Name
        pid           = $PID
        startTs       = $StartTs
        lastHeartbeat = $LastHeartbeat
        status        = $Status
        logPath       = $LogPath
        exitCode      = $ExitCode
        endTs         = $EndTs
    }
    try {
        # atomic-ish: write temp then move
        $tmp = $StatePath + '.tmp'
        ($obj | ConvertTo-Json -Depth 4) | Set-Content -LiteralPath $tmp -Encoding UTF8
        Move-Item -LiteralPath $tmp -Destination $StatePath -Force
    }
    catch {
        Write-Output "[watchdog] WARN state write failed: $($_.Exception.Message)"
    }
}

function Write-Log {
    param([string]$Text)
    try { Add-Content -LiteralPath $LogPath -Value $Text -Encoding UTF8 }
    catch { }
}

# ---- initial state ----------------------------------------------------------
$startTs = Get-IsoNow
$startClock = Get-Date
Write-State -Status 'running' -StartTs $startTs -LastHeartbeat $startTs -ExitCode $null -EndTs $null
Write-Output "[watchdog] $Name started at $startTs (pid=$PID, log=$LogPath)"
Write-Log "[watchdog] $Name started at $startTs (pid=$PID)"

# ---- run command in background, poll with heartbeat -------------------------
$sync = [hashtable]::Synchronized(@{
    LastOutput = (Get-Date)
    Completed  = $false
    ExitCode   = 1
})

# Use a runspace so the child command does not block heartbeat polling.
$ps = [powershell]::Create()
[void]$ps.AddScript({
    param($cmdText, $sync, $logPath)
    $ErrorActionPreference = 'Continue'
    try {
        & {
            # Tee output to log while marking activity
            Invoke-Expression $cmdText 2>&1 | ForEach-Object {
                $line = "$_"
                try { Add-Content -LiteralPath $logPath -Value $line -Encoding UTF8 } catch { }
                Write-Output $line
                $sync.LastOutput = (Get-Date)
            }
        }
        $sync.ExitCode = if ($LASTEXITCODE -ne $null) { $LASTEXITCODE } else { 0 }
    }
    catch {
        Write-Output "[watchdog] CMD ERROR: $($_.Exception.Message)"
        try { Add-Content -LiteralPath $logPath -Value "[watchdog] CMD ERROR: $($_.Exception.Message)" -Encoding UTF8 } catch { }
        $sync.ExitCode = 1
    }
    finally {
        $sync.Completed = $true
    }
}).AddArgument($Command).AddArgument($sync).AddArgument($LogPath) | Out-Null

$asyncHandle = $ps.BeginInvoke()

$lastHeartbeat = Get-Date
$stallWarned = $false

while (-not $sync.Completed) {
    Start-Sleep -Seconds 1

    # emit child stdout that has been captured (best-effort; runspace output is drained at end)
    $now = Get-Date
    $elapsed = [int]($now - $startClock).TotalSeconds

    if (($now - $lastHeartbeat).TotalSeconds -ge $IntervalSeconds) {
        $lastHeartbeat = $now
        Write-State -Status 'running' -StartTs $startTs -LastHeartbeat (Get-IsoNow) -ExitCode $null -EndTs $null
        Write-Output ("[watchdog {0}] {1} running {2}s" -f (Get-Date).ToString('HH:mm:ss'), $Name, $elapsed)
        Write-Log ("[watchdog {0}] running {1}s" -f (Get-Date).ToString('HH:mm:ss'), $elapsed)
    }

    $idle = ($now - $sync.LastOutput).TotalSeconds
    if (-not $stallWarned -and $idle -ge $StallSeconds) {
        $stallWarned = $true
        Write-Output ("[watchdog] STALL {0} no output for {1}s (threshold {2}s) - still running pid {3}" -f $Name, [int]$idle, $StallSeconds, $PID)
        Write-Log ("[watchdog] STALL no output for {0}s" -f [int]$idle)
    }
    elseif ($stallWarned -and $idle -lt $StallSeconds) {
        $stallWarned = $false
    }
}

# drain any remaining stream output from the runspace
try {
    $streamOut = $ps.EndInvoke($asyncHandle)
    foreach ($o in $streamOut) { Write-Output $o }
}
catch {
    Write-Output "[watchdog] WARN drain failed: $($_.Exception.Message)"
}
$ps.Dispose()

# ---- finalize ---------------------------------------------------------------
$endClock = Get-Date
$endTs = Get-IsoNow
$totalElapsed = [int]($endClock - $startClock).TotalSeconds
$exitCode = [int]$sync.ExitCode

if ($exitCode -eq 0) { $finalStatus = 'done' } else { $finalStatus = 'failed' }

Write-State -Status $finalStatus -StartTs $startTs -LastHeartbeat $endTs -ExitCode $exitCode -EndTs $endTs
Write-Output ("[watchdog {0}] {1} {2} exitCode={3} elapsed={4}s" -f $endClock.ToString('HH:mm:ss'), $Name, $finalStatus, $exitCode, $totalElapsed)
Write-Log ("[watchdog {0}] {1} exitCode={2} elapsed={3}s" -f $endClock.ToString('HH:mm:ss'), $finalStatus, $exitCode, $totalElapsed)

# propagate exit code
exit $exitCode
