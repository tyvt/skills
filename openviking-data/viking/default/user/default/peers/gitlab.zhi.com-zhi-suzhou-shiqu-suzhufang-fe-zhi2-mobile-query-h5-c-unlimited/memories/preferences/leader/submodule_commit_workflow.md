
- 严格遵循 submodule-commit 清单，不添加解释。
- 不手工拼装 `@{u}`, `head`, or `tail`.
- 在提交前设置 `$env:GIT_EDITOR='true'` 
- 当主检出处于 DETACHED 时，在检查 `worktree-snapshot`.
- 在行动前和推送前用 `node D:\repository\skills\submodule-commit\scripts\git-ab.mjs <worktree> --fetch <branch>` 检查领先/落后，不直接读取 `git rev-list --left-right --count` 列。
- 倾向于使用 `git-ab.mjs` 包装器做状态/pull 检查，而不是临时拼命令。
- 若落后 > 0，先运行 `git pull --rebase` ；储藏脏的 `env/.env` and `public/version.json`.
- 使用安静的 `git pull --rebase` and `git push`; 显示摘要时，通过 `Select-Object -Last 15`, 保留 stderr 和退出码，并把长输出写入 `.task-state/git-<op>.log`.
- 把父仓状态检查限定为 `git -C <parent repo> status --short <submodule>` 并避免裸 status 输出。
- 用 `node ../node_modules/eslint/bin/eslint.js <file> --ext .vue`, 按仓库实际布局调整路径。
- 提交使用 `git commit -m "<type>(scope): <desc>"` 
- 对于构建哈希，先提交再构建，然后验证 `version.json.gitHash` 等于 `git rev-parse HEAD`; 不一致则重建，绝不接受不匹配.
- 遇到子模块 gitlink 冲突时，采用后代提交，而非手动修改指针。
- 推送后，抓取并把主检出对齐到已推送的 SHA，不在 detached 检出中编辑文件。
- 在父仓添加子模块，若落后则先抓取并变基，再提交和推送。
- 用 `git ls-remote origin <branch>`.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "user": "Leader",
  "topic": "submodule_commit_workflow",
  "source_extraction_id": "94c157e18a184d719c36f11562892c5b",
  "version": 1,
  "memory_type": "preferences"
}
-->