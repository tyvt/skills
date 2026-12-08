- Follows the submodule-commit and worktree-snapshot checklists exactly and does not want explanations written.
- Sets $env:GIT_EDITOR='true' before committing.
- When the main checkout is DETACHED, edits and commits in the branch's worktree after checking worktree-snapshot, not in the main checkout.
- Checks ahead/behind with node D:\repository\skills\submodule-commit\scripts\git-ab.mjs <worktree> --fetch <branch> before starting and again before pushing; if behind > 0, runs git pull --rebase first, stashing dirty env/.env and public/version.json.
- Uses commit-build-verify order: version.json.gitHash must equal git rev-parse HEAD; rebuild on mismatch and never call a mismatch acceptable (bug6520 O5).
- On submodule gitlink conflicts, takes the descendant commit rather than manually editing the pointer.
- After pushing the submodule, fetches and aligns the main checkout to the pushed SHA, then commits and pushes the parent repo gitlink.
- Verifies both ends with git ls-remote origin <branch>.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "user": "tiany",
  "topic": "git_commit_workflow",
  "source_extraction_id": "06b693a6f1db439290a7acc088d0b015",
  "version": 1,
  "memory_type": "preferences"
}
-->