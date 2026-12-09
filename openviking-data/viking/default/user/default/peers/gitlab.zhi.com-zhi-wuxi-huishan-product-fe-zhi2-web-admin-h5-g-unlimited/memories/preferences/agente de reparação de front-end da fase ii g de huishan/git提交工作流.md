- 提交序列优先加载 `submodule-commit` skill 并按清单执行；`zentao-analyzer/references/commit.md` 仅在该 skill 不在会话目录时作为后备，顺序固定，不临场推演先 add 还是先 push。
- 只暂存本次改动，不夹带 `env/.env`；`public/version.json` 是构建产物，脏了就 `git checkout -- public/version.json`，禁止提交。
- 子模块先提交再构建再推送；禅道回写引用构建哈希时，构建必须在 commit 之后，否则 hash 是旧 HEAD。
- 推送前先 `git fetch origin <branch>`，behind > 0 先 rebase。
- 父仓 gitlink 先判后动：`git submodule status` 显示子模块带 `+` 才 `git add` 该 gitlink，否则跳过并说明。
- 自动化环境提交前设 `GIT_EDITOR=true`，避免等编辑器。
- 禅道任务（带禅道链接）在用户确认验证通过后直接提交并推送并回写禅道，不再弹 `ask_user_question`；禁止只回写禅道不提交代码，回写前须确认代码已 commit 且已 push 到远程、工作区无未提交改动、无未推送提交。
- 仅当非禅道任务、或用户确认时明确说「暂不提交/先别推/不用回写」时，才用 `ask_user_question`：仅提交 / 提交并推送 / 暂不处理，用户明示优先。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-web-admin-h5-g-unlimited",
  "user": "Agente de reparação de front-end da Fase II G de Huishan",
  "topic": "Git提交工作流",
  "source_extraction_id": "6a1272870f134f2cab4f8930e86aceb5",
  "version": 1,
  "memory_type": "preferences"
}
-->