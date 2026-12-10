# agent-browser（实体记录）
agent-browser is a CLI browser-automation tool that drives Chrome/Edge over CDP; version 0.43.0 was used in this harness.

## Session Management
- Use a named session with `--restore` on every command; the default unnamed session relaunches and drifts, causing session loss.
- On first run `--restore` may print `restore: missing` because no saved state exists yet; the named session still renders pages correctly.

## Process And Output Handling
- agent-browser runs a daemon that keeps the browser attached, so commands appear to hang and are moved to background jobs; do not kill those jobs, because killing them also kills the daemon/browser tree and loses session state (later commands report "Unknown ref" for prior refs).
- Piping output to `head` causes the hang and `timeout` swallows output; redirect command output to a file and read it back, batching all steps in one bounded command.
- An idle/drifting daemon/browser can open an msn.cn new tab showing an Edge first-run "微软重视您的隐私" privacy dialog; this is a documented failure mode.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited",
  "category": "tool",
  "name": "agent_browser",
  "source_extraction_id": "dfdac9cfa7e349d480100d7d55313988",
  "version": 1,
  "memory_type": "entities"
}
-->