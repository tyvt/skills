
# 苏州防汛 C 端认证与接口
本卡片记录苏州防汛 H5 应用的 token 存储、登录行为、API base 选择与网关代理规则。

## Token 存储
- H5 的 token 使用 sessionStorage 键 flood-token-v1；小程序与 App 使用 uni.storage。
- src/utils/authStorage.ts 提供 authStorageGet、authStorageSet 与 authStorageRemove；isH5Session() 在测试模式下返回 false。
- 登录用户以 JSON 形式存于 LOGIN_USER_KEY；浏览器 eval 写入会触发 SecurityError，因此改用 CDP 的 storage session set。

## 验证码与登录
- GET /api/v2.0/code 返回 uuid 加一张 base64 图片；登录使用 /api/v2.0/security/auth/login 且需要验证码。
- nginx 将 /api/v2.0/ 与 /api/v3.0/ 原样代理到网关 unlimited.c.h5-zhishu.shimin.mobile.v2.suzhufang.shiqu.suzhou.dev.zhi.com，并清除 X-Forwarded-For，因为网关 WAF 拒绝 XFF=127.0.0.1。
- 用户登录使用用户名/密码/图形算术验证码；短信登录使用手机号、身份证后四位与短信验证码。
- 2026-11-25，测试凭据与 {{ov_privacy:default:viking://~/privacy/credential/deploy_env-huishan-g-dev#/values/username}} 所引用的 G 端账号一致。
- 2026-11-27，必须在验证码框按回车才会触发 @confirm="submit"。

## API Base
- src/utils/request.ts 在运行时通过 isConfigured()/getApiBase() 使用 VITE_API_BASE_URL。
- 测试域名为 zhufang.shiqu.suzhou.test.zhishusz.com 与 uzhufang.shiqu.suzhou.test.zhishusz.com。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "authentication",
  "name": "flood_auth_api",
  "source_extraction_id": "0986387b88864528bc28e564b91679e1",
  "version": 1,
  "memory_type": "entities"
}
-->