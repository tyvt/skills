# extract_decisions 决策提取实施计划（session-dda595d1）
这是 github.com-tyvt-skills 于 2026-12-12 为解决 extract_decisions.py 决策记忆提取问题制定的实施计划；24 轮评审明细见「决策提取计划评审历史」记忆。

## 文档与范围
- 计划文档 `D:\plan\skills\session-dda595d1-8a4e-4a47-a256-8293fd71aaf8.md`，plan_key `skills/session-dda595d1-8a4e-4a47-a256-8293fd71aaf8.md`。
- 目标脚本 `D:\repository\skills\scripts\memory-pipeline\extract_decisions.py`（Phase2 决策记忆提取），main() 支持 --check、--selftest、--only、--dry-run、--wait、--limit、--cat。
- 会话开始 todo：7 pending、1 in progress、0 completed。
- 2026-12-12 审批状态：已核验 `_review.json` v24（pass、stale=False、plan_sha256=520f0bd0d2ff7453317ca70599d4d80f797fa46d2a8ba0b648bfc3cc40a3eb5a），frontmatter 已回填 status approved、human_confirmed true、approved_sha256 绑定该 sha、approved_version 绑定 24。

## 批次脚本与验证计划
- 验证① `python scripts/memory-pipeline/extract_decisions.py --selftest` 已于 2026-12-12 通过：无正文用例先用隔离用例块验证 `body==""`、无 `\x1f`、no_signal，首次因单字 token 折叠失败后改多字符 token，最终打印 `selftest OK` 且 `SELFTEST_EXIT=0`；验证② 单仓 `--only 园区V0 --dry-run` 阈值 written>0，--dry-run 不写状态；2026-12-12 hop6 已执行只读 probe dry-run 逐仓统计（见「extract_decisions 批次探针 dry-run 执行与交接」记忆），并发现 dry-run 的 dedup 调用 ov search 可能 hang 导致太仓物管后端卡住。
- 验证③（verify.kind=e2e）：重建批次脚本重跑园区系 12 仓（单写进程、--wait），硬门为全部 12 仓 exit=0 且园区V0 written>0；另核对 extract_state.json 的 category_done 增长>0（hop1 基线 3633）、done_sha 只增不减；其余仓 written=0 允许，但须在日志记录该仓 skipped 数与原因（查重/校验拒绝/无信号），无原因不留证据即判失败、不盲重跑。
- 验证④⑤：每批后 agent_recall_rerank（scope=bug_root_cause）阈值结果非空且命中园区系仓名，written=0 的仓跳过；先 `ov ls` 桶目录按 `^\d+\. file` 行模式计数（不匹配 .md$，ov ls 会折行），确认新文件名含本次 sha 前缀，召回单次为空重试 1 次仍空判失败；修复不涉及前端构建，npm run build 未执行。


<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "session_dda595d1_plan",
  "source_extraction_id": "38bfa17a836a4addb338e7f5a332db24",
  "peer_id": "github.com-tyvt-skills",
  "version": 17,
  "memory_type": "entities"
}
-->