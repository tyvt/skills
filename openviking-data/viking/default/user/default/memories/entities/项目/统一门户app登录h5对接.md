# 统一门户APP登录H5对接
uni-app (Vue 3) H5 项目，按《统一门户 APP 端登录接口文档 v1.0.0》完成 APP 三重登录对接。

## 接口
- POST /portal/appLogin/captcha：fetchAppLoginCaptcha，返回 {uuid, img}，img 兼容 data: 与裸 base64
- POST /portal/appLogin/sms：sendAppLoginSms，传 phone/captchaUuid/captchaCode
- POST /portal/appLogin/login：appLogin，三重校验，userId long→字符串
- POST /v3.0/portal/appLogin/apps：fetchPortalApps(token)，请求体为空，响应解包 {code, msg, data: PortalApp[]}；token 位置待核对。
- POST /portal/appLogin/sso/jump：jumpToPortalApp；取票与 token 位置细节单独记录。

## 后端依据
- 禅道 1431 = 【苏住房】管理端APP接入统一门户登录；需求：用户登录后按授权展示可查看的业务子系统或业务应用（接口驱动，非前端写死）。
- 后端“应用管理”字段：APPID、应用名称、LOGO、适用范围、对接模式、所属项目、终端、是否启用、排序。
- 前端 PortalApp = {appId, appName, appLogo, authorized} 基本对应后端字段（authorized ↔ 是否启用）。

## 验证与状态
- 截至 2026-11-28 审计有效：portalAuth.ts 的 fetchAppLoginCaptcha、jumpToPortalApp、sso/jump 与 login-design/systems 页面和五接口描述一致。
- 验证以 typecheck + build 为准（均 exit 0）；仓库声明 tools/testing 工作区与 playwright 脚本但目录/配置缺失，未跑单测/E2E。
- 接口路径拼为 /api/v3.0/portal/...（VITE_API_BASE_URL=/api + /v3.0）；若网关 /v3.0 已含代理前缀，只改 portalAuth.ts 的 portalBase() 一处。
- 改动未提交（as of 2026-11-11）。


<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "统一门户APP登录H5对接",
  "source_extraction_id": "9c6f7d41098e44448b1e459c63f5d102",
  "version": 5,
  "memory_type": "entities"
}
-->