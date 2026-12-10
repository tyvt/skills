
- 严格遵循 submodule-commit 和 worktree-snapshot 检查清单，不希望写入解释性文字。
- 提交前设置 `$env:GIT_EDITOR='true'`。
- 主检出处于 DETACHED 时，在检查 worktree-snapshot 后于分支 worktree 中编辑和提交，不在主检出中操作。
- 开始前和推送前分别用 node `D:\repository\skills\submodule-commit\scripts\git-ab.mjs <worktree> --fetch <branch>` 检查 ahead/behind；若 behind > 0，先执行 `git pull --rebase`，并 stash 脏的 `env/.env` 和 `public/version.json`。
- 采用 commit-build-verify 顺序：`version.json.gitHash` 必须等于 `git rev-parse HEAD`；不一致就重新构建，绝不认为不一致可以接受（`bug6520 O5`）。
- 子模块 gitlink 冲突时，取后代提交，而不是手工编辑指针。
- 推送子模块后，fetch 并把主检出对齐到已推送的 SHA，然后提交并推送父仓库的 gitlink。
- 用 `git ls-remote origin <branch>` 校验两端。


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