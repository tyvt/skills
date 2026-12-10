# 摘要
# submodule-commit
Skill used to standardize editing, committing, pushing, and updating submodules through an auditable checklist.

## Location
- Skill base: `C:\Users\Administrator\.dsh\skills\submodule-commit`.
- Ahead/behind script: `D:\repository\skills\submodule-commit\scripts\git-ab.mjs <worktree> --fetch <branch>`.

## Checklist
- Before editing, verify ahead/behind with the wrapped script; if `behind > 0`, apply `git pull --rebase` and stash `env/.env` and `public/version.json` when needed.
- Edit and commit in the branch worktree when the main checkout is `DETACHED`, with `$env:GIT_EDITOR='true'` before the commit.
- Use `git pull --rebase` and `git push` with `-q`, preserving complete stderr and exit code and recording long logs in `.task-state/git-<op>.log`.
- After the commit, check `version.json.gitHash == git rev-parse HEAD`; if they differ, rebuild.
- Before the push, repeat the ahead/behind check; in a gitlink conflict, adopt the descendant commit without editing the pointer manually.

## Finalization
- After the push, align the main checkout to the pushed SHA and update the submodule in the parent repository before committing the parent.
- Finish with `git ls-remote origin <branch>` on both ends to confirm the SHA.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tool",
  "name": "submodule_commit",
  "source_extraction_ids": [
    "0919dc556f97492bbf344762e78a789b",
    "30b348a5fcaf4f46a06ad794dc0e3933"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->