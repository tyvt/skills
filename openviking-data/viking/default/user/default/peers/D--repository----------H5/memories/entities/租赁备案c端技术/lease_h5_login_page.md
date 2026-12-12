# 租赁H5登录页
`src/pages/login/index.vue` 是苏州市区租赁一件事 H5 的租赁备案 C 端登录页面（2026-12-11 用户提供）。

## 数据与验证码
- 使用 Vue `<script setup>`，引入 `ref`/`onMounted`、`../../api/leaseContract` 的 `captcha`/`login` 和 `useIdentityStore`。
- 维护 `account`、`password`、`captchaCode`、`clientId`、`imgSrc`、`loading`；`onMounted(loadCaptcha)` 初始加载验证码。
- `loadCaptcha()` 调 `captcha()`，设置 `clientId` 和 `imgSrc`，`imgBase64` 若不以 `data:` 开头则加 `data:image/png;base64,` 前缀，并清空 `captchaCode`；失败 toast“验证码加载失败”。

## 登录流程
- `handleLogin()` 先校验账号、密码、验证码均非空，否则 toast“请填写账号、密码和验证码”。
- 登录请求字段为 `account`、`password`、`clientId`、`captcha`；成功后 `identity.setLogin(vo)`、toast“登录成功”，300ms 后 `uni.reLaunch` 到 `/pages/leaseContract/index`。
- 登录失败重新 `loadCaptcha()`，`finally` 中关闭 `loading`。

## 页面展示
- 标题为“租赁备案 · C 端登录”，包含账号、密码、验证码输入框和可点击刷新的验证码图片/占位。
- 登录按钮文案“登 录”，提示“验证码点击图片可刷新”；页面使用居中卡片样式。
- 2026-12-12 静态排查：密码框是 uni-app 原生 `input`，`password` 属性只负责掩码显示；页面未实现 Eye 图标、`password`/`text` 的 `type` 切换逻辑或 `show-password` 组件属性，看不到眼睛不是样式隐藏而是未实现；如需支持需自行写切换按钮（图标 + 切换 `password` 属性）。

<!-- MEMORY_FIELDS
{
  "category": "租赁备案C端技术",
  "name": "lease_h5_login_page",
  "source_extraction_id": "0740bb4d330c4b97a7954a8626696935",
  "peer_id": "D--repository----------H5",
  "version": 2,
  "memory_type": "entities"
}
-->