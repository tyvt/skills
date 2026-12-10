---
audit_status: valid
last_checked: 2026-12-10T15:07:50+08:00
verdict_note: 抽检-具体file-line证据核对一致(spot-check SysMsgVo无readFlag/flood-token-v1@request.ts-208等),无隐私泄露/测试垃圾/幻觉
---
# 编排器文件读取器
orchestrator 的 `op:"tool"` file_reader 是纯文本加工工具，不能读取本地磁盘文件。

## 已验证限制
- 2026-12-10 尝试用 file_reader 读取 `D:/plan/苏州市区租赁一件事H5/HANDOFF-CHAIN-coowner-card-visibility-hop1-20261210-1437.md` 时，返回当前会话没有本地文件读取能力，只能让用户粘贴或上传后原样返回。
- 读取本地已知精确路径时不要依赖 file_reader；可改用允许的精确读取方式（如 pwsh）或请用户提供内容。

<!-- MEMORY_FIELDS
{
  "category": "dev_tool",
  "name": "file_reader",
  "source_extraction_id": "45f778b6a86d4d3abb2812b9b0f0ce43",
  "version": 1,
  "memory_type": "entities"
}
-->