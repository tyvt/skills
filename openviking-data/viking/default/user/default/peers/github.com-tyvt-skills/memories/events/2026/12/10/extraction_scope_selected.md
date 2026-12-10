# Summary
On 2026-12-10, the user selected three commit-message extraction categories for the memory pipeline: bug fixes/root cause, ZenTao ticket associations, and config/deployment changes, after the assistant proposed them ordered by implementation cost.
# 2026-12-10 (Thursday) ChatLog:
**assistant [peer=github.com-tyvt-skills]**: 可以。当前管道只吃了一种数据源——**git commit message 里的"决策"**（被 `config.yaml: keywords.decision_signals` 召回，`skip_patterns` 还主动排除了版本号/文档/格式化）。同一批仓库里还有多类信息没提取，而且多数在记忆库里**已有成熟分类**（证据：OpenViking `entities/` 下已有 `bug_fix`、`bug_root_cause`、`api`、`database_table`、`config`、`deploy_env`、`build_process`、`component` 等目录），不是凭空造类别。

按改动成本从低到高：

| 类别 | 数据源 | 成本 |
|---|---|---|
| bug 修复 / root cause | commit message 里的 `fix:`、回滚、热修补 | 最低：改 `is_decision()` 召回+分类标签，整条 `process_repo` 链可复用 |
| 禅道工单关联 | commit message 里的 bug id（如 `bug7192`） | 低：同上，额外写 `source_issue` 字段 |
| 配置/部署变更 | `chore(config)`、端口、nginx、网关类 commit | 低：单独召回，写 `deploy_env`/`config` |
| 已知坑/项目约束 | README、CHANGELOG、迁移说明 | 中：`discovery` 已能导入资源，再走语义提取 |
| 技术债 TODO/FIXME | 源码注释 | 高：需 AST/正则扫描全仓 |

前三类中任一类都只需改召回逻辑、复用现有去重/写入/幂等链，不动 `dedup_key`/state 结构。

要我扩展吗？
**user [peer=github.com-tyvt-skills]**: {"answers":[{"id":"extract_scope","selected":["bug修复/root cause（推荐）","禅道工单关联","配置/部署变更"]}]}

<!-- MEMORY_FIELDS
{
  "event_name": "extraction_scope_selected",
  "goal": "Record extraction scope decision",
  "summary": "On 2026-12-10, the user selected three commit-message extraction categories for the memory pipeline: bug fixes/root cause, ZenTao ticket associations, and config/deployment changes, after the assistant proposed them ordered by implementation cost.",
  "ranges": "7-8",
  "source_extraction_id": "54690647fb2b4cf8bcad444b84ec6ae7",
  "version": 1,
  "memory_type": "events"
}
-->