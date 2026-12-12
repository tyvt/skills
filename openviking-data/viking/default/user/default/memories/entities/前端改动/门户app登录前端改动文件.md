# 门户APP登录前端改动文件
2026-11-11 统一门户 APP 登录 H5 对接涉及的前端改动文件与职责。

## 登录链路
- `src/utils/portalAuth.ts`（新增）：5 接口封装，统一解包 {code,msg,data}，code≠200 抛 msg，401→“登录已失效”。
- `src/stores/auth.ts`：新增 appLoginAction（存 token+用户信息到本地）、currentUser/logout/isLoggedIn，保留旧密码登录兼容。
- `src/pages/login-design/index.vue`：图形码新接口常驻点击刷新；发短信前强校验图形码、发后无论成败刷新；验证码登录改真实三重校验（手机号+身份证后4位+6位短信码）60秒倒计时；demo 保留直进。

## 页面与样式
- `src/pages/systems/index.vue`：承载应用列表双模式实现（具体行为见门户应用列表双模式记忆）。
- `src/styles/theme.css`：补 `.system-card.disabled`、`.system-loading` 样式。


<!-- MEMORY_FIELDS
{
  "category": "前端改动",
  "name": "门户APP登录前端改动文件",
  "source_extraction_id": "9c6f7d41098e44448b1e459c63f5d102",
  "version": 1,
  "memory_type": "entities"
}
-->