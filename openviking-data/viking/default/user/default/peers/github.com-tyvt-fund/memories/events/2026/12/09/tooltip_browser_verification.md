# Summary
On 2026-12-09, because the change affected the generated HTML tooltip, the frontend verification gate required real-browser evidence. The assistant planned a small HTML with a synthetic buy point carrying the 回撤加码 (drawdown add-on) detail and started regenerating the real report HTML in the background for verification; a first watchdog-based attempt failed, so regeneration was restarted via bash. The gate remained pending at handoff.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: Tests pass (23/23). The change affects the generated HTML tooltip, so per the frontend verification gate I need real-browser evidence. Let me find how the report HTML is generated first.
...
**assistant [peer=github.com-tyvt-fund]**: Tests pass. For the required browser evidence, I'll generate a small HTML with a synthetic buy point carrying the 回撤加码 detail, then verify the tooltip in a real browser. Let me check the test helper to build a valid frame.
...
**assistant [peer=github.com-tyvt-fund]**: Given cost pressure, I'll regenerate the real report (data is local) in a background job with watchdog, then verify in browser. First checking run cost.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
---data cache---
total 13136
drwxrwxrwx 1 Administrators None     4096 Dec  9 09:56 .
drwxrwxrwx 1 Administrators None     4096 Dec  7 17:05 ..
-rwxrwxrwx 1 Administrators None     7128 Dec  6 09:50 break_even.md
-rwxrwxrwx 1 Administrators None 13353517 Dec  9 09:56 trade_inception_present.html
-rwxrwxrwx 1 Administrators None    73919 Dec  9 09:56 trade_inception_present.md
-rwxrwxrwx 1 Administrators None     6797 Dec  9 09:56 trade_inception_present_advice.json
---panels source---
246:def get_panels():

[exit code: 0]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
D:/repository/skills/dsh/scripts/task-watchdog.ps1
---get_panels---
def get_panels():
    global _PANELS
    if _PANELS is None:
        _PANELS = BacktestPanels()
    return _PANELS

def _attach_dt(work, date_col="date"):
    work = work.copy()
    if date_col == "date_only":
        work["_dt"] = pd.to_datetime(work["date_only"])
    else:
        work["_dt"] = pd.to_datetime(work[date_col])
    return work

def _filter_by_range(work, date_range: BacktestRange, date_col="date"):
    work = _attach_dt(work, date_col)
    mask = pd.Series(True, index=work.index)
    if date_range.start_ts is not None:
        mask &= work["_dt"] >= date_range.start_ts
    if date_range.end_ts is not None:
        mask &= work["_dt"] <= date_range.end_ts
    return work.loc[mask]

def _resolve_raw_buy_mask(panel, sample, buy_fn=None, buy_mask_fn=None):
    """原始买入掩码（不应用冷却期）。"""
    if buy_mask_fn is not None:
        mask = buy_mask_fn(panel)

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: Starting report regeneration in background with the watchdog for observability.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
started background job bash-3a1efb736bb24806 ("Start report regeneration with 30s watchdog heartbeat")
**assistant [peer=github.com-tyvt-fund]**: Job started. While it runs, let me load the agent-browser skill so I know the exact CLI for the verification step.
**user [peer=github.com-tyvt-fund]**: <skill_content name="agent-browser">
<skill_resources>
Base directory for this skill: C:\Users\Administrator\.dsh\skills\agent-browser
Resolve relative paths mentioned by this skill against the base directory before using them. Load referenced resources only as needed.
</skill_resources>

<skill_instructions>
# agent-browser

Fast browser automation CLI for AI agents. Chrome/Chromium via CDP with accessibility-tree snapshots and compact `@eN` element refs.

Install: `npm i -g agent-browser && agent-browser install`

## Start here

This file is a discovery stub, not the usage guide. Before running any `agent-browser` command, load the actual workflow content from the CLI:

```bash
agent-browser skills get core             # start here: the loop, waits, common tasks, troubleshooting
```

The core guide ends with a table of references to load for detailed commands and flags. Use `agent-browser skills get core --full` only when you need every reference at once; it is several times larger.

The CLI serves skill content that matches the installed version. This stub cannot change between releases, which is why it only points at `skills get core`.

## Specialized skills

Load a specialized skill when the task falls outside browser web pages:

```bash
agent-browser skills get electron          # Electron desktop apps (VS Code, Slack, Discord, Figma, ...)
agent-browser skills get slack             # Slack workspace automation
agent-browser skills get dogfood           # Exploratory testing / QA / bug hunts
agent-browser skills get derive-client     # Record a HAR, derive a standalone API client for a site
agent-browser skills get webmcp-gen        # Build and validate WebMCP tools for a page
agent-browser skills get modern-web-guidance  # Apply Modern Web Guidance, then verify the page
agent-browser skills get vercel-sandbox    # agent-browser inside Vercel Sandbox microVMs
agent-browser skills get protected-vercel-deployments  # Access protected Vercel deployments
agent-browser skills get agentcore         # AWS Bedrock AgentCore cloud browsers
```

Run `agent-browser skills list` to see everything available on the installed version.

## Screenshots (verification)

- Default `agent-browser screenshot [path]` captures only the **viewport** (what is on screen), not content below the fold or outside the visible window.
- For **frontend verification evidence** (bugs, UI fixes, deploy checks), always capture the **full page**:

```bash
agent-browser screenshot --full "C
[token-guard] skill 正文已截断。只保留前 2500 字，按已给出的步骤执行，不要为了补全文再整篇重读。
**assistant [peer=github.com-tyvt-fund]**: The watchdog's PowerShell invocation failed. Let me run the regen directly in background via bash instead.
**user [peer=github.com-tyvt-fund]**: (no new output)
[status: completed, exit code: 1]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
started background job bash-48a955552ccf49a2 ("Regenerate report HTML with updated tooltip JS")
**assistant [peer=github.com-tyvt-fund]**: While that runs, let me check the browser tool is available and learn the minimal commands.

<!-- MEMORY_FIELDS
{
  "event_name": "tooltip_browser_verification",
  "goal": "Verify tooltip in browser",
  "summary": "On 2026-12-09, because the change affected the generated HTML tooltip, the frontend verification gate required real-browser evidence. The assistant planned a small HTML with a synthetic buy point carrying the 回撤加码 (drawdown add-on) detail and started regenerating the real report HTML in the background for verification; a first watchdog-based attempt failed, so regeneration was restarted via bash. The gate remained pending at handoff.",
  "ranges": "9,93,147-187",
  "source_extraction_id": "676f787c316640cb98a3735456df4e4d",
  "version": 1,
  "memory_type": "events"
}
-->