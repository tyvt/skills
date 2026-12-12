- 执行 submodule-commit 时严格按清单逐步做，不写解释性文字。
- 不临场拼 `@{u}`、`head`、`tail` 等命令；优先用封装脚本（如 git-ab.mjs）查 ahead/behind。
- 提交前设置 `$env:GIT_EDITOR='true'`。
- 主检出为 DETACHED 时，编辑与提交都在分支所在 worktree，先看 worktree-snapshot。

<!-- MEMORY_FIELDS
{
  "user": "默认用户",
  "topic": "Git子模块提交流程",
  "source_extraction_id": "73e32bbb11e449d580fdaae7a6c7e2e3",
  "version": 1,
  "memory_type": "preferences"
}
-->