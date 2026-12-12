# CendCaptchaService
`CendCaptchaService` 是 zhi3-presale 自建的 C 端登录验证码服务，不依赖 common-framework（2026-12-11 查证）。

## 接口
- 方法签名 `verify(clientId, code) -> boolean`，用于校验 C 端登录图形验证码。

## 校验规则
- 验证码一次性使用；无论验证码对错都会删除验证码以防重放。
- Redis key 前缀为 `cend:login:captcha:`。


<!-- MEMORY_FIELDS
{
  "category": "后端认证模块",
  "name": "cend_captcha_service",
  "source_extraction_id": "da4644c69c664d649c040586f938419b",
  "version": 1,
  "memory_type": "entities"
}
-->