# Summary
On 2026-12-09, agent-browser doctor reported version 0.43.0, no Chrome binary, Chrome for Testing CDN unreachable, and failed browser launch tests; running Chrome processes were traced to `D:\ungoogled-chromium\App\chrome.exe`.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: agent-browser commands return empty — likely a broken session. Let me check with doctor.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产监测V3"; cwdSource="workingDirectory"]
EXIT=0
=== sessions ===

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: agent-browser returns empty output for all commands. Let me diagnose the CLI itself.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产监测V3"; cwdSource="workingDirectory"]
D:/nvm/nodejs/agent-browser.cmd
=== version ===
agent-browser 0.43.0
=== help ===

agent-browser - fast browser automation CLI for AI agents

Usage: agent-browser <command> [args] [options]

Unknown commands exit with status 1, including when help is requested.

Start here (for AI agents):
  agent-browser skills get core

  Skills ship with the CLI (always version-matched) and include workflow
  patterns, ref/selector usage, and copy-paste examples. Prefer this over
  guessing commands from flag docs alone. The core guide routes to its
  references for detail; --full prints all of them at once. Specialized
  skills cover Electron apps, Slack, exploratory testing, protected Vercel

[exit code: 0]
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: Browser daemon appears wedged. Let me diagnose Chrome processes and try restarting the daemon.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产监测V3"; cwdSource="workingDirectory"]
=== chrome procs ===
chrome.exe                   36268 Console                    1    728,904 K
chrome.exe                   21908 Console                    1     59,308 K
chrome.exe                   15016 Console                    1     39,048 K
chrome.exe                    2232 Console                    1     23,284 K
chrome.exe                   30304 Console                    1     58,352 K
chrome.exe                   35276 Console                    1    242,168 K
chrome.exe                   36348 Console                    1    695,216 K
chrome.exe                   38128 Console                    1    438,776 K
chrome.exe                   18184 Console                    1    308,144 K
chrome.exe                   19424 Console                    1    138,996 K
=== agent-browser help commands ===
  agent-browser skills get core
  Skills ship with the CLI (always version-matched) and include workflow
  skills cover Electron apps, Slack, exploratory testing, protected Vercel
  skills [list]                List available skills
  skills get core              Core usage guide (overview + common patterns)
  skills get core --full       Include full command reference and templates
  skills get core --ref <ref>  Load one reference, e.g. --ref commands
  skills get <name>            Load a specialized skill (electron, slack, ...)
  skills path [name]           Print skill directory path
  close [--all]              Close browser (--all closes every session)
  har <start|stop> [path]
  tab [new|list|close|<n>]   Manage tabs
  trace stop [path]          Stop and save Chrome DevTools trace
  profiler start|stop [path] Record Chrome DevTools profile
  record stop                Stop and save video
  stream disable             Stop runtime WebSocket streaming
  react renders stop [--json] Stop and print render profile
                              --bail stops on first error (default: continue all)
  dashboard stop             Stop the dashboard server
  --namespace <name>         Isolate daemon sockets and restore-state directories
=== doctor raw ===
agent-browser doctor

Environment
  pass  CLI version 0.43.0 (windows x86_64)
  pass  Home directory C:\Users\Administrator
  pass  State and socket directory C:\Users\Administrator\.agent-browser
  info  Disk free check unavailable on this platform

Chrome
  fail  No Chrome binary found
        fix: agent-browser install
  info  1 Chrome profile(s) at C:\Users\Administrator\AppData\Local\Google\Chrome\User Data

Recording
  pass  ffmpeg version 8.0.1-essentials_build-www.gyan.dev at D:\ffmpeg-8.0.1-essentials_build\bin\ffmpeg.exe
  pass  libvpx (.webm) and libx264 (.mp4) encoders available

Daemons
  warn  Cleaned stale files: t3230v2-cc910e265cf3 (process gone)
  warn  Cleaned stale files: task3230-cc910e265cf3 (process gone)
  pass  Session backtest-metrics-e818a43c00ed (pid 36488)

Config
  pass  C:\Users\Administrator\.agent-browser\config.json (valid JSON)

Security
  info  No encryption key set (will be auto-generated on first auth save)
        fix: export AGENT_BROWSER_ENCRYPTION_KEY=$(openssl rand -hex 32)

Providers
  info  Browserless: BROWSERLESS_API_KEY not set
  info  Browserbase: BROWSERBASE_API_KEY not set
  info  Browser Use: BROWSER_USE_API_KEY not set
  info  Kernel: KERNEL_API_KEY not set
  info  AgentCore: no AWS credentials in env (AWS_ACCESS_KEY_ID / AWS_PROFILE)
  info  AI_GATEWAY_API_KEY not set (chat command disabled)
        fix: export AI_GATEWAY_API_KEY=gw_...

Network
  info  TLS roots: built-in Mozilla roots
  fail  Chrome for Testing CDN unreachable after 3009ms: error sending request for url (https://googlechromelabs.github.io/chrome-for-testing/last-known-good-versions-with-downloads.json)
        fix: check network connectivity / firewall / proxy settings

Launch test
  fail  Browser launch failed: Chrome not found. Checked:
  - agent-browser cache: C:\Users\Administrator\.agent-browser\browsers
  - System Chrome installations
  - Puppeteer browser cache
  - Playwright browser cache
Run `agent-browser install` to download Chrome, or use --executable-path.
        fix: agent-browser install   # or check --debug output

Summary: 7 pass, 2 warn, 3 fail

tip: Run with --fix to attempt repairs.
DOCTOR_EXIT=1

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: The browser daemon dies because agent-browser can't locate Chrome. Let me find the actual Chrome binary and pass it explicitly.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产监测V3"; cwdSource="workingDirectory"]
=== from process ===
D:\ungoogled-chromium\App\chrome.exe  
D:\ungoogled-chromium\App\chrome.exe  
D:\ungoogled-chromium\App\chrome.exe  

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "browser_launch_failed",
  "goal": "Diagnose browser launch failure",
  "summary": "On 2026-12-09, agent-browser doctor reported version 0.43.0, no Chrome binary, Chrome for Testing CDN unreachable, and failed browser launch tests; running Chrome processes were traced to `D:\\ungoogled-chromium\\App\\chrome.exe`.",
  "ranges": "39-47,102-137",
  "source_extraction_id": "95a68cbbd9cd4929882bb47936ead08a",
  "version": 1,
  "memory_type": "events"
}
-->