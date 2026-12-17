---
name: matt-pocock-skills-gitlab-init
version: 2
description: Initializes a GitLab repo for the Matt Pocock agent skills deck by writing docs/agents artifacts, AGENTS.md, and the required triage plus wayfinder labels via glab; use when /setup-matt-pocock-skills targets GitLab Issues, GitLab label setup, single-context domain layout, or deck setup must turn green without installing or cloning skills.
whenToUse: User or setup flow confirms GitLab Issues, default five triage roles, ten GitLab labels (5 triage + 5 wayfinder), single-context domain docs, and verification via glab label list plus deck_context initialized/preflight.
user-invocable: true
disable-evolution: false
---

# Matt Pocock skills — GitLab init

Configure **this repo only**: issue-tracker vocabulary, triage label mapping, domain layout conclusion, root `AGENTS.md` summary, and GitLab labels. Do **not** install, clone, or modify the skill bundle.

## Steps

1. **Preflight (read-only)**
   - Confirm remote, branch and project identity:
     ```powershell
     git remote -v; git branch --show-current; glab auth status; glab repo view
     ```
     Record host + project path from `glab repo view`; they go verbatim into `issue-tracker.md`.
   - **Enumerate the repo root with `pwsh`, not a root-level `glob`** (see Pitfalls). Confirm prior artifacts and directories with one narrow call:
     ```powershell
     Get-ChildItem -Force -Name | Select-Object -First 50
     Test-Path AGENTS.md; Test-Path CLAUDE.md; Test-Path GLOSSARY.md
     if (Test-Path docs) { Get-ChildItem docs -Name }
     if (Test-Path docs\agents) { Get-ChildItem docs\agents -Name }
     if (Test-Path docs\adr) { Get-ChildItem docs\adr -Name }
     ```
     Rename legacy `CONTEXT*.md` only if the user or parent setup skill requires it (not part of default init).
   - Existing labels — read the plain table, **never `-O json`**:
     ```powershell
     glab label list --per-page 100 2>&1 | Out-String
     ```
     Parse the **Name** column and note which of the ten required labels are missing.
   - Load bundled templates from the installed deck package (resolve the profile's `node_modules\dsh-mattpocock-skills-deck` at runtime; never hardcode an absolute path). List **one level at a time**, then use **narrow reads only**:
     - `Select-String -Path <file> -Pattern '<regex>'` (or `grep` with `path` set to the file) to locate lines.
     - `read` with `offset`/`limit` per segment; do not whole-read a long file (>300 lines) and do not whole-read the same template twice.
   - If a first-exploration gate (`explore-outsource`) or cost meter blocks broad discovery, either delegate to `dsh-explore` or fall back to exempt single-level `pwsh` listing + narrow `read`.

2. **Plan before any write (`orchestrator-gate`)**
   - Before the **first** `write` that creates or changes `docs/agents/*` or `AGENTS.md`, call `todo_write` listing each file/step (`in_progress` for the first, `pending` for the rest).
   - Retry the writes only after that plan exists in the session; a rejected write means no plan yet, not a content problem.

3. **Write repo artifacts (four files)**
   - `docs/agents/issue-tracker.md` — from bundled `issue-tracker-gitlab.md`; set the real GitLab project path and host from `glab repo view` / remote.
   - `docs/agents/triage-labels.md` — default five canonical roles mapped 1:1 to label strings (`needs-triage`, `needs-info`, `ready-for-agent`, `ready-for-human`, `wontfix`) unless the user chose custom mapping during setup.
   - `docs/agents/domain.md` — state the agreed layout. For **single-context**: one root `GLOSSARY.md` shared by the repo (and submodules/workspaces as applicable), architecture decisions under `docs/adr/`; explicitly note that init does **not** create `GLOSSARY.md`, `GLOSSARY-MAP.md`, or per-subproject glossaries unless a later task asks.
   - `AGENTS.md` — include `## Agent skills` with subsections for Issue tracker, Triage labels, and Domain docs; each points at the matching `docs/agents/*.md` file. The domain line must match the single-context wording in `domain.md`.

4. **Create GitLab labels (10 total)**
   - Required names and roles: see [references/labels.md](references/labels.md).
   - Prefer `glab label create` per label or a PowerShell pipe; see [references/powershell-glab-labels.md](references/powershell-glab-labels.md).
   - **Color**: always pass a hex code **with** `#`, e.g. `--color '#6699cc'` or `--color "#d9534f"`. Bare `6699cc` returns HTTP 400 (`must be a valid color code`) and can leave the project with zero labels if creation was attempted in batch.
   - On PowerShell `ParserError` from `@{n=...;c=...}` inside an array literal, switch to pipe-separated strings or one `glab label create` per line; do not retry the broken hashtable array form.
   - If batch creation partially fails, run `glab label list --per-page 100`, then create missing names individually until the list shows exactly ten.

5. **Verify and close**
   - Artifacts: confirm all four paths exist (`Get-ChildItem docs\agents -Name; Test-Path AGENTS.md`) and content matches the GitLab project + agreed domain layout.
   - Labels: `glab label list --per-page 100 2>&1 | Out-String` — parse the **Name** column (not the numeric ID column). Expect **Showing 10 of 10** including `needs-triage` and `wayfinder:map`. Do **not** use `-O json` for this check.
   - Setup green: `deck_context` — backend `gitlab`, correct repo, `initialized: true`, `preflight.ok: true`; cross-check the deck's env-check ids (`shared/tracker/check-catalog-dirs.js`) and the `docs/agents/issue-tracker.md` workspace anchor file (`lib/workspaceKey.js`). Details: [references/setup-green-checks.md](references/setup-green-checks.md).
   - Report without claiming label success if `glab label list` still shows no labels or fewer than ten.

## Pitfalls

| Failure | Cause | Recovery |
|--------|--------|----------|
| `orchestrator-gate` on first write | No `todo_write` plan in this session | Add todos for each file, mark one `in_progress`, retry the write |
| `[agent-guard] glob 拒绝` on repo-root `glob` (e.g. `AGENTS.md`, `docs/**/*`) | `glob` without a concrete `path` scans the workspace root | Stop retrying `glob`; enumerate with `pwsh` `Get-ChildItem -Force -Name` + `Test-Path` per path, or `glob{ path: "docs", pattern: "**/*" }` |
| `[agent-guard]` rejects recursive `Get-ChildItem -Recurse` | Recursive listing of an unknown tree | List one level at a time, or `Get-ChildItem -Path <dir> -Recurse -Filter *.<ext>` |
| `[token-guard]` rejects a whole `read` (>300 lines) | Whole-file read without offsets | `Select-String -Pattern` to get line numbers, then `read` with `offset`/`limit` |
| `explore-outsource` blocks first exploration | Batch/unknown-root discovery before delegating | Delegate to `dsh-explore`, or use exempt narrow `pwsh`/`read` |
| `glab label list -O json` unusable | Output not parseable JSON (`ConvertFrom-Json: Unexpected character encountered while parsing value: E`) | Drop `-O json`; use `glab label list --per-page 100 2>&1 \| Out-String` and read the table |
| PowerShell `ParserError` on label batch | Hashtable literals inside `@(...)` with nested quotes | String list + `ForEach-Object`, or separate `glab label create` commands |
| `glab` 400 on color | `--color` without `#` | Use `--color '#RRGGBB'`; re-run creates for all ten; verify with `glab label list` |
| “Missing labels” false negative | Script matched ID column or a stale parse | Inspect raw `glab label list` output; match the **Name** column |

## Verification

- [ ] `todo_write` preceded the first artifact write in this session
- [ ] `docs/agents/issue-tracker.md`, `triage-labels.md`, `domain.md`, and `AGENTS.md` (`## Agent skills`) exist and are consistent
- [ ] `domain.md` documents single-context (or the user-confirmed layout)
- [ ] `glab label list --per-page 100` (plain table, no `-O json`) shows exactly 10 labels: five triage + five `wayfinder:*`
- [ ] `deck_context` reports GitLab backend, correct repo, `initialized: true`, `preflight.ok: true`
- [ ] Setup-green claim is backed by the env-check ids and the `docs/agents/issue-tracker.md` anchor file, not by assumption

## Scope

- In scope: GitLab-hosted repos using `glab`, Matt Pocock deck setup artifacts and label vocabulary above.
- Out of scope: installing the skill package, cloning skills, GitHub/Jira trackers, `deck-issue-triage` issue filing, creating glossary/ADR content bodies, commit/push (unless the user asks separately; use `repo-safety` if committing).
