# bug_root_cause消费层与小批提取链
bug_root_cause消费层与小批提取 是 github.com-tyvt-skills 的一条工作流链，用 A/B 验证 changed_files 价值、把消费侧重排合入 main，并小批提取 bug_root_cause 记忆配合后台 reindex。

## 身份与目标
- `chain_id=bug_root_cause消费层与小批提取`，`maxHops=10`；2026-12-10 会话处于 hop2→hop3，完成判定为写入剩余 7 条并重跑验收达标，或 hop≥10 回报终止。
- 原始目标：小规模 A/B 验证 `changed_files` 价值，结论准确后暴露 OpenViking 检索链路问题；用户明确把消费侧 rerank 排进 main。
- 目标量：20–30 条 `bug_root_cause` 小批，每批后后台子树 reindex（`--mode semantic_and_vectors --wait false`）；`--fallback-grep` 默认开。
- 搁置：全量 141 仓与 405 decision retrofit 继续搁置，直到重排命中率稳定且 reindex 后原生 `find` 能把新条目捞进 top5。

## 进展
- `extract_decisions.py` 提交 `c93b060cf`（去除 --wait、加 bug_root_cause changed_files、--cat）；`rerank_memories.py` 与 `changed_files_ab.py` 提交并推送 `9286d0212`，未 add `extract_state.json` / `changed_files_ab_report.json`。
- A/B：`changed_files_ab.py` + 6 样本使 zs-table 类 #6→#2；`ov overview bug_root_cause/` 仍只列 delete_id_mismatch、`ov grep` 命中新文件、`find` 子树常只 1–2 条误召。
- `rerank_memories.py`：find + 自动 grep（池<4）、断行 URI 解析、大小写保留、path+title 重排；`--fallback-grep` 在 top≤5 且 path_score 全 0 时触发（`rerank_memories.py:279-292`）；冒烟 RLockUtil 误召→data-property #1、zs-table 扩池 4 条重排。
- hop2：zhi2-web-admin 组实写 12 条 verify_failed=0、子树 glob 18 md、reindex 已提交、验收 4 锚点 rerank 4/4 但 find 1/4；仍待写 7 条（太仓一网通办H5 等）。
- 2026-12-10 09:46–09:47 会话：OpenViking 健康（VikingFS），`bug_root_cause/` 子树 18 个 md，继续 hop3。

## 约束与坑
- 消费层绕行分层检索；reindex 刷 L1 是「原生 find 可用」方向并与小批绑定；keywords/BM25 本地不可用，不投入。
- `extract_state.json` 勿提交勿删；工作区根 `D:\repository\skills`，计划/交接在 `D:\plan\skills\`。
- 禁止重跑 141 仓全量 / 405 decision retrofit；`ov find` 全 `entities/` 锚点常不在池内，应 scoped 到 `bug_root_cause/` 或用 rerank。
- `ov grep` URI 在 `bug_`/`root_cause.md` 断行，须用 `extract_viking_uris`（已在 rerank）；`pick_grep_patterns` 禁止全小写（RLockUtil 会 0 命中）。
- `--dry-run` / 慢 `ov search` embedding 挂起不要重试，用小批+rerank；reindex 期间 subtree write 全锁，曾致 7 条 `ov write` 失败（resource is busy）。

## 交接与验收
- 权威交接文档：`D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop1-20261210-1726.md` 与 `hop2-20261210-1746.md`；hop=2 接续因 reindex 占用致 7 条 ov write 失败；build 未执行。
- 新会话第一步：读 §5、ov task list 等 reindex、写 7 条、glob（目标≥20）与验收重跑。
- 验收：对 5–10 条锚点比较裸 `ov find` top5 与 `rerank_memories.py` top5，目标 reindex 后原生 find 新 URI 进 top5、重排稳定抬高正确锚点。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "workflows",
  "name": "bug_root_cause消费层与小批提取",
  "source_extraction_id": "94b4b9783c644c4c93bf0c5a8e7f7173",
  "version": 1,
  "memory_type": "entities"
}
-->