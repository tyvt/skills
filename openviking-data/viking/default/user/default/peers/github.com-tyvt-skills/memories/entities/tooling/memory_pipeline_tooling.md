# 记忆流水线重排与消费工具
github.com-tyvt-skills 仓库 scripts/memory-pipeline/ 下的脚本用于 bug_root_cause 重排、检索消费层、诊断与写入状态跟踪。

## 目录与提交
- 目录包含 rerank_memories.py、changed_files_ab.py、write_memory.py、memory_rerank_lib.py、recall_anchors.json、recall_diagnose.py、agent_recall_rerank.py、test_memory_rerank_lib.py、README-recall-consumer.md。
- commit 937d2120e 与 2cf0b2a9e 已推送到 github.com/tyvt/skills.git main；commit 90178732d 仅在本地 main，推送因 Connection reset 失败。
- 计划文件 D:\plan\skills\27b2c6b2-7951-4641-b6ea-59bab12de238-recall-rerank-diagnose.md 已 approved；session-b31bcac4-7bf4-46f9-823e-90cfcfb85169.md 已确认实施。

## 消费策略
- 消费层绕过层级 find；reindex 更新 L1 链接以利于原生 find。
- 无本地关键词或 BM25 时采用小批量写入加重排；全 entities/ 的 find 会丢锚点，需限定 bug_root_cause/ 或使用重排。
- 2026-12-11 诊断称 category_done 已有约 26 个 `*:bug_root_cause` 标记，141 仓扫完未发现新命中，所以同管道重跑仍是 written=0。
- 根因类坚持宁缺毋滥：message 只有 “fix bug” 而无根因、由于、竞态等信号时不会进管道；同一 commit 若已作为 decision 写入会进入 done_sha，不再分类，这是设计。
- 每批 50 条的闸门：recall_diagnose 的 anchor_not_in_pool 不能变差，新 URI 必须出现在 JSON find 池，reindex 慢或超时不能替代 find 验收。

## 扩量方向
- 2026-12-11 下一档扩量方向按性价比为 bug_fix、config、deploy_env，继续使用 extract_decisions.py --cat 做 dry-run。
- bug_root_cause 加深方向是按每仓约 20 个 commit 分块，只用 git log 与 --stat，或略扩 zh/en signals 后对比 written 数。
- 当前不做 405 条 decision 的 retrofit；在 reindex 与队列不稳时不批量写 -G 子树。

## 调用约束
- agent-guard 拒绝 path 未指定或指向工作区根的 grep；应把 path 缩到 `src/views/<模块>`，include 只写一个 glob；目标目录不明时先用 mcp__openviking__search(mode=context, detail=abstract) 定位。
- 2026-12-11 连续 5 次 grep 后触发 orchestrator-gate；同类对象批量任务需改用 spawn_teammate、workflow 或 orchestrate {op:"full"}，计数会重置但继续单发会再次累计拦截。

<!-- MEMORY_FIELDS
{
  "category": "tooling",
  "name": "memory_pipeline_tooling",
  "source_extraction_id": "e179fda3b8994ea59e7fd3b6f0d8c621",
  "peer_id": "github.com-tyvt-skills",
  "version": 15,
  "memory_type": "entities"
}
-->