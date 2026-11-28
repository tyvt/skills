---
audit_status: valid
last_checked: 2026-11-28T14:02:29+08:00
verdict_note: 园区公共收益autonomy/regulation有'是否启用富文本编辑'开关、REGULATION_TYPE工作规则/管理规约/议事规则，与富文本改附件约定一致
---
# 三规文件内容富文本改附件
管理规约/议事规则/工作规则备案详情将「文件内容」由富文本改为附件并兼容历史数据的改造约定。
## 业务规则
- 三份备案详情将「文件内容」从富文本改为附件上传，并隐藏「是否启用富文本编辑」开关。
- 后端保留原富文本字段供历史数据只读；新数据走附件字段。
- 列表/详情展示改为附件下载或预览，避免只读页仍挂载富文本编辑器。
## 验证与归属
- 验证：业主自治迁移产品级修改第 6 条及验收项：富文本改附件、隐藏开关、历史兼容。
- 涉及文件：zhi2-web-admin/src/views/autonomy
- 所属项目：园区公共收益；来源会话：9188dc08-2eb6-4f25-a62a-99cd041edbf7；代码基线：191094f

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "filing_attach_migration",
  "source_extraction_id": "7305906246884e7399822169329ad226",
  "version": 1,
  "memory_type": "entities"
}
-->