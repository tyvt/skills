# bug_root_cause 消费层小批提取任务（记录）
github.com-tyvt-skills 的任务链：小批提取 bug_root_cause 记忆并重建索引以改善原生 find 检索；2026-12-11 hop201 已按完成判定收尾。

## 目标与完成判定
- 目标：小批提取 20-30 条 bug_root_cause 记忆。
- 完成判定：7 条写入（hop199 已 written=7）、glob>=20（现 24）、improved find 且 verify_failed=0、changed_files_ab improved>0（现 improved=2）。
- 最终结果（2026-12-11）：glob=24、improved=2、worse=0、same=2、anchor_not_in_pool=0；无需再排 hop202，无需 cost handoff。
- 验收口径：对比 5-10 个 anchor 在裸 `ov find` top5 与 rerank top5 的排名；reindex 后期望原生 find 拉入新 URI 且 rerank 稳定改善正确 anchor。
- chain_id=`bug_root_cause消费层与小批提取`；hop 每次续接递增，无 maxHops。

## 约束与长期问题
- 消费层绕过分层检索；reindex 刷新 L1 绑定以小批改善原生 find。
- 不用本地关键词/BM25、不重试卡住的 `--dry-run`、不跑慢的 `ov search embedding`；用小批 + rerank。
- 7 条写入完成前不提交或删除 `extract_state.json`，不重跑 141 全量提取或 405 retrofit（写入已完成）。
- `ov find` 全 entities 检索常漏 anchor；限定 `bug_root_cause/` 或配合 rerank；每跳读 §2/§4、报告目标/未完成、跑 MCP 写入探针，忙则查 `ov task list` 与 reindex 状态、记录 stderr、30 秒内排下一跳、不写生产代码。
- 长期问题：`extract_decisions.py` `make_memory` 仓库名清洗产生前导 `-` 与多级 `-/` 路径（dry-run 7 个 URI：`-H5-c27be0a2`、`-H5-ca03a468`、`-H5/zhi2-mobile-...`、`-C/...`、`-C--3dee5abd`、`-V3--c57b437e`、`-V3-87b10c4e`）；需修 pipeline slug，非当前阻塞。

## 路径、gate 与后续
- 工作区 `D:\repository\skills`；脚本 `scripts/memory-pipeline/extract_decisions.py`、`scripts/memory-pipeline/changed_files_ab.py`；交接 docs `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop*.md`。
- `编排器-gate` 任何写入前需要 `todo_write` 计划，项目级全局（任何 project/cwd）。
- Git：暂存 `scripts/memory-pipeline/changed_files_ab.py`，不要提交 `changed_files_ab_report.json`；由用户决定仅提交/提交并推送/暂不处理（当前工作区为 M 未提交）。
- Housekeeping：`ov task status 1e01a034` 目录级 `admin_reindex` 若长期 queued，按 hop200 只查 `server.log` 的 `[Reindex]`，勿再灌 pending `content_write`；`ov observer queue` 可观察积压，不挡完成判定。
- 产品化：把 A/B 逻辑接入真实检索链或 OpenViking rerank 配置；为 decision-range 补检索/索引，避免依赖池尾+1 人工补救。历史解锁步骤（已完成）：曾计划 `extract_decisions.py --cat bug_root_cause --limit 7`、reindex `viking://user/default/memories/entities/bug_root_cause/`（`--mode semantic_and_vectors --wait false`）、复查 glob>=20 并重跑 find/rerank。

## 进展与锁处理
- 2026-12-11 hop198（约 00:40 CST）：队列忙；`ov observer queue` Reindex in_progress=1、ContentWrite pending=7545（较 hop196 的 7638 下降）/in_progress=8/processed=1859/total=9412、TOTAL pending=7573/in_progress=17、errors=0；reindex 重试仍 CONFLICT `already has a reindex in progress`（exit 1）。MCP glob=23（>=20）、written=0；extract dry-run 仍找到 7 个 URI（首个 `-H5-c27be0a2`，repo=太空一站式通H5 sha=c27be0a2）但 written=0；`changed_files_ab.py` improved=0/worse=0/same=1/anchor_not_in_pool=3（pool=12；delete-id base#1/rerank#1；data-property/zs-table/decision-range 不在池；sort_key=baseline_rank-4*path_bonus；`ov find` 不支持 frontmatter）。阻塞：reindex 僵尸锁，需重启 OpenViking 或清 Reindex 锁。
- 2026-12-10 17:31 UTC（约 2026-12-11 01:31 CST，hop200 前后）：批量取消与 reindex 竞争的 pending `content_write`；pending 9->0、active_reindex 清空。新 reindex 被接受：task_id=`04aebe5f-40ac-40dd-b068-50627c446903`、uri=`viking://user/default/memories/entities/bug_root_cause`、mode=`semantic_and_vectors`；17:31:01 UTC 时 running/queued，poll 时仍 running，session_commit 也在跑。`ResourceBusyError` 出现在 `-H5-c27be0a2-bug_root_cause.md`、`test-slug-fix-hop197.md`、`hop198-probe.md`、`hop198-post-restart-probe.md`；临时脚本加 todo 计划清队列并重启 reindex，未触发 gate。
- 2026-12-11 hop201：清锁（停服 → cancel `25cf1ec0` → 删双数据根 `.exact.ovlock.bug_root_cause.*` → 重启 → isLocked=false）；`hop201-changed-files-ab-scope` / `hop201-parse-multiply` plan_review pass 并实施；脚本 `changed_files_ab.py` 改折行 URI 解析、entities 宽池（zs limit=30）、title+path 重排、缺失 anchor 按池尾+1 计 baseline；A/B：data-property/delete-id 已 #1、zs-table 25→22、decision-range 16→9 → improved=2；完成判定满足，不再排下一跳。
- 并行线（非本链）：2026-12-10 OpenViking 记忆中文化翻译 122/122、写回累计约 235 篇相关进度已记 event memory。

<!-- MEMORY_FIELDS
{
  "category": "task",
  "name": "bug_root_cause_extraction",
  "source_extraction_id": "552f66165e974f55a342236df47835a0",
  "peer_id": "github.com-tyvt-skills",
  "version": 9,
  "memory_type": "entities"
}
-->