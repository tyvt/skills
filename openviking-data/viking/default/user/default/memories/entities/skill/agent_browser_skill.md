# Agent Browser Skill
Agent-browser is a fast browser automation CLI for AI agents that drives Chrome/Chromium via CDP with accessibility-tree snapshots and compact @eN element refs.

## Setup And Discovery
- Install with `npm i -g agent-browser && agent-browser install`.
- The skill base directory is `C:\Users\Administrator\.`; the referenced relative path is `dsh\skills\agent-browser`, so resolve relative paths against the base directory.
- The provided `agent-browser` skill file is a discovery stub, not the usage guide; load referenced resources only as needed.
- Before running any `agent-browser` command, load the actual workflow with `agent-browser skills get core`; the core guide ends with a reference table, and `agent-browser skills get core --full` is several times larger and should be used only when every reference is needed.
- The CLI serves skill content matching the installed version, and the stub only points to `skills get core`.

## Specialized Skills
- Specialized commands include `agent-browser skills get electron` for Electron desktop apps such as VS Code, Slack, Discord, and Figma, and `agent-browser skills get slack` for Slack workspace automation.
- Other specialized commands are `dogfood` for exploratory testing, QA, and bug hunts; `derive-client` for recording a HAR and deriving a standalone API client; `webmcp-gen` for building and validating WebMCP tools; and `modern-web-guidance` for applying Modern Web Guidance and verifying the page.
- Deployment/browser skills include `vercel-sandbox` for Vercel Sandbox microVMs, `protected-vercel-deployments` for protected Vercel deployments, and `agentcore` for AWS Bedrock AgentCore cloud browsers; run `agent-browser skills list` to see everything available on the installed version.

## Screenshots
- `agent-browser screenshot [path]` captures only the viewport by default, not content below the fold or outside the visible window.
- For frontend verification evidence such as bugs, UI fixes, and deploy checks, always capture the full page with `agent-browser screenshot --full`.

<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "agent_browser_skill",
  "source_extraction_id": "4777dec1e87b4400836b48ff1bd01732",
  "version": 1,
  "memory_type": "entities"
}
-->