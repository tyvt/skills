- Follows the submodule-commit checklist without adding explanations.
- Does not manually construct `@{u}`, `head`, or `tail`.
- Sets `$env:GIT_EDITOR='true'` before committing.
- For a detached main checkout, edits and commits in the branch worktree after checking the worktree snapshot.
- Checks ahead/behind with `node D:\repository\skills\submodule-commit\scripts\git-ab.mjs <worktree> --fetch <branch>` and does not manually read `git rev-list --left-right --count` columns.
- When behind, pulls with rebase before editing, stashing dirty `env/.env` and `public/version.json` first.
- Runs ESLint from `../node_modules/eslint/bin/eslint.js <file> --ext .vue` for edited Vue files.
- Uses conventional commit messages with `<type>(scope): <desc>`.
- Keeps pull/push output compact with `-q`, preserves stderr and exit codes, and stores long output in `.task-state/git-<op>.log`.
- Limits parent repository status checks to `git -C <parent> status --short <submodule>`.
- After a commit, rebuilds and verifies `version.json.gitHash == git rev-parse HEAD`.
- Before pushing, reruns the ahead/behind wrapper, pulls with rebase when behind, and resolves submodule gitlink conflicts by taking the descendant commit rather than manually changing the pointer.
- After pushing the submodule, aligns the main checkout to the pushed SHA without editing files in a detached checkout.
- Updates the parent repository submodule pointer, commits, fetches before parent push, rebases when behind, and verifies both ends with `git ls-remote origin <branch>`.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "user": "tiany",
  "topic": "submodule_commit",
  "source_extraction_id": "e3594864c65e4d3ba73cce5fd91796f2",
  "version": 1,
  "memory_type": "preferences"
}
-->