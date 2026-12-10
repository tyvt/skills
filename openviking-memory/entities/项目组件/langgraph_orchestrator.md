# langgraph-orchestrator（实体记录）

---
audit_status: valid
last_checked: 2026-11-29T08:28:39+08:00
verdict_note: 实机核对 dsh/langgraph-orchestrator/config.yaml：24 处 hy4flash-free、deepseek id 下线注释；test_tool_signal_split.py-52 fallback 断言含 hy4flash，描述属实。
---
# langgraph-orchestrator
langgraph-orchestrator 是 D:\repository\skills\dsh 下的编排器配置组件，曾在 2026-11-24 调整模型配置。

## 配置调整
- 2026-11-24 dsh/langgraph-orchestrator/config.yaml 将 15 个 deepseek model id 替换为 hy4flash-free（workbuddy 10、auto 5）。
- 同时更新了描述注释。
- tests/test_tool_signal_split.py:52 的 fallback assertion 同步更新。

## 提交状态
- 未推送提交 636e780b 包含该编排器替换，共两个文件。
- skills 与 langgraph-orchestrator 共用一个仓库提交。

<!-- MEMORY_FIELDS
{
  "category": "项目组件",
  "name": "langgraph_orchestrator",
  "source_extraction_id": "0c611c0031524ac09cd6e187f7e25a27",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "项目组件",
  "name": "langgraph_orchestrator",
  "source_extraction_id": "0c611c0031524ac09cd6e187f7e25a27",
  "version": 1,
  "memory_type": "entities"
}
-->