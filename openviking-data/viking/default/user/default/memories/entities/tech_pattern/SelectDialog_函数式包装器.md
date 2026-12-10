---
audit_status: valid
last_checked: 2026-11-26T11:34:30+08:00
verdict_note: 实机核对zs-select-dialog-func.vue-738精确命中this.$emit('setData',this.singleChoice?...)；singleChoice/visible.sync/bizState-2(547)/setData后不自动关闭均属实，行号与描述吻合。
---
# SelectDialog 函数式包装器
位于 @/components/zs-select-dialog/zs-select-dialog-func.vue 的公共选择对话框组件，用于替代手工实现的 zs-dialog + zs-table + zs-pagination + keyword-search 弹窗。

## Props
- `visible`: 使用 `:visible.sync` 绑定；通过同步变量或 `update:visible` 事件关闭。
- `url`: 数据分页 API，例如 `/presale/versionManagement/page`。
- `rowKey`: 行键字段，例如 `versionNo`。
- `method`: HTTP 方法，例如 `post`。
- `singleChoice`: 用于单选还是多选的 boolean；`title`: 对话框标题；`columns` slot：表格列，例如 index / versionNo / versionName。

## 发出的事件
- `setData`: 由 `handlePick` 发出（第 738 行：`this.$emit('setData', this.singleChoice ? this.selection[0] : this.selection)`），携带选中的一行或多行。

## 行为
- 发出 `setData` 后不会关闭对话框；使用方必须关闭它（父组件处理函数将 `:visible.sync` 变量设为 false，或包装器重新发出 `update:visible` false）。
- 自动注入 `bizState`（例如 `2`）；无需手动传递。
- 参考 `detail.vue` 使用 `@setData="pickProject"`，其中 `pickProject` 将绑定的标志位设为 false 以关闭。

## 包装器模式
- 通过 `$attrs`/`$listeners` 转发 SelectDialog，以保持父组件的 `@set` / `:visible.sync` 契约不变。
- 将 `setData` 重新发出为 `set`；在 `setData` 处理函数中也发出 `update:visible` false，以便选择后关闭对话框。
- 原因：原本手工实现的对话框通过 `close()` 自行关闭，但父组件 `setContractData` 不会关闭对话框。

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "select_dialog_wrapper",
  "source_extraction_id": "ef5736cf1d484315a431a1188e09c110",
  "version": 1,
  "memory_type": "entities"
}
-->