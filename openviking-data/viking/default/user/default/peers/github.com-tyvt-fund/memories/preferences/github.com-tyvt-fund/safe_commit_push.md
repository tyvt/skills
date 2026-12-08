- Stage with concrete paths after reviewing the diff; never use `git add -A` and never include unrelated files, screenshots, or credentials.
- Before committing `D:\repository\skills` or memory snapshots, ensure staged files contain no large runs of NUL; stage path by path and read back the start to confirm normal text; restore all-zero files from a backup rather than using placeholder content.
- Do not force push, reset, or discard others' changes; on failure preserve completed results and report blockers.
- Commit and push the deepest submodule first, confirm the remote has the commit, then update the parent gitlink and work outward; verify both ends with `git ls-remote origin <branch>`.
- Set `$env:GIT_EDITOR='true'` before committing and follow the checklist without extra explanation; run ESLint on the changed file before staging.
- Keep git output lean: add `-q` to `git pull --rebase`/`git push`, show only the stdout tail when a summary is needed, keep stderr and exit code intact, and limit parent-repo status queries to the submodule path.
- For builds needing a hash, use commit → build → verify `version.json.gitHash == git rev-parse HEAD`; rebuild if mismatched (bug6520 O5).
- Commit and push first, then write back to Zentao.
- Only call commit/push complete when all relevant repos are committed and, if push was requested, synced with remote; if only commit was requested, do not treat unpushed state as failure or claim it was pushed.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "user": "github.com-tyvt-fund",
  "topic": "safe_commit_push",
  "source_extraction_id": "a3756f2cbee84f7abe6f191c74f14efc",
  "version": 1,
  "memory_type": "preferences"
}
-->