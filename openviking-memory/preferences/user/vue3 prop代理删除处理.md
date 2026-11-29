---
audit_status: invalid
last_checked: 2026-11-29T20:23:13+08:00
verdict_note: 全库检索 deleteFlowableAttr、toRaw 均无命中；记忆所称 task.vue 新增 deleteFlowableAttr 方法未落地，与现状不符。
---
- 在 Vue3 中，`prop` 的 `this.element` 为响应式 Proxy，直接 `delete` 其 `businessObject.$attrs` 会触发只读代理报错。
- 习惯在 `task.vue` 中引入 `toRaw` 并新增 `deleteFlowableAttr` 方法，对原始对象执行 `delete` 以规避 Proxy 限制。
- 验证证据：extracted source=cursor session=438ecac1-fc8f-4115-89d2-b8e10fee8055；涉及文件：task.vue；来源会话ID：438ecac1-fc8f-4115-89d2-b8e10fee8055；代码基线：none

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->