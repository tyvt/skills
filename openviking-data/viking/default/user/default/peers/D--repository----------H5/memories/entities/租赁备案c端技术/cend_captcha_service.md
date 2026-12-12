# C端图形验证码服务
`CendCaptchaService.java` 是 zhi3-presale 为 C 端登录自建的一次性图形验证码实现（2026-12-11 查证）。

## 定位与依赖
- 路径 `zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/service/impl/CendCaptchaService.java`；`@Service`，注释作者 `zhishu`，日期 2026-12-11。
- 面向 Story1546：参照 `common-framework` 的 `CtAuthPictureCodeServiceImpl` 生成逻辑，但不依赖其类（zhi3-presale 编译期不可见），使用原生 `awt` 出图与 `RedisService`。
- 登录前无 userId，因此 Redis 键用一次性 `clientId`/UUID；常量为 `cend:login:captcha:` 前缀、宽 200、高 80、长度 4。

## 生成
- `generate()` 生成去掉连字符的 UUID 作为 `clientId`，生成 4 位字母数字验证码，并以 `CODE_KEY_PREFIX + clientId` 写入 Redis。
- 图片用 `BufferedImage.TYPE_INT_RGB`、白色背景、`Arial` 粗体 40 号字；字符从 x=50、y=HEIGHT/2 起每个间隔 40 像素随机颜色绘制。
- 画 6 条随机颜色干扰线，随后以 PNG 格式写入 `ByteArrayOutputStream` 并 Base64 编码；返回含 `clientId` 与 `imgBase64` 的 `CaptchaPair`，该对持有 final 字段并提供 getters。

## 校验
- `verify(clientId, code)` 对 null 入参返回 false，读取 Redis 后立即删除键，无论对错都删除以防重放。
- 校验使用 `code.equalsIgnoreCase(cached.toString())`，因此验证码大小写不敏感；缓存不存在则失败。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "租赁备案C端技术",
  "name": "cend_captcha_service",
  "source_extraction_id": "0626eee5676f400b9b933fb420d6d51d",
  "version": 1,
  "memory_type": "entities"
}
-->