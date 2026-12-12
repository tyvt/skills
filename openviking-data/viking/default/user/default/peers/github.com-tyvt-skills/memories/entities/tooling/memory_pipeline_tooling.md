# 记忆流水线重排与消费工具
github.com-tyvt-skills 仓库 scripts/memory-pipeline/ 脚本用于 bug_root_cause 重排、检索消费层、诊断与写入状态跟踪。

## 目录与提交
- 文件：rerank_memories.py、changed_files_ab.py、write_memory.py、memory_rerank_lib.py、recall_anchors.json、recall_diagnose.py、agent_recall_rerank.py、test_memory_rerank_lib.py、README-recall-consumer.md。
- commit 937d2120e、2cf0b2a9e 已推送 github.com/tyvt/skills.git main；90178732d 仅本地 main，推送因 Connection reset 失败。
- 计划 D:\plan\skills\27b2c6b2-7951-4641-b6ea-59bab12de238-recall-rerank-diagnose.md 已批准；session-b31bcac4-7bf4-46f9-823e-90cfcfb85169.md 已确认实施。

## 消费策略
- 消费层绕过层级 find；reindex 更新 L1 链接利于原生 find；无本地关键词/BM25 用小批量写入加重排；全 entities/ find 会丢锚点，需限定 bug_root_cause/ 或重排。
- 2026-12-11 诊断：category_done 约 26 个 `*:bug_root_cause` 标记，141 仓无新命中，同管道重跑仍 written=0。
- 根因类宁缺毋滥：message 只有 “fix bug” 而无根因/由于/竞态信号不进管道；同一 commit 已作 decision 写入会进 done_sha 不再分类，属设计。
- 每批 50 条闸门：recall_diagnose 的 anchor_not_in_pool 不能变差；新 URI 必须进 JSON find 池；reindex 慢或超时不能替代 find 验收。
- 2026-12-11 hop20 判活：“假 STALL”为 total 短暂持平但 ov dedup_key 轮转、writer CPU 微增（如 2.39→2.44），属预写去重；以 total 增长与 ov 轮转为权威，不把 mtime 持平当卡死。

## 扩量与配置
- 2026-12-11 下一档按性价比为 bug_fix、config、deploy_env，继续 extract_decisions.py --cat dry-run。
- `mempipe-expand-batch1.ps1` 列出 12 仓：园区V0、园区V2H5、园区V0H5、园区V0APP后端、园区表决H5、苏州市区租赁一件事H5、租赁一件事V0、租赁一件事V1、i淮安H5、iHome小程序、iHomePC、苏找房web；单进程串行执行 `python scripts\memory-pipeline\extract_decisions.py --only <仓> --wait`，记录 stdout、stderr 与 $LASTEXITCODE 追加到 mempipe-expand-batch1.log（时间 repo=<仓> exit=<code> written/skipped + stderr 尾部），非 0 退出单独标记失败，不得被 written=0 掩盖；段数分布诊断内联在 selftest 的 mock 断言里，不另建 diag 脚本。
- bug_root_cause 加深按每仓约 20 个 commit 分块，只用 git log 与 --stat，或略扩 zh/en signals 对比 written。
- 当前不 retrofit 405 条 decision；reindex 与队列不稳时不批量写 -G 子树。
- 2026-12-12 配置升 version 0.1：categories 扩为 bug_fix、bug_root_cause、config、deploy_env、decisions（各有 uri_prefix/signals/skip_patterns）；discovery 排除 .task-state/OpenViking/skills/all/fund/homeland-android 与 *-wt-* 后 candidate_repos=82；dedup 用 topic+conclusion 语义归一、code_hash 仅辅助；incremental 幂等键 commit_sha、版本链 decision_id、替代字段 supersedes、debounce 300s。
- 2026-12-12 覆盖快照：bug_fix 10/1275、config 9/542、deploy_env 10/63、decisions 8/321、bug_root_cause 8/5（子目录/文件）；total_keys=3387、done_sha=466、category_done=3633；hop16 于 02:45:00 收敛（counts=4099，written=0）。

<!-- MEMORY_FIELDS
{
  "category": "tooling",
  "name": "memory_pipeline_tooling",
  "source_extraction_id": "c4f31b91b2724d38b1c32359c38d7f17",
  "peer_id": "github.com-tyvt-skills",
  "version": 20,
  "memory_type": "entities"
}
-->