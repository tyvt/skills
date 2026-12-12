# DSH 计划评审桥接路径
2026-12-12 会话查证 DSH plan_review 桥接与编排器的真实落盘路径，纠正交接文档中的路径冲突。

## 实际路径
- `jsonbridge` 评审模块实际位于 `D:\repository\skills\dsh\langgraph-orchestrator\src\jsonbridge.py`。
- 交接文档所写桥接路径 `D:\dsh\langgraph-orchestrator` 不存在（路径冲突）。
- 编排器实际位于 `C:\Users\Administrator\.dsh\orchestrator`（另有 `orchestrator-gate`），并非交接文档中的 D: 盘路径。

## 评审桥接口
- 通过桥接以 `mode: plan_review` 调用，入参含 `plan_sha256`、`version`、`plan_key`；返回 `verdict`、`score`、`issues`、`suggestions`、`model_used`、`usage`、`session_id`。
- 调用模型为 `workbuddy/hy4flash-free`；stderr 曾出现 LangChain `allowed_objects` 待弃用警告（langgraph checkpoint `JsonPlusSerializer`），可显式传值消除。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "工具链配置",
  "name": "dsh_review_bridge",
  "source_extraction_id": "86684427c38a4c988fbae9e0b80fec19",
  "version": 1,
  "memory_type": "entities"
}
-->