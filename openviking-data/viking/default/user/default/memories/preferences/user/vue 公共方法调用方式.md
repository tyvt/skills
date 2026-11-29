---
audit_status: valid
last_checked: 2026-11-29T20:23:13+08:00
verdict_note: 合理编码规范偏好（显式 import 替代 this/$ 原型调用），无幻觉/测试垃圾/隐私违规。
---
- 禁止通过 this.xxx 或 $xxx 调用挂在 Vue 原型上的方法，避免隐式全局依赖，跨模块复用与静态检查不友好。
- 凡是可抽成公共方法的逻辑，一律用显式 import 引入函数再调用，不通过 this 或 $ 前缀访问原型方法。
- 抽公共方法时，将调用方需要差异化的部分（如服务名）做成入参。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->