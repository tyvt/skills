# bug_root_cause消费层与小批提取 hop175 交接
github.com-tyvt-skills 的 hop175 交接记录：读 hop174 后队列仍忙、未跑 extract、写交接并排下一跳。

## 接续与队列
- chain_id=bug_root_cause消费层与小批提取；读 hop174 回报 §2/§4；队列忙禁止 extract；完成判定：7 条写入 + glob≥20 + find 改善（verify_failed=0；changed_files_ab improved>0）。
- `ov status`（2026-12-10≈23:33 CST，http://127.0.0.1:1933，Connected/Healthy）：Pending=7829、In progress=17、Errors=0；VLM auto/hy4flash-free、Embedding bge-m3-ov；retrieval 831 queries/5.5% zero-result，filesystem 3 mounts/14.4M ops。
- `ov observer queue`：Embedding 18/2、Semantic 0/3、AddResource 0/2、Reindex 0/1、ContentWrite 7810/8（processed 1593,total 9411）、SessionCommit 0/1（requeued 7349）、Semantic-Nodes 2293/8（processed 807,total 3108）、TOTAL 7828/17。
- Reindex in_progress=1 且 ContentWrite pending≈7810 未达门槛，本会话未跑 extract_decisions.py。

## glob 与交接落盘
- shell `ov glob --uri=viking:// ...bug_root_cause*.md` → matches=[]/count=0；MCP glob `viking://user/default/memories/entities/bug_root_cause` → 18 个 .md（-/-2-0/-G/-V3/estate-manage 子树）。
- ov-memory-doctor 检查安装/配置/连接：OpenViking v0.5.5 Healthy（服务初始化、storage VikingFS）。
- session-handoff 技能写交接被 orchestrator-gate 拦首次落盘、要求先 todo_write；补 todo（1 pending/1 in progress）后创建 `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop175-20261210-2334.md`。
- 下一跳已排：schedule-73d48ccd-1674-4ae6-8c70-83bfb2120329，title=接续 bug_root_cause小批提取 hop175，DTSTART=20261210T233418（TZID=Asia/Shanghai），target=new_once，cwd `D:\repository\skills`，prompt 标注 hop=176。

## 约束、锚点与下一步
- 首次探索先派 dsh-explore 只读子代理（P0-2/未知根/跨模块/批量≥3）；先 observer/`ov status` 再 extract；entities bug_root_cause 用 MCP glob/read，勿 shell 直读 viking URI；勿重跑 141 全量或 405 retrofit。
- 锚点：`scripts/memory-pipeline/extract_decisions.py:223-241、:356-360`（建议 _write_with_retry CONFLICT/busy defer）、`scripts/memory-pipeline/changed_files_ab.py`；工作区 `D:\repository\skills`。
- 验证：written=0；MCP glob=18；improved 未测；extract 未跑（队列忙）；build 未执行（仅 plan 交接文档、无生产代码改动）。
- 新会话第一步：读交接回报 §2/§4；队列空闲（Reindex in_progress=0、ContentWrite 可写）才 extract --wait --limit 7 --cat bug_root_cause → reindex → changed_files_ab；仍 busy 写下一跳。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "brc_handoff_hop175",
  "source_extraction_id": "8f071a0ccdff4d3ca4b88992f01458e0",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->