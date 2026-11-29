---
audit_status: valid
last_checked: 2026-11-29T20:23:13+08:00
verdict_note: 涉及文件 IframePage/index.vue、placeDmsp.js、InnerLink/index.vue 均在 苏州市房地产监测V3/zhi2-web-admin 实存；内容为调试过程记录，无幻觉或违规。
---
# 地名菜单 iframe 调试
在 苏州市房地产监测V3 项目中，通过 iframe 加载的地名菜单出现加载异常；已排除四种常见原因。

## 已排除的原因
- URL 格式无效
- admin token 无效
- X-Frame-Options 拦截（nginx 9996 无此 header）
- localStorage 跨域拦截

## 后续步骤
- 仍需检查 F12 Console、iframe src 和 Network 状态码以定位根本原因。

## 验证与文件
- 验证证据: src=苏州市房地产监测V3/057.md
- 涉及文件: src/views/IframePage/index.vue; src/utils/placeDmsp.js; src/views/placeApproval/index.vue; src/views/InnerLink/index.vue; src/layout/index.vue; src/utils/auth.js; .pi-tmp-iframe-probe.mjs; .pi-tmp-xorigin.mjs
- 所属项目: 苏州市房地产监测V3; session: 01a166fb-f5cc-764e-99b7-41f862b396d5

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->