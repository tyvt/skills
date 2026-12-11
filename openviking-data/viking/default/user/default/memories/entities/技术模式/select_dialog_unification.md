# SelectDialog 组件统一收口
新增 ApplyRevokeSelect 并在 index.js 导出，将多个弹窗组件统一收口至 SelectDialog.open。

## 变更内容
- 新增 `ApplyRevokeSelect` 并于 `index.js` 导出
- 将 `noticeChange/detail.vue`、`guarantee/detail.vue`、`progress` 系列组件及 `ExtractJgxmDialog` 等统一收口至 `SelectDialog.open`

## 涉及文件
- `src/views/components/SelectDialog.vue`
- `src/views/supervision/agreement/account/components/BankSelectionDialog.vue`、`OpenBankDialog.vue`
- `src/views/supervision/agreement/xy/components/BranchOneDialog.vue`
- `src/components/zs-select-dialog/zs-select-dialog.vue`、`zs-select-dialog-func.vue`
- `src/styles/index.scss`、`src/views/supervision/agreement/jgxm/components/ProjectNameDialog.vue`

## 验证与归属
- 验证证据：extracted source=cursor project=苏州市房地产监测V3
- 验证证据：src=苏州市房地产监测V3/023.md
- 来源会话ID：c030d1b1-f5f1-4b79-ae7f-2285cd482609
- 所属项目：苏州市房地产监测V3；代码基线：none

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "select_dialog_unification",
  "source_extraction_id": "c8cd94ffa4ce42a3a5730627e73fbd8c",
  "version": 1,
  "memory_type": "entities"
}
-->