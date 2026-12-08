- Check ahead/behind with the wrapper `node D:\repository\skills\submodule-commit\scripts\git-ab.mjs <worktree> --fetch <branch>`; it prints `ahead=X behind=Y`.
- Never manually read `git rev-list --left-right --count` left/right columns; audit P3-14 misread `0 1` and ran an unnecessary empty rebase.
- Run the ahead/behind check before editing and again before pushing; when behind>0, run `git pull --rebase` first (stash dirty `env/.env` and `public/version.json`) before continuing.
- Use git-ab.mjs for status/pull rather than self-assembling `@{u}`, `head`, or `tail` commands.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "user": "github.com-tyvt-fund",
  "topic": "git_ab_check",
  "source_extraction_id": "a3756f2cbee84f7abe6f191c74f14efc",
  "version": 1,
  "memory_type": "preferences"
}
-->