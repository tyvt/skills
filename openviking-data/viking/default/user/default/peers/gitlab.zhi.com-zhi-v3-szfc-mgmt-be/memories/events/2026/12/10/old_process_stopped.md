# 摘要
On 2026-12-10, port 9213 was owned by PID 21976 running java -jar zhi3-presale/target/zhi3-presale-3.0.0-SNAPSHOT.jar from the worktree. After an initial taskkill attempt failed because MSYS mangled the flags, PowerShell Stop-Process was used and the port became free before repackaging. No hop48 temp scripts or jar.original file were present.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...TCP    0.0.0.0:9213           0.0.0.0:0              LISTENING       21976
  TCP    127.0.0.1:62942        127.0.0.1:9213         TIME_WAIT       0
  TCP    192.168.1.129:9213     192.168.1.10:51274     TIME_WAIT       0
  TCP    [::]:9213              [::]:0                 LISTENING       21976
=== temp scripts ===
=== target jars ===
-rwxrwxrwx 1 Administrators None  5459235 Dec 10 09:00 D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-presale\target\zhi3-presale-3.0.0-SNAPSHOT.jar

[exit code: 0]
...
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
=== PID 21976 cmdline ===
"D:\sdk\apps\temurin21-jdk\21.0.13-9.0\bin\java.exe" -jar zhi3-presale/target/zhi3-presale-3.0.0-SNAPSHOT.jar
=== start scripts in worktree root ===
=== hop48 scripts (Windows TEMP) ===
NONE
=== jar.original ===
NONE

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: Old process is `java -jar zhi3-presale/target/zhi3-presale-3.0.0-SNAPSHOT.jar` (PID 21976). No `jar.original`, no leftover hop48 scripts (already cleaned). Plan: kill the process to release the jar lock → rebuild package → restart → curl verify.

Let me kill PID 21976 and confirm port frees.
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
ERROR: Invalid argument/option - '//PID'.
Type "TASKKILL /?" for usage.
=== port after kill ===
  TCP    0.0.0.0:9213           0.0.0.0:0              LISTENING       21976
  TCP    [::]:9213              [::]:0                 LISTENING       21976

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: MSYS mangled the taskkill flags. Use PowerShell Stop-Process instead.
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
PORT_FREE

[exit code: 0]


<!-- MEMORY_FIELDS
{
  "event_name": "old_process_stopped",
  "goal": "Record process stop",
  "summary": "On 2026-12-10, port 9213 was owned by PID 21976 running java -jar zhi3-presale/target/zhi3-presale-3.0.0-SNAPSHOT.jar from the worktree. After an initial taskkill attempt failed because MSYS mangled the flags, PowerShell Stop-Process was used and the port became free before repackaging. No hop48 temp scripts or jar.original file were present.",
  "ranges": "71-73,75-82",
  "source_extraction_id": "59bb1de78caf4d37acbb85810200745e",
  "version": 1,
  "memory_type": "events"
}
-->