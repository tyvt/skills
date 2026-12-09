- Invoke `cmd.exe /c "agent-browser ..."`; direct MSYS execution returns 126.
- For large pages with external requests, open a blank page, abort fetch/XHR via network routing, then navigate to the URL; opening with the URL never becomes idle.
- Pass `--session` separately from an independent shell for each browser command.
- Do not kill browser jobs because killing the daemon breaks CDP sessions.
- Use full-page screenshots for frontend verification evidence; use viewport screenshots when hover tooltips would be lost because `--full` can omit them.
- Save screenshots under `$env:TEMP`, reference them with normalized forward-slash absolute paths, and do not delete them before user confirmation.

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-fund",
  "topic": "agent_browser_workflow",
  "source_extraction_id": "624cfc720b04467c8385c3ef3c911067",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "preferences"
}
-->