# Submodule Commit Workflow
The `submodule-commit` skill defines the peer's checklist for safe submodule and parent-repository commits.

## Preparation
- Follow the checklist without explanatory detours; do not invent `@{u}`, `head`, or `tail`; set `$env:GIT_EDITOR='true'` before committing.
- If the main checkout is DETACHED, edit and commit only in the branch worktree; first inspect `worktree-snapshot`.
- Before changes, fetch ahead/behind with `node D:\repository\skills\submodule-commit\scripts\git-ab.mjs <worktree> --fetch <branch>`; it prints `ahead=X behind=Y`.
- Do not read `git rev-list --left-right --count` columns manually; audit P3-14 misread `0 1` and ran an extra empty rebase.
- If `behind > 0`, stash dirty `env/.env` and `public/version.json` if needed, run `git pull --rebase -q`, then start edits.

## Edit And Commit
- Keep git output slim per P0-5 (2026-11-13): add `-q` to `git pull --rebase` and `git push`; stdout summaries may use `| Select-Object -Last 15`, but stderr and exit codes stay complete.
- Write long git output to `.task-state/git-<op>.log`; parent status queries must be scoped as `git -C <parent> status --short <submodule>`, never bare.
- Prefer `git-ab.mjs` for status/pull checks; run ESLint as `node ../node_modules/eslint/bin/eslint.js <file> --ext .vue` adjusted to the repository layout.
- Stage with `git add <file>` and commit with `git commit -m "<type>(scope): <desc>"`.
- If build hashes matter, use commit → build → check `version.json.gitHash == git rev-parse HEAD`; mismatches require rebuild, never "acceptable" (bug6520 O5: build before commit produced `e8b351511` != `65b114c93`).

## Push And Parent Repo
- Re-run `git-ab.mjs <worktree> --fetch <branch>` before pushing; if `behind > 0`, rebase before push.
- For submodule gitlink conflicts, take the descendant commit; do not hand-edit pointers.
- Push with `git push origin <branch>`.
- Fetch in the main checkout with `git -C <main checkout> fetch origin <branch>` and align it to the pushed SHA; do not edit files directly in a detached main checkout.
- Stage the submodule in the parent with `git -C <parent> add <submodule>`, commit the parent, fetch before parent push, and rebase if behind.

## Final Verification
- Verify both ends with `git ls-remote origin <branch>` and compare SHAs.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "skill",
  "name": "submodule_commit_workflow",
  "source_extraction_id": "624cfc720b04467c8385c3ef3c911067",
  "version": 1,
  "memory_type": "entities"
}
-->