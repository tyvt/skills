# agent-browser
agent-browser is the browser automation CLI used by the zhi3 verification workflow on this machine.

## Installation and Config
- CLI version is `agent-browser 0.43.0` and the executable used in the session was `D:/nvm/nodejs/agent-browser.cmd`.
- `C:\Users\Administrator\.agent-browser\config.json` had `executablePath` set to `C:\Program Files (x86)\Microsoft\Edge\Application\msedge.exe` and `ignoreHttpsErrors` set to true.
- Doctor checks passed for CLI version, home and state directories, config JSON, and ffmpeg/libvpx/libx264 encoders; no encryption key and no external browser-provider API keys were set.

## Browser Discovery
- Doctor reported no Chrome binary found and Chrome for Testing CDN unreachable, so browser launch tests failed; stale daemon files were cleaned.
- Running browser processes were traced to `D:\ungoogled-chromium\App\chrome.exe`.

## Usage Constraints
- Snapshot commands hung and sessions became wedged when CLI commands were split across parent bash jobs.
- A browser daemon died when its parent bash command ended; opening, waiting, snapshotting, and follow-up steps must run in one bash invocation or a single background job.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "tool",
  "name": "agent_browser",
  "source_extraction_id": "95a68cbbd9cd4929882bb47936ead08a",
  "version": 1,
  "memory_type": "entities"
}
-->