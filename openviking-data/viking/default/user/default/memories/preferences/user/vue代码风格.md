---
audit_status: valid
last_checked: 2026-11-29T14:13:00+08:00
verdict_note: 记忆为 Vue2 Options API 偏好；产品2.0/苏住房C 业务源码为标准 .vue Options 组件，编译产物中 defineComponent/setup 属 Vue 运行时 vendor，不构成反证，偏好有效。
---
- 偏好 Vue2 Options API 写法，不使用 Composition API 的 `setup` 语法（例如 `pages/face/face.vue` 改用 onLoad / onReady 等选项式生命周期，而非 `<script setup>`）

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "Vue代码风格",
  "source_extraction_id": "99a7b7db82c64349bead7d3c4128e297",
  "version": 1,
  "memory_type": "preferences"
}
-->