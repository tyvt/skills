---
audit_status: valid
last_checked: 2026-11-26T21:46:58+08:00
verdict_note: C-/Program Files/PowerShell/7/pwsh.exe 存在，PS 7.6.9 记忆属实。
---

# 摘要
# dsh-pwsh-local
DSH local PowerShell execution tool for running pwsh commands in sessions; PowerShell 7.6.9 installed on 2026-11-11.

## Environment and Version
- PowerShell 7.6.9 installed at `C:\Program Files\PowerShell\7\pwsh.exe` on 2026-11-11 from official zip (not MSI), added to PATH.
- Windows PowerShell 5.1.19041.6456 retained at `C:\Windows\System32\WindowsPowerShell\v1.0` untouched.
- DSH resolution order: config `pwshPath` (unset) -> 7.6.9 path -> PATH `pwsh.exe` -> 5.1; new sessions
（本条已做标题级中文化，技术细节保留英文。）

<!-- MEMORY_FIELDS
{
  "category": "程序",
  "name": "dsh_pwsh_local",
  "source_extraction_id": "9e2988b6bbf64d64ab44c4e9b8cd46cc",
  "version": 4,
  "memory_type": "entities"
}
-->
