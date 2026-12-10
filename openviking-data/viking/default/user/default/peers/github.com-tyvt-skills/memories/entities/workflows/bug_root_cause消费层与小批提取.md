# bug_root_cause消费层与小批提取链（记录）
bug_root_cause消费层与小批提取 是 github.com-tyvt-skills 的工作流链：用 A/B 测试验证 changed_files 价值、把消费侧 rerank 合入主干，并以小批提取 bug_root_cause 记忆、每批后台 reindex。

## 身份与目标
- chain_id=bug_root_cause消费层与小批提取，maxHops=10；2026-12-10 处于 hop8、已排 hop9；完成判定=写入剩余 7 条 + glob≥20 + 复验且 find 改善，或 hop≥10 时报告终止。
- 原始目标：小规模 A/B 验证 changed_files 价值，结论准确后暴露 OpenViking 检索链问题；用户明确把消费侧 rerank 合入主干。
- 目标量 20–30 条 bug_root_cause 小批，每批后台子树 reindex（--mode semantic_and_vectors --wait false），--fallback-grep 默认开。
- 搁置：全 141 仓库跑与 405 决策 retrofit 继续搁置，直到 rerank 命中率稳定且 reindex 后原生 find 把新条目拉入 top5。

## 工具与验证
- extract_decisions.py 提交 c93b060cf（去掉 --wait，新增 bug_root_cause changed_files 与 --cat）；rerank_memories.py 与 changed_files_ab.py 提交并推送为 9286d0212；extract_state.json 与 changed_files_ab_report.json 未加入。
- rerank_memories.py：find + 自动 grep（pool<4）、断行 URI 解析、大小写保留、path+title rerank；--fallback-grep 在 top≤5 且全部 path_score=0 时触发（rerank_memories.py:279-292）。
- A/B：changed_files_ab.py 用 6 个样本把 zs-table 类 #6→#2；限定脚本 find 1/4、rerank 4/4（与 hop2 相同）；全 entities/ 的 anchor_not_in_pool=3。
- ov overview bug_root_cause/ 仍只列 delete_id_mismatch；ov grep 命中新文件；find 子树通常只有 1–2 个误匹配。
- 冒烟测试：RLockUtil 误匹配 → data-property #1，zs-table 把 pool 扩到 4 供 rerank。

## 进展与阻塞
- hop2：zhi2-web-admin 组写入 12 条 verify_failed=0，提交 reindex，验收 rerank 4/4 但 find 1/4；从 hop2 起子树 glob 恒为 18 个 md（OpenViking 健康，VikingFS）。
- 2026-12-10 09:47–09:51 hop3：extract_decisions.py dry-run 确认 7 条写入（repos=141 written=7 skipped=0），含 -C--3dee5abd（issue=6457）、-V3--c57b437e、-V3-87b10c4e；实写在 -H5-c27be0a2 遇 OpenViking API Error，两次重试失败并在 session_commit 运行时于 extract_decisions.py:516 traceback。
- hop4（2026-12-10 18:14）：回报目标与 §4 待办；glob=18；dry-run 7 个 URI 与 hop3 一致；mcp 写探针 resource is busy；ov 任务列表无 bug_root_cause/reindex 行；排下一跳待解锁后写入。
- hop5：写探针在 -H5-ca03a468 仍 resource is busy；dry-run 确认 7 个 URI：太仓一网通办H5 -H5-c27be0a2（sha c27be0a2）、惠山二期H5 -H5-ca03a468（sha ca03a468）、无锡市区小程序嵌入H5/zhi2-mobile-admin-h5-c-unlimited（sha 43cac42c）、苏住房C/zhi2-mobile-shimin（sha 1ffe880b）、苏住房防汛C端 -C--3dee5abd（sha 3dee5abd，issue=6457）、苏州市房地产检测V3后端仓库（sha c57b437e）、苏州市房地产监测V3（sha 87b10c4e）；任务列表仅见运行中的 session_commit。
- 根因确认：不只是队列 pending，而是子树 reindex/索引锁（MCP 写探针同样 busy）；锁未清前不要反复跑 extract_decisions、不要空等 pending 8 分钟、不要跑非 dry-run extract。
- [hop6（2026-12-10）：资源路径写探针](viking://resources/test-write-probe-hop6.md) 成功（10 字节 mode=replace），OpenViking 健康（VikingFS）；但 bug_root_cause 子树探针在 -H5-ca03a468 仍 resource is busy，glob 仍 18；任务列表见 content_write 任务 3077cecf 对 test-write-probe-hop6.md 为 pending，另有 3 个 session_commit 运行中。
- hop6 收尾：orchestrator-gate 要求首次落盘前先 todo_write；forget 报 Resource is being processed；build gate 因 D:\repository\skills 下无 package.json 被挡；交接文档 D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop6-20261210-1820.md；hop7 排程 schedule-09d7039c-f40a-4cf3-9038-89440c969803，DTSTART 20261210T182032（18:20:32 Asia/Shanghai），标题“接续 bug_root_cause小批提取”，target new，cwd D:\repository\skills。

- hop8（2026-12-10 18:23–18:25）：回报目标与 §4 待办；MCP 写探针 _probe-hop8.md 仍 resource is busy；glob 由 18 降为 17（Found 17 file(s)）；ov 任务列表多条 content_write pending；agent-guard 拒绝根路径 grep（须窄路径且 include 只写一个 glob）；extract_decisions.py 各模块 written=0 skipped=0；不重复探针/dry-run，更新 hop8 交接并排 hop9（DTSTART 20261210T182523）。

## 约束与验收
- 消费层绕过层级检索；reindex 刷新 L1 绑定“原生 find 可用”方向且限于小批；本地无 keywords/BM25，不追求；不要重试卡住的 --dry-run / 慢的 ov search embedding，用小批 + rerank。
- 不要提交或删除 extract_state.json（7 条未写入故状态未推进）；工作区根 D:\repository\skills；交接文档在 D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop1-20261210-1726.md 与 hop2-20261210-1746.md；build 未执行。
- 不要重跑 141 仓库全量 / 405 retrofit；ov find 全 entities/ 常漏锚点，限定 bug_root_cause/ 或用 rerank；ov grep URI 在 bug_/root_cause.md 断行，用 extract_viking_uris（已在 rerank 中）；pick_grep_patterns 不能全小写（RLockUtil 得 0 命中）。
- 新会话第一步：读 §2/§4，跑 MCP 写探针查子树锁；解锁则 --cat bug_root_cause --limit 7 + 后台 reindex + glob≥20 与 find/rerank；仍 busy 则记录任务状态并在 ≤30s 内排续跑。
- 验收：对 5–10 个锚点比较裸 ov find top5 与 rerank_memories.py top5，目标为 reindex 后原生 find 把新 URI 拉入 top5、rerank 稳定提升正确锚点。

<!-- MEMORY_FIELDS
{
  "category": "workflows",
  "name": "bug_root_cause消费层与小批提取",
  "source_extraction_id": "676e87e1d502425c9b2866bebf5fb2c9",
  "peer_id": "github.com-tyvt-skills",
  "version": 5,
  "resource_refs": [
    {
      "resource_uri": "viking://resources/test-write-probe-hop6.md",
      "source": "session.commit",
      "created_at": "2026-12-10T10:23:01.913249+00:00",
      "match_text": "hop6（2026-12-10）：资源路径写探针"
    }
  ],
  "memory_type": "entities"
}
-->