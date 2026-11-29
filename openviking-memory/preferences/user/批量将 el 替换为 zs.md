---
audit_status: valid
last_checked: 2026-11-29T18:46:13+08:00
verdict_note: 批量 el-*→zs-* 迁移偏好；仓库内 zs-form/zs-table 等组件广泛存在，替换方向一致（脚本名为举例）。
---
- 在模块迁移中，使用脚本（例如：scripts/normalize-migrated-modules.mjs）批量将 el-form/el-input 组件替换为 zs-*，并移除 require 和 v-waiting，确保通过 npm run build 构建。
- Cursor 会话 875fc450-bf31-4e92-ac86-dd4c8e25223e 的证据，包含 164 个已规范化的文件。

## 验证与归属
- 所属项目：产品2.0
- 验证证据：extracted source=cursor project=产品2.0
- 来源会话：875fc450-bf31-4e92-ac86-dd4c8e25223e


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "主题标题: 批量将 el 替换为 zs",
  "source_extraction_id": "c18dd04fdece418e8abcb823cca38cc0",
  "version": 1,
  "memory_type": "preferences"
}
-->


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->