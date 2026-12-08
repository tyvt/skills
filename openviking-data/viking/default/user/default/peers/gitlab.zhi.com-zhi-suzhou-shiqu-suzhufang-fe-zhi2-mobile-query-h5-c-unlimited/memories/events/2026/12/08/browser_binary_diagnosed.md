# Summary
On 2026-12-08, under MSYS the agent-browser shim swallowed output, while directly calling D:\nvm\nodejs\node_modules\agent-browser\bin\agent-browser-win32-x64.exe worked for open and session id; the direct binary was confirmed available and localhost port 8150 returned HTTP 200.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: ...cmd`）吞输出；直接调用 `/d/nvm/nodejs/node_modules/agent-browser/bin/agent-browser-win32-x64.exe` 可正常 `open`/`session id`。会话 `fix-4382d7d38d88` 打开 `http://localhost:8150/#/pages/monthly-report/index` 成功，标题「物业管理信息月报」，但仍是登录页且 `snapshot -i` 无交互元素。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: ...52 | - 禁止 MSYS 下直接调用 `agent-browser` shim；用 `/d/nvm/nodejs/node_modules/agent-browser/bin/agent-browser-win32-x64.exe`。
53 | - 禁止在项目目录落验证截图/临时文件；一律 `$env:TEMP\\zentao-7354\\`，最终清理。
54 | - 禁止未取到图/未给用户确认前 commit/push/禅道回写。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]
-rwxrwxrwx 2 Administrators None 20043776 Nov 19 09:30 D:\nvm\nodejs\node_modules\agent-browser\bin\agent-browser-win32-x64.exe
---
8150=200
---
D:/repository/苏住房防汛C端/.task-state

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "browser_binary_diagnosed",
  "goal": "record browser diagnosis",
  "summary": "On 2026-12-08, under MSYS the agent-browser shim swallowed output, while directly calling D:\\nvm\\nodejs\\node_modules\\agent-browser\\bin\\agent-browser-win32-x64.exe worked for open and session id; the direct binary was confirmed available and localhost port 8150 returned HTTP 200.",
  "ranges": "11-12,33-34,40",
  "source_extraction_id": "99b8e270ecdb4f1bb6158d3e136f1a4e",
  "version": 1,
  "memory_type": "events"
}
-->