# bug_root_cause消费层与小批提取（任务链）
这是 github.com-tyvt-skills 用于验证消费层检索/重排序并小批量抽取 bug_root_cause 记忆的任务链。

## 身份与目标
- chain_id=bug_root_cause消费层与小批提取，无 maxHops，调度驱动；hop87 交接给 hop88，hop88 交接写入被 gate 直到使用 todo_write；当前 hop=111（hop110 读 hop109、写交接并调度 hop111）。
- 交接读取链：hop47 读 hop46、hop51 读 hop50 并复核 hop49、hop54 读 hop52/53、hop66 读 hop65、hop69 读 hop68、hop70 读 hop69、hop81 读 hop80、hop110 读 hop109。
- 原始目标：写 20–30 个 bug_root_cause 小批，每批含后端 reindex（`--mode semantic_and_vectors --wait false`）且默认启用 fallback-grep。
- 验收：7 次写入、glob>=20、find 改善、verify_failed=0、changed_files_ab 改善>0、verify_written=0。
- 验证：用 5–10 个锚点比较裸 `ov find` top5 与 rerank top5；reindex 后原生 find 将新 URI 排入 top5、rerank 稳定改善正确锚点；141 仓库全量抽取与 405 决策改造延后。

## 工作区与待写 URI
- 工作区 `D:/repository/skills`；交接文件 `D:/plan/skills/HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop<N>-<yyyyMMdd-HHmm>.md`；抽取目录 `D:/repository/skills/scripts/memory-pipeline`；dry-run 文件 `$env:TEMP\extract-dry7.txt`。
- 文件锚点：`scripts/memory-pipeline/extract_decisions.py`（`:223-241`、`:356-360`、`:532`）、`changed_files_ab.py`、`ov.exe=C:\Program Files\Python310\Scripts\ov.exe`。
- 七个待写 URI（`viking://user/default/memories/entities/bug_root_cause/`，同 hop26/hop45/hop49）：`-H5-c27be0a2`（Taicang One-Network H5）、`-H5-ca03a468`（Huishan Phase II H5）、`-H5/zhi2-mobile-admin-h5-c-unlimited-43cac42c`（Wuxi urban mini-program）、`-C/zhi2-mobile-shimin-1ffe880b`（Su housing C）、`-C--3dee5abd`（flood-control C，issue=6457）、`-V3--c57b437e`（detection V3 backend）、`-V3-87b10c4e`（monitoring V3）。
- hop110 交接创建于 `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop110-20261210-2148.md`；hop111 调度 DTSTART=2026-12-10T21:48:50 Asia/Shanghai、RRULE:FREQ=DAILY;COUNT=1、target=new_once。

## 状态与趋势
- ContentWrite pending 趋势：8821→8811→8809→8788→8778→8754→8745→8632→8622→8596(hop69)→8591(hop70)→8513(hop80)→8508(hop81)→8313(hop109)→8308(hop110)；TOTAL pending 趋势：8838→8831→8829→8795→8759→8638→8614(hop69)→8607(hop70)→8538(hop80)→8536(hop81)→8323(hop110)。
- glob 趋势：23→17→18(hop67 基线)→…→17(hop81)→23(hop50/hop109/hop110)，glob>=20 已满足；hop50 首次达 23 个 `.md` 文件。
- hop109 证据（2026-12-10 21:46 CST）：ContentWrite pending=8313/in_progress=8、Reindex in_progress=1、Semantic-Nodes pending=2488/in_progress=8、ov 状态 Pending=8327/in_progress=16、glob=23；无 extract/reindex/changed_files_ab。
- 2026-12-10 队列检查：ContentWrite pending=8308/in_progress=8、Reindex in_progress=1、TOTAL pending=8323/in_progress=16、errors=0；因队列繁忙未运行 extract；Reindex 反复 CONFLICT/already in progress；hop51 `ov task list` 显示 reindex=[] 且有一个运行中的 `session_commit`。

## 操作约束
- reindex CONFLICT/busy 禁止 extract 真实写入和 MCP 逐条写入，reindex 后 ContentWrite 仍可能积压，~8k+ pending 使 extract --wait 在首个 URI 失败；锁定期间只等待 pending 下降，不运行非 dry-run extract、手动 MCP 写入或生产代码改动，在 <=30 秒内持续调度下一 hop 并优先 extract --wait。
- 每 hop：读 2/4 节、报告目标/待办、运行写入探针；解锁后运行 `extract_decisions.py --cat bug_root_cause --limit 7 --wait`、子树 reindex 和 `changed_files_ab.py`；绝不发送或删除 `extract_state.json`。
- `entities/` 下用 MCP glob/search/read 而非 shell `cat` 读 viking URI；agent-guard 拒绝工作区根目录 glob/grep，须收窄到子目录/扩展名或用 OpenViking search；真实命令用 op:full（`generate_command`→`security_guard`→`_run_pwsh`），op:tool 仅用于纯文本处理，宿主不能直接运行命令，窄命令先针对单个文件/模块。
- Explore-outsource P0-2：首次探索前针对未知根、跨模块或批次>=3 派发 `dsh-explore` 只读子代理；主代理仅用 offset/limit 本地读取收集 <=30 行结论；精确 read/pwsh 豁免；若已派发子代理则忽略。
- 写操作需 todo_write 计划；hop66 gate-blocked 目标 `D:/plan/skills/HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop66-20261210-2045.md`；hop65 建议 `_write_with_retry` 在 CONFLICT/busy 时延迟并在 commit 失败时避免 bumping state。

<!-- MEMORY_FIELDS
{
  "category": "memory_pipeline_task",
  "name": "bug_root_cause消费层与小批提取",
  "source_extraction_id": "e0c9335b10a54cd498f7bab1cd354cfc",
  "peer_id": "github.com-tyvt-skills",
  "version": 32,
  "source_extraction_ids": [
    "7abe8e4fb1a04b808f769a2d9f196b09",
    "e5867b2612944553b8529790ff4b1efd"
  ],
  "memory_type": "entities"
}
-->