# Summary
2026-12-12，github.com-tyvt-skills 核查无后台 job 后，复用 $env:TEMP\mempipe-hop27-probe.ps1（硬编码 parentPid=10472、8 tick×30s）启动只读 watchdog 后台 job pwsh-8ce05704e0394509，并按约半分钟交替 timeout 监听 TICK1–3（17:10:29→17:11:29）：父/子进程均存活、done-dry=56/done-run=23、state 停在扬州存量房/idx23/hb17:08:50/writtenTotal329；因心跳冻结约 2.6 分钟，转而核查子进程 CPU/respawn 与 OV search 活动以排除假死；全程仅只读监护，未重跑、未另起写进程。
# 2026-12-12 (Saturday) ChatLog:
**user [peer=github.com-tyvt-skills]**: (no background jobs)
...
**user [peer=github.com-tyvt-skills]**: PROBE EXISTS: C:\Users\ADMINI~1\AppData\Local\Temp\mempipe-hop27-probe.ps1
$ErrorActionPreference='SilentlyContinue'
$state="$env:TEMP\mempipe-expand-batch3.state.json"
$dd="$env:TEMP\mempipe-expand-batch3.done-dry.txt"
$dr="$env:TEMP\mempipe-expand-batch3.done-run.txt"
$parentPid=10472
for($i=1;$i -le 8;$i++){
  $ts=Get-Date -Format 'HH:mm:ss'
  $parentAlive=[bool](Get-Process -Id $parentPid -ErrorAction SilentlyContinue)
  $child=Get-CimInstance Win32_Process | Where-Object { $_.ParentProcessId -eq $parentPid -and $_.Name -match 'python' } | Select-Object -First 1
  $childAlive=[bool]$child
  $childCmd=''
  if($childAlive){ $childCmd=$child.CommandLine }
  $ddN=@(Get-Content -LiteralPath $dd -Encoding UTF8 -ErrorAction SilentlyContinue).Count
  $drN=@(Get-Content -LiteralPath $dr -Encoding UTF8 -ErrorAction SilentlyContinue).Count
  $st='NO_STATE'
  if(Test-Path $state){ $st=(Get-Content -LiteralPath $state -Raw -Encoding UTF8) }
  "{0} TICK {1}/8 parentAlive={2} childAlive={3} done-dry={4} done-run={5}" -f $ts,$i,$parentAlive,$childAlive,$ddN,$drN
  "    state=$st"
  if($childCmd){ "    childCmd=$childCmd" }
  if($i -lt 8){ Start-Sleep -Seconds 30 }
}
"WATCH_DONE"
=== NOW ===
2026-12-12 17:10:26
**assistant [peer=github.com-tyvt-skills]**: The probe is intact (8 ticks × 30s, parentPid=10472). Starting it as a background watchdog job.
**user [peer=github.com-tyvt-skills]**: started background job pwsh-8ce05704e0394509
**assistant [peer=github.com-tyvt-skills]**: Watchdog job `pwsh-8ce05704e0394509` started. I'll monitor with alternating timeouts per doc §8. First read:
**user [peer=github.com-tyvt-skills]**: 17:10:29 TICK 1/8 parentAlive=True childAlive=True done-dry=56 done-run=23
    state={"phase":"run","status":"running","repo":"扬州存量房","idx":23,"total":55,"heartbeatAt":"2026-12-12T17:08:50.6795378+08:00","writtenTotal":329}

    childCmd="C:\Program Files\Python310\python.exe" scripts\memory-pipeline\extract_decisions.py --only 扬州存量房 --wait
17:10:59 TICK 2/8 parentAlive=True childAlive=True done-dry=56 done-run=23
    state={"phase":"run","status":"running","repo":"扬州存量房","idx":23,"total":55,"heartbeatAt":"2026-12-12T17:08:50.6795378+08:00","writtenTotal":329}

    childCmd="C:\Program Files\Python310\python.exe" scripts\memory-pipeline\extract_decisions.py --only 扬州存量房 --wait
[status: running]
**assistant [peer=github.com-tyvt-skills]**: TICK 1–2: parent/child alive, single writer, done-run=23. 扬州存量房 `--wait` heartbeat frozen ~2min — normal per doc §8 (slow repo). Continue monitoring:
**user [peer=github.com-tyvt-skills]**: 17:11:29 TICK 3/8 parentAlive=True childAlive=True done-dry=56 done-run=23
    state={"phase":"run","status":"running","repo":"扬州存量房","idx":23,"total":55,"heartbeatAt":"2026-12-12T17:08:50.6795378+08:00","writtenTotal":329}

    childCmd="C:\Program Files\Python310\python.exe" scripts\memory-pipeline\extract_decisions.py --only 扬州存量房 --wait
[status: running]
**assistant [peer=github.com-tyvt-skills]**: TICK 3: heartbeat frozen ~2.6min at 扬州存量房. Per §8 I need to verify it's not a false freeze — checking child CPU/respawn and OV search activity.

<!-- MEMORY_FIELDS
{
  "event_name": "只读watchdog监护启动",
  "goal": "只读监护启动",
  "summary": "2026-12-12，github.com-tyvt-skills 核查无后台 job 后，复用 $env:TEMP\\mempipe-hop27-probe.ps1（硬编码 parentPid=10472、8 tick×30s）启动只读 watchdog 后台 job pwsh-8ce05704e0394509，并按约半分钟交替 timeout 监听 TICK1–3（17:10:29→17:11:29）：父/子进程均存活、done-dry=56/done-run=23、state 停在扬州存量房/idx23/hb17:08:50/writtenTotal329；因心跳冻结约 2.6 分钟，转而核查子进程 CPU/respawn 与 OV search 活动以排除假死；全程仅只读监护，未重跑、未另起写进程。",
  "ranges": "50,82-101",
  "source_extraction_id": "203ed604721441ceb04b983ac5f979db",
  "version": 1,
  "memory_type": "events"
}
-->