# bug_root_cause消费层与小批提取 hop184 交接
这是 github.com-tyvt-skills 在 hop184 接续时队列仍忙、未执行 extract、读取提取/写入脚本并准备写下一跳交接的记录。

## 接续与队列
- chain_id=bug_root_cause消费层与小批提取；hop184 定时接续读 hop183 交接（标题“交接 hop183”），回报 §2/§4；队列忙禁止 extract。
- 完成判定：7 条写入 + glob≥20 + find 改善（verify_failed=0；changed_files_ab improved>0）。
- `ov status`（约 23:47 CST，Server http://127.0.0.1:1933，Connected/Healthy）：先 Pending=7773/In progress=17/Errors=0，后 Pending=7770/In progress=18/Errors=0；VLM auto/hy4flash-free、Embedding bge-m3-ov；retrieval 839 queries/5.5% zero-result，filesystem 3 mounts/14.6M ops。
- `ov observer queue`：Reindex pending=0/in_progress=1；ContentWrite pending=7746/in_progress=8（processed 1657,total 9411）；Embedding 24/2；Semantic 0/3；AddResource 0/2；SessionCommit 0/2（requeued 7349）；Semantic-Nodes pending=2256/in_progress=8（processed 844,total 3108）；TOTAL pending=7770/in_progress=18。交接文档初值 ContentWrite 7754/8、Semantic-Nodes 2262/8、TOTAL 7773/17。
- Reindex in_progress=1 且 ContentWrite pending≈7746，队列仍忙未达门槛，本会话未跑 extract_decisions.py。

## glob、探索与交接
- MCP glob `viking://user/default/memories/entities/` `**/*bug_root_cause*` → 18 个路径（与 hop182 一致），覆盖 bug_root_cause 根及 -/-2-0/-G/-V3/estate-manage 子树；首次 shell glob 报 No matches found。
- agent-guard 拒绝 grep `D:\repository\skills`（受保护容器本身或其上层），要求改窄具体 path、include 只写一个 glob；改后 grep 命中 32 matches（write_memory.py/import_repos.py/extract_decisions.py 的 --wait/ov write 行）。
- 读取 `scripts/memory-pipeline/extract_decisions.py` 与 `scripts/memory-pipeline/write_memory.py` 各前 80 行；write_memory.py 写入层含 frontmatter 必需字段 decision_id/source_repo/commit_sha/created 与 SENSITIVE 脱敏规则，URI_PREFIX=viking://user/default/memories/entities/decisions/。
- 加载 session-handoff 技能，assistant 报告正在更新 glob 计数并撰写 hop184 交接（会话在此截断，未见交接落盘与排程证据）。

## 约束、锚点与下一步
- 首次探索先派 dsh-explore 只读子代理（P0-2/未知根/跨模块/批量≥3）；先 observer/`ov status` 再 extract；entities bug_root_cause 用 MCP glob/read，勿 shell `ov glob` 误当本地路径；勿重跑 141 全量或 405 retrofit；队列忙禁止 extract。
- 文件锚点：`scripts/memory-pipeline/extract_decisions.py:223-241、:356-360`（建议 _write_with_retry CONFLICT/busy defer）、`scripts/memory-pipeline/changed_files_ab.py`；工作区 `D:\repository\skills`。
- 验证状态：written=0；glob=18；improved 未测；extract 未跑（队列忙）；build 未执行（无生产代码改动）。
- 新会话第一步：读交接回报 §2/§4；队列空闲（Reindex in_progress=0、ContentWrite 可写）才 extract --wait --limit 7 --cat bug_root_cause → reindex → changed_files_ab；仍 busy 写 hop185 交接 + schedule ≤30s。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "brc_handoff_hop184",
  "source_extraction_id": "d9facff2a1824065a579991f84df1dea",
  "version": 1,
  "memory_type": "entities"
}
-->