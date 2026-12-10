
# 太仓 G 父仓库
位于 `D:\repository\太仓G` 的太仓 G 父 Git 仓库跟踪 `zhi1-web-admin` 前端子模块，子模块改动后通过递增 gitlink 来推送。

## 配置
- 2026-12-08 会话中的活动工作流分支为 `suzhou-taicang-wuguan-main-v1.26`。
- 子模块的主检出位于 `D:/repository/太仓G/.git/modules/zhi1-web-admin`，工作树在 `D:\repository\太仓G\zhi1-web-admin`。
- 2026-12-08 的 worktree 快照显示父仓库和子模块两行都显示分支名，而非 `DETACHED`。

## 工作流
- 父仓库推送遵循 fetch/rebase/check 步骤，使用 git-ab 包装器与限定范围的父仓库状态查询。
- 本仓库的父仓库 gitlink 提交使用诸如 `chore(submodule): 更新 zhi1-web-admin（...）` 的提交信息，分支为 `suzhou-taicang-wuguan-main-v1.26`。


<!-- MEMORY_FIELDS
{
  "category": "code_repository",
  "name": "taicang_g_parent",
  "source_extraction_id": "4f1fe4216e3a48aaab843ffbf278e641",
  "version": 1,
  "memory_type": "entities"
}
-->