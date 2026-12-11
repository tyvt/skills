# 重复备案提示页 repeatRecord.vue
src/pages/leaseContract/repeatRecord.vue 是重复备案提示弹窗页，标题为「检测到重复备案」。

## 操作
- back() 返回上一页。
- existing() 跳转 `/pages/leaseContract/detailLeaser`。
- go() 按 __routes 映射静态 HTML key，TAB: 用 switchTab，其余用 navigateTo。

## DOM 操作
- removeCoOwner()/removeFile() 通过 DOM closest 移除对应元素。

<!-- MEMORY_FIELDS
{
  "category": "代码文件",
  "name": "repeat_record_vue",
  "source_extraction_id": "8c1095ce0d6c4db88e9a235e11e3273c",
  "version": 1,
  "memory_type": "entities"
}
-->