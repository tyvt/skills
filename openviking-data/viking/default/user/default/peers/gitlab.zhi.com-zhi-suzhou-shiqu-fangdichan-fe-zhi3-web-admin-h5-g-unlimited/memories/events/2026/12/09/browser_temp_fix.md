# Summary
On 2026-12-09, agent-browser auto-launch failed with 'Failed to create temp profile dir: 文件名、目录名或卷标语法不正确' (os error 123) because TEMP/TMP used the short-name path C:/Users/ADMINI~1/AppData/Local/Temp. The background screenshot job bash-f07df6e32bfa4f8d was cancelled. After setting long-form temp paths (C:/Users/Administrator/AppData/Local/Temp), the browser relaunched successfully at http://127.0.0.1:8098/#/login with session bug7312-hop19-cc910e265cf3.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产监测V3"; cwdSource="workingDirectory"]
✗ Auto-launch failed: Failed to create temp profile dir: 文件名、目录名或卷标语法不正确。 (os error 123)
exit=0
total 3072
drwxrwxrwx 1 Administrators None         0 Dec  9 14:03 .
drwxrwxrwx 1 Administrator  SYSTEM 3145728 Dec  9 14:03 ..

[still running after 120000ms; moved to background job bash-f07df6e32bfa4f8d ("Capture login page screenshot for captcha")]
Collect output with job_output, or stop the command with job_kill. job_kill terminates the whole process tree, including daemons this command started and left attached to it (an adb server, a dev-server watcher); stop such daemons on their own channel first, or start them detached, so a job kill cannot reach them. Daemon-like or long-lived work belongs in run_in_background from the start.
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: The earlier `job_kill` terminated the browser daemon, and re-launch hit a Windows temp-path issue. Let me stop this job and restart cleanly.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: requested cancellation of job bash-f07df6e32bfa4f8d
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: The browser daemon needs a clean restart. The temp-profile error suggests an env issue. Let me diagnose with a minimal command.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产监测V3"; cwdSource="workingDirectory"]
TEMP=C:\Users\ADMINI~1\AppData\Local\Temp
TMP=C:\Users\ADMINI~1\AppData\Local\Temp
TMPDIR=/c/Users/ADMINI~1/AppData/Local/Temp
---sessions---
No active sessions

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: The short-name temp path (`ADMINI~1` with `~`) is likely breaking agent-browser's profile-dir creation. Let me set long-form temp paths and relaunch in a single shell, one command at a time.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产监测V3"; cwdSource="workingDirectory"]
[agent-browser] launched browser
✓
  http://127.0.0.1:8098/#/login?redirect=%2Findex

[still running after 120000ms; moved to background job bash-3c1d8a367f034f01 ("Relaunch browser with long-form temp paths")]...

<!-- MEMORY_FIELDS
{
  "event_name": "browser_temp_fix",
  "goal": "Resolve browser launch failure",
  "summary": "On 2026-12-09, agent-browser auto-launch failed with 'Failed to create temp profile dir: 文件名、目录名或卷标语法不正确' (os error 123) because TEMP/TMP used the short-name path C:/Users/ADMINI~1/AppData/Local/Temp. The background screenshot job bash-f07df6e32bfa4f8d was cancelled. After setting long-form temp paths (C:/Users/Administrator/AppData/Local/Temp), the browser relaunched successfully at http://127.0.0.1:8098/#/login with session bug7312-hop19-cc910e265cf3.",
  "ranges": "11-23",
  "source_extraction_id": "666161337bb04f15abad23213a10134f",
  "version": 1,
  "memory_type": "events"
}
-->