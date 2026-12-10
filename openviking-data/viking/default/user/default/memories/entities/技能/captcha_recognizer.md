# captcha-recognizer 验证码识别技能
用本地 magpie 视觉网关识别算术型或字母数字图片验证码，供 Playwright/E2E 与脚本自动登录使用。

## 能力与前置
- 核心脚本 `scripts/solve-captcha.mjs` 调 `http://127.0.0.1:3425/v1/chat/completions`，模型 `auto/deepseek-v4.1-flash`；勿用不支持识图的 `auto/hy3`。
- 已知目标：苏州市房地产综合服务平台（商品房）`/api/v3.0/code` 返回 `{code, data: base64图片, captchaOnOff:true, uuid}`，算术图需填运算结果加 `uuid`。
- 前置：magpie 网关可用，key `MAGPIE_GATEWAY_KEY` 默认 `magpie`，Node ≥18。

## 用法
- 识别单图：`node scripts/solve-captcha.mjs <图片路径> [--json]`，支持 stdin base64；`--vote=K` 多次取众数、`--upscale=N` 放大、`--model=NAME` 覆盖模型。
- `--json` 输出 `answer`/`raw`/`confidence`（high=算式自算、medium=纯结果或文本、low=离谱值）。
- `scripts/captcha-login.mjs` 一条命令闭环登录：uuid 与图片同源、走 stdin base64 不落盘、空答案换图、字段自动探测、默认抗噪；优先 HTTP 级登录，uni-app 验证码框用 `type` 而非 `fill`。

<!-- MEMORY_FIELDS
{
  "category": "技能",
  "name": "captcha_recognizer",
  "source_extraction_id": "caf71e933cf14baeab2038eb2f9d4e67",
  "version": 1,
  "memory_type": "entities"
}
-->