# bug_root_cause消费层与小批提取 hop184 交接
github.com-tyvt-skills 在 hop184 接续时队列仍忙、未执行 extract，读取提取/写入脚本并准备写下一跳交接。

## 接续与目标
- chain_id=bug_root_cause消费层与小批提取；hop184 定时接续读 hop183 交接（标题“交接 hop183”），回报 §2/§4；队列忙禁止 extract。
- 完成判定=7 条写入+glob≥20+find 改善（verify_failed=0、changed_files_ab improved>0）；Reindex in_progress=1、ContentWrite pending≈7746 未达门槛，本会话未跑 extract_decisions.py。
- ov status（约 2026-12-10 23:47 CST，http://127.0.0.1:1933，Connected/Healthy）：Pending/In progress/Errors 先 7773/17/0、后 7770/18/0；VLM auto/hy4flash-free、Embedding bge-m3-ov；retrieval 839 queries/5.5% zero-result，filesystem 3 mounts/14.6M ops。
- observer queue：Reindex 0/1；ContentWrite 7746/8（processed 1657,total 9411）；Embedding 24/2；Semantic 0/3；AddResource 0/2；SessionCommit 0/2（requeued 7349）；Semantic-Nodes 2256/8（processed 844,total 3108）；TOTAL 7770/18；交接文档初值 ContentWrite 7754/8、Semantic-Nodes 2262/8、TOTAL 7773/17。

## glob 与代码勘察
- MCP glob `viking://user/default/memories/entities/` 的 `**/*bug_root_cause*` 得 18 个路径，覆盖 bug_root_cause 根及 -/-2-0/-G/-V3/estate-manage 子树；首次 shell glob 报 No matches found。
- agent-guard 拒绝 grep `D:\repository\skills`（受保护容器本身或其上层），要求改窄具体 path 且 include 只写一个 glob；改后 32 matches（write_memory.py/import_repos.py/extract_decisions.py 的 --wait/ov write 行）。
- 读取 `scripts/memory-pipeline/extract_decisions.py` 与 `write_memory.py` 各前 80 行；write_memory.py 写入层含 frontmatter 必需字段 decision_id/source_repo/commit_sha/created、SENSITIVE 脱敏规则，URI_PREFIX=`viking://user/default/memories/entities/decisions/`。
- session-handoff 技能正更新 glob 计数并撰写 hop184 交接；首次落盘被 orchestrator-gate 拦并要求先 todo_write；会话截断，未见落盘与排程证据。

## 约束、锚点与下一步
- 探索先派 dsh-explore 只读子代理（P0-2/未知根/跨模块/批量≥3）；先 observer/ov status 再 extract；entities bug_root_cause 用 MCP glob/read，勿把 shell ov glob 当本地路径；勿重跑 141 全量或 405 retrofit。
- 文件锚点：`scripts/memory-pipeline/extract_decisions.py:223-241、:356-360`（建议 _write_with_retry CONFLICT/busy defer）、`scripts/memory-pipeline/changed_files_ab.py`；工作区 `D:\repository\skills`。
- 状态：written=0、glob=18、improved 未测、extract 未跑（队列忙）、build 未执行（无生产代码改动）；新会话先读交接 §2/§4，队列空闲（Reindex in_progress=0、ContentWrite 可写）才 extract --wait --limit 7 --cat bug_root_cause → reindex → changed_files_ab；仍 busy 则写 hop185 交接+排程≤30s。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "brc_handoff_hop184",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_id": "872960f035ef4af58dafbc786692e555",
  "version": 4,
  "memory_type": "entities"
}
-->