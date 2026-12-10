---
audit_status: valid
last_checked: 2026-12-10T15:08:51+08:00
verdict_note: 抽检-具体file-line证据核对一致(spot-check SysMsgVo无readFlag/flood-token-v1@request.ts-208等),无隐私泄露/测试垃圾/幻觉
---
# G 端代理登录与 userLogin 404 根因
task3014-visitlog 链中苏住房 G 端代理登录结果，以及 userLogin「服务未找到」404 的根因分析。

## 代理登录结论
- 登录按钮被验证码刷新层/toast/遮罩覆盖时，用 eval 直接点击按钮绕过遮挡。
- 本地 G 前端（8167）经公司测试网关代理登录后，URL 从 `/#/login` 跳到 `/#/`；首页出现「管理员」「工作中心」，登录态建立。
- 由此确认 G 端登录 500 问题不存在，无需改后端源码。
- 登录成功后剩余验证：确认 service-expand 是否已注册到公司 nacos、4810 的 visitLog 路由，再用浏览器详情页验证 UV 1→2。

## userLogin 404 旧路径根因
- 404「服务未找到」文案来自网关 `GlobalErrorWebExceptionHandler.java:36` 的 NotFoundException，非 nginx 默认 404；所有 userLogin 请求 URL 完全相同，仅 code/uuid 不同，历史 200 请求并存。
- 验证码错误（code=4/14/2）→ checkCapcha 抛异常、filter 拦截返回 200 业务错误；验证码正确（code=11）→ chain.filter 放行 → 网关路由 `lb://common-framework` 找不到实例 → NotFoundException → 404；curl 本地网关 `/v2.0/security/auth/userLogin` 及经 nginx 8165 的空 body 请求均返回 200「验证码不能为空」，从未走到路由转发，不能证明服务可达。
- 网关 error.log 铁证 `503 SERVICE_UNAVAILABLE "Unable to find instance for common-framework"`，最新一条 `15:01:51.500` 与浏览器 404 请求（31536.296，nginx 1.27.0）精确吻合。
- 端口 9211（common-framework）无 LISTENING，jar 存在但进程未启动；旧路径根因不是验证码、不是 nginx、不是路由注册，而是认证服务进程缺失（profile=dev、namespace=suzhou-shiqu-suzhufang-v2、Nacos=`nacos.dev.zhi.com`）。
- 关键坑：网关连 yulin Nacos(192.168.1.110:18848)，认证服务默认 dev(192.168.1.71:8848)，两套不同；启动须注册到 yulin 那套，避免启动后注册到另一套 Nacos。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "zhi2_g_login_404",
  "source_extraction_id": "4e23462ef3a8486c8dd727f75866f825",
  "version": 1,
  "memory_type": "entities"
}
-->