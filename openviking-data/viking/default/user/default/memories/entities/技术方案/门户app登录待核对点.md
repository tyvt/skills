# 门户APP登录待核对点
截至 2026-11-11，统一门户 APP 登录 H5 对接仍有接口字段、token 读取位置和体验差异待核对。

## 接口核对
- `/apps` 的 HTTP 方法：代码默认 POST，需确认后端实际 GET 还是 POST。
- token 读取位置：需确认后端 `/apps` 从 Authorization 头还是请求体读 token。
- 字段全名：`appId/appName/appLogo/authorized` 需与 2.4 接口文档逐一核对，尤其 authorized 后端是否叫 `isEnabled/enabled`。

## 实现细节
- `fetchPortalApps` 只放 Bearer 头，`jumpToPortalApp` 头+体都有且每次现取新票、绝不缓存 `redirectUrl`。
- demo→remote 体验差异：写死副标题（项目台账·考评监管）+固定配色，remote 变通用“点击进入”+轮转配色。


<!-- MEMORY_FIELDS
{
  "category": "技术方案",
  "name": "门户APP登录待核对点",
  "source_extraction_id": "9c6f7d41098e44448b1e459c63f5d102",
  "version": 1,
  "memory_type": "entities"
}
-->