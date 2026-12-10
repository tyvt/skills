
# FDC V3 后端与登录
针对 fdc-v3 admin V3 构建进行实机验证和 HTTP 登录时发现的技术配置。

## 网关
- 失效的本地后端网关是 `127.0.0.1:8080`；客户测试网关 `58.210.252.230:9001` 需要 `Host 58.210.252.230`。
- nginx 生成器从网关 URI 的主机派生 `Host` 头，因此把 fdc-v3 uat 重新指向该网关会自动生成所需的 Host。
- 生产网关 `https://fdc.zfcjj.suzhou.gov.cn:8089/sys/fdc/prod-api/` 只服务 v2，对 `/api/v3.0/code` 返回 404，因此无法支持 V3 登录。
- 真正的 V3 后端来自 `.env`：`http://unlimited.g.h5.admin.web.v3.fangdichan.shiqu.suzhou.dev.zhi.com`，base 为 `/api/v3.0`；`/api/v3.0/code` 返回 200 并给出一张 base64 JPEG 验证码。

## 登录流程
- V3 使用 `/api/v3.0/code` 和 `/api/v3.0/security/auth/userLogin`，而不是 `captcha-login.mjs` 默认使用的 v2 路径。
- 开发环境 `/api/v3.0/code` 的响应同时包含 `captcha`（答案）、`uuid` 和图片。
- V3 使用自定义的 `encryptPassword`，而不是验证码登录脚本使用的 G 端 AES 密钥。
- 认证 token 键为 `Admin-Token`（243 字符的 token）；`getInfo` 返回 admin，权限为 `*:*:*`。
- 登录页把 token 存入 sessionStorage；仅设置 token 不够，因为除非应用自身的登录流程也设置 Vuex 状态，否则路由守卫会移除它。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "tech_doc",
  "name": "fdc_v3_login",
  "source_extraction_id": "689f2b1ba6d249378e2c13cc52610881",
  "version": 1,
  "memory_type": "entities"
}
-->