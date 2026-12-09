# agent-browser
A browser automation CLI used for login, navigation, snapshots, and screenshots during local H5 UI validation.

## Session Behavior
- When the daemon is not running, each command starts a new instance, so page state, focus, and refs do not persist across calls.
- Use one persistent daemon instance for multi-step flows to preserve login and navigation state.

## Diagnostics
- Run `agent-browser doctor` first when a command fails, such as Unknown command, Failed to connect, a stale daemon, or missing Chrome.
- `doctor --fix` also performs destructive repairs.
- Observed sessions include zt-login and zt-nav2.

## Refs and Tabs
- Element refs (@eN) belong to the tab active when the snapshot ran, so snapshot again after page changes.
- Tab labels are never auto-generated and must be unique within a session.
- The daemon socket dir is C:\Users\Administrator\.agent-browser.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "browser_automation_tool",
  "name": "agent_browser",
  "source_extraction_id": "5d7bc798b2bc4f2daef15948b5cc5e58",
  "version": 1,
  "memory_type": "entities"
}
-->