# solve-captcha.mjs（实体记录）


# solve-captcha.mjs
一个 Node.js CAPTCHA OCR 助手，用于识别该房地产平台的登录验证码。

## 配置
- 调用 `http://127.0.0.1:3425/v1/chat/completions` 网关，密钥为 `magpie`。
- 默认视觉模型为 `auto/deepseek-v4.1-flash`；注释警告不要用 `auto/hy3`，因为 hy3 不支持图像识别。
- 默认 `--vote=3` 和 `--upscale=2` 以增强抗噪。

## 行为
- 接受图片路径或 stdin（base64 或原始字节），并以 data URI 发送给模型。
- 算术验证码自行计算结果，字母数字验证码返回 token；对答案做归一化。
- 2026-12-09，它返回空答案且退出码为 0，尽管验证码图片有效（3011 字节）；而直接用 curl 携带 data URI 图片、模型 `auto/deepseek-v4.1-flash` 请求则返回答案 `5`。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "program",
  "name": "captcha_solver",
  "source_extraction_id": "096dc74fbfbf44c2b69595b435d525ed",
  "version": 1,
  "memory_type": "entities"
}
-->