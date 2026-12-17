# Setup-green verification (Matt Pocock skills deck)

Use these three signals to decide whether the repo init is really “green”. Do not claim green from file existence alone.

## 1. `deck_context`

Call `deck_context` and confirm:

- backend `gitlab`
- repo/project matches the project reported by `glab repo view` / `git remote -v`
- `initialized: true`
- `preflight.ok: true`

## 2. Env-check ids

The deck's env checks are catalogued in the installed package at `shared/tracker/check-catalog-dirs.js` (build output of `src/shared/tracker/check-catalog-dirs.ts`). List the ids without whole-reading the file:

```powershell
$f = "<deck>\shared\tracker\check-catalog-dirs.js"
Select-String -Path $f -Pattern 'id: "' | ForEach-Object { "$($_.LineNumber): $($_.Line.Trim())" }
```

Ids observed in the catalog include:

| Check id | Scope |
|----------|-------|
| `skill:wayfinder` | skill present |
| `skill:setup-matt-pocock-skills` | skill present |
| `skill:ask-matt` | skill present |
| `env:home` | deck home / env check |
| `tracker:initialized` | repo tracker artifacts initialised |
| `gh:remote` | GitHub-only remote check (not applicable to GitLab repos) |

Report the ids that turned green when closing the task, so “setup 变绿” is backed by named checks rather than an impression.

## 3. Anchor file `docs/agents/issue-tracker.md`

`lib/workspaceKey.js` uses `docs/agents/issue-tracker.md` as the workspace anchor file that binds a workspace to its tracker/backend. If that file is missing, backend detection falls back to explicit/auto rather than the anchor, and the repo is not fully initialised.

`shared/tracker/chain-validate.js` also references `docs/agents/issue-tracker.md` as an example validation path, and requires label-related fields to be non-empty strings.

## Reading these files cheaply

- List one directory level at a time; do not run recursive `Get-ChildItem` on the package tree.
- `Select-String -Pattern 'id: "'` over the catalog, then `read` with `offset`/`limit` for the surrounding lines.
- Never whole-read a long `.js` file (>300 lines) — token-guard will reject it and you lose a turn.
