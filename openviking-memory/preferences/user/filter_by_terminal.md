---
audit_status: valid
last_checked: 2026-11-27T06:54:31+08:00
verdict_note: 产品2.0 zs-search-form.vue 在、searchFormVisibility.js 为 0，与记忆所述『回退并删除该文件』一致。
---

- 回滚 `zs-search-form.vue` 并删除 `searchFormVisibility.js`，去掉共用组件的黑盒逻辑。
- 各列表页在自身 `formItems` 计算属性内按 `terminalType` 过滤搜索条件（例如在 B 端隐藏企业名称），按角色隐藏搜索条件。


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "filter_by_terminal",
  "source_extraction_id": "c897409ca5db4fc997b9baffac0093bb",
  "version": 1,
  "memory_type": "preferences"
}
-->