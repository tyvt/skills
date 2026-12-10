# Agent Browser 会话案例
按日期整理的 agent-browser 会话和验证案例，其中 CLI attachment、job handling、captcha behavior 或 tool guards 影响了浏览器工作。

## 2026-12-01 会话附着
- 由于 CDP keepalive，CLI 在输出后可能挂起；`timeout` 可能在输出刷新前将其终止，因此命令需要后台 job，并尽早调用 `job_output`。
- 在 MSYS Bash 中，`.cmd` wrappers 可能吞掉输出，而原生 `.exe` 可用；daemon 会让 shell 保持附着，因此在一个 shell 中将 open、wait 和 snapshot 串联起来。
- 终止 browser process tree 后需要重新打开会话；静默的 exit code 0 且没有 screenshot，意味着该工具不可用，并阻塞了 commit、push 和 Zentao writeback。

## Bug7153 备注
- 在 bug7153 中，snapshot 后 process 仍保持附着，需要检查状态；`network requests` 可以计数；captcha `0/6=?` 解析为 0；cost limits 可能需要 static evidence。

## 2026-12-07 事件
- 由于 CLI 保持附着，`job_kill` 杀死了 browser daemon；batch commands 可能已经执行，因此应使用 `run_in_background` 并尽早使用 `job_output`，绝不要杀死持有 browser 的 job，并对 stale sessions 使用 `doctor`。
- `job bash-43c6bfd3e2ee4aa2 belongs to another session` 无法接管，并使用固定 session 重新打开；对 nginx 执行 `job_kill` 杀死了已附着的 `nginx.exe`，站点返回 000，随后通过 port probe 以 detached 方式重启 nginx。

## 2026-12-08 和 2026-12-09 运行记录
- 2026-12-08，轻量级的 worktree-scoped CLI check 在 mocking 之前就以 0 退出；timeout 包裹的 sessions 失败，因此 login 在一个 shell 中使用串联的 open 加 snapshot，并配合一个 background job（session v3）。
- captcha gateway 返回 HTTP 429 insufficient_quota（reset 2026-12-09 11:26:04 UTC+8）；GIF captcha 在去除引号后通过 vision 解得，"6" 出现了 verification-code-error 对话框，"1" 成功。
- 2026-12-09，token-guard 将 skill body 截断到前 2500 个字符，并指示在不重新读取的情况下遵循给定步骤；browser commands 生成了 snapshots/evidence，但在 120000ms 后仍保持运行，随后转入 background jobs，并在 output/screenshot capture 后请求 cancellation。

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "agent_browser_session_cases",
  "source_extraction_id": "4777dec1e87b4400836b48ff1bd01732",
  "version": 1,
  "memory_type": "entities"
}
-->