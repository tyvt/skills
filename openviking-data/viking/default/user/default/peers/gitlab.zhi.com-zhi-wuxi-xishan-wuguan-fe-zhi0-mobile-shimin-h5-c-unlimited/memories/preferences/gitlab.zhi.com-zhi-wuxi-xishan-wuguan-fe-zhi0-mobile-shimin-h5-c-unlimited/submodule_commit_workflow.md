- When committing to a huishan feature branch, complete the full submodule-commit workflow: after committing and pushing the submodule, also stage the updated submodule gitlink in the parent repo, commit, and push the parent module to the same huishan branch; do not skip the parent module based on historical precedent.
- Follow the submodule-commit checklist without extra explanations; do not invent git expressions such as @{u}, head, or tail.
- Set $env:GIT_EDITOR='true' before committing; when the main checkout is DETACHED, inspect worktree-snapshot first, then make edits and commits in the branch's worktree.
- Check ahead/behind with node D:\repository\skills\submodule-commit\scripts\git-ab.mjs <worktree> --fetch <branch> before starting and before pushing; the wrapper outputs ahead=X behind=Y; never read git rev-list --left-right --count columns manually because audit P3-14 misread 0 1 and ran an extra empty rebase.
- For builds needing a product hash, commit first, then build, then verify version.json.gitHash equals git rev-parse HEAD; never accept a mismatch; if there is a mismatch, rebuild, and do not write 'acceptable' (bug6520 O5 recorded a build-before-commit producing version.json.gitHash e8b351511 not equal to actual commit 65b114c93).
- Resolve relative paths in the submodule-commit skill against base directory C:\Users\Administrator\. before use, and load referenced resources only as needed.
- If behind > 0 at an initial or pre-push check, run git pull --rebase; before the initial pull, stash dirty env/.env and public/version.json.
- Prefer the git-ab.mjs wrapper for status and pull checks instead of improvising commands.
- For git output slimming (P0-5), add -q to git pull --rebase and git push; when a summary is needed, truncate only stdout with | Select-Object -Last 15, keep stderr and exit code intact, and save long output to .task-state/git-<op>.log.
- In the parent repo, scope status queries with git -C <parent> status --short <submodule>; do not run bare git status --short because it prints all untracked directories.
- Lint changed Vue files with node ../node_modules/eslint/bin/eslint.js <file> --ext .vue, using the path as actually located in the repo.
- Use commit messages in <type>(<scope>): <desc> format.
- Rerun the ahead/behind check before pushing; if behind > 0, pull --rebase first. For submodule gitlink conflicts, take the descendant commit and do not manually edit the pointer.
- Push the submodule branch with git push origin <branch>.
- After the submodule push, run git -C <main checkout> fetch origin <branch> and align the main checkout to the just-pushed SHA; do not edit files directly in the detached main checkout.
- Fetch before pushing the parent repo and rebase if behind.
- Verify SHAs at both ends with git ls-remote origin <branch>.

<!-- MEMORY_FIELDS
{
  "user": "gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited",
  "topic": "submodule_commit_workflow",
  "source_extraction_id": "133df9e792d54bcd980ce64c5498dd10",
  "peer_id": "gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited",
  "version": 2,
  "memory_type": "preferences"
}
-->