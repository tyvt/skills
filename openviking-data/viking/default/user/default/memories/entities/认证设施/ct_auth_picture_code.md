# CtAuthPictureCodeService
`CtAuthPictureCodeService` 是苏服办 C 端登录改造可复用的图形验证码设施，生成 base64 PNG 并按 key 存入 Redis。

## 接口与实现
- 接口位于 `com.zhishu.security.ctAuth.service.CtAuthPictureCodeService`，定义 `String generateCaptcha(Long userId) throws IOException`。
- 实现为 `com.zhishu.security.ctAuth.service.impl.CtAuthPictureCodeServiceImpl`，注入 `RedisService`。
- `CtConstants.CT_PICTURE_CODE` 定义于 `common-utils/src/main/java/com/zhishu/common/core/constant/CtConstants.java:21`。
- `CtAuthServiceImpl.java:503` 调 `ctAuthPictureCodeService.generateCaptcha(loginUser.getUserId())`；`:431` 有按同一 Redis key 读取图片码的注释代码。

## 生成规则
- 画布常量 `WIDTH=200`、`HEIGHT=80`、`CODE_LENGTH=4`，白色背景，字体 Arial BOLD 40。
- 生成 4 位随机验证码文本，随机颜色绘制字符（起始 x=50，步进 40），并绘制 6 条随机干扰线。
- 文本保存到 Redis key `CtConstants.CT_PICTURE_CODE + CtConstants.CT_REDIS_SPLIT + userId`；图片经 `ImageIO.write(..., "png", ...)` 与 Base64 编码返回。
- 登录前尚无 uid，2026-12-11 批准方案要求为 C 端 captcha 端点改用一次性 `clientId`/uuid 会话键。

<!-- MEMORY_FIELDS
{
  "category": "认证设施",
  "name": "ct_auth_picture_code",
  "source_extraction_id": "1621a0bc7788405b84d2a7b7c54daddf",
  "version": 1,
  "memory_type": "entities"
}
-->