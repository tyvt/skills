# 后端 ctAuth 认证模块
后端仓库 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend` 的 `common-framework` 中 `com.zhishu.security.ctAuth` 包提供认证与图片验证码能力，可作为租赁 H5 登录验证码的复用基础设施（2026-12-11 查证）。

## 图片验证码服务
- 接口 `CtAuthPictureCodeService`（`com.zhishu.security.ctAuth.service`）声明 `String generateCaptcha(Long userId) throws IOException`，作者 sc，创建于 2023-07-24。
- 实现 `CtAuthPictureCodeServiceImpl`（`...service.impl`，标注 `@Service`）注入 `RedisService`：画布 200×80，4 位验证码，Arial BOLD 40 号字体，绘制 6 条随机干扰线，返回 Base64 图片。
- 验证码文本存入 Redis，key 为 `CtConstants.CT_PICTURE_CODE + CtConstants.CT_REDIS_SPLIT + userId`；实现作者 sc，创建于 2023-07-24。

## 认证控制器
- `CtAuthController` 标注 `@RestController`、`@RequestMapping("/security/ctAuth")`，注入 `CtAuthService` 与 `CtUserService`。
- 接口包括 `POST /loginOrSign`（手机验证码登录或注册）、`POST /getTokenV1`、`POST /register`（手机号注册）、`POST /justLogin`（用户名密码登录）、`POST /profile`（查询当前用户信息）、`POST /changePhone`（更换手机号）。
- `justLogin` 将密码转小写后调用 `ctAuthService.justLogin(phone, password.toLowerCase(), httpHeaders)`；`loginOrSign` 调用 `ctAuthService.loginOrSign(phone, smsCode, httpHeaders)`。

## 响应 VO
- `CtAuthAccessTokenResponseVo`（`com.zhishu.security.ctAuth.domain`，`@Builder @Data`）仅有 `String accessToken` 字段（Schema 描述“登录之后的token返回值”）；2026-12-11 确认 `justLogin` 返回响应已含 token，可直接复用，无需另调 TokenService/CtUserService。

<!-- MEMORY_FIELDS
{
  "category": "后端认证模块",
  "name": "ctauth_auth_module",
  "source_extraction_id": "4bacef2816344d60b2abd456e0661677",
  "version": 2,
  "memory_type": "entities"
}
-->