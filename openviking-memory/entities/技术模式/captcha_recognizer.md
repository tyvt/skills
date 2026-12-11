# 验证码识别技能（captcha-recognizer）
该技能用本地视觉网关识别算术型或字母数字文本型图片验证码，供 Playwright/E2E 与脚本自动登录使用。

## 功能与模型
- 基础目录为 `C:\Users\Administrator\.dsh\skills\captcha-recognizer`，相对路径需先按该目录解析。
- 核心脚本 `scripts/solve-captcha.mjs` 调本地 magpie 视觉网关 `http://127.0.0.1:3425/v1/chat/completions` 做 OCR，算术题会自动计算答案。
- 默认模型为 `auto/deepseek-v4.1-flash`；不要用 `auto/hy3`，因为它不支持识图。
- 前置条件是 `127.0.0.1:3425` 上有支持图片输入的模型，且 Node ≥ 18（使用内置 fetch）。
- key 使用环境变量 `MAGPIE_GATEWAY_KEY`，默认值为 `magpie`，脚本内置回退。

## 识别脚本
- 可直接识别文件：`node scripts/solve-captcha.mjs D:/path/captcha.jpg`，也可用 `--json` 输出结构化结果；支持 stdin base64。
- 抗噪参数默认已启用：`--vote=3` 表示 3 次独立识别取众数，`--upscale=2` 会与 vote 合并并在提示中强调放大细节。
- `--model=NAME` 可覆盖 `CAPTCHA_VISION_MODEL` 或默认值；`CAPTCHA_GATEWAY_URL` 默认是 `http://127.0.0.1:3425/v1/chat/completions`。
- `--json` 输出 `answer`、`raw`、`confidence`；`high` 表示从算式自算，`medium` 表示纯结果或文本，`low` 表示离谱值且 answer 可能为空。
- 退出码 0 表示成功，1 表示失败，失败原因写入 stderr。

## 登录闭环与注意事项
- 登录闭环脚本的参数、流程与 token 处理见实体卡「captcha-login.mjs 验证码登录脚本」。
- 已知目标为苏州市房地产综合服务平台（商品房）：`/api/v3.0/code` 返回 `{ code, data: base64图片, captchaOnOff:true, uuid }`，验证码为算术图 `a+b=?`，需填运算结果并携带 `uuid`。
- uuid 与图片来自同一次 `/code` 响应，避免多次取码覆盖导致失配。
- 识别通过 stdin base64 传递，不落盘，避免 MSYS `/tmp` 与 Windows 临时路径不一致；`/code` 返回 `data`/`img`/`image` 字段都能被 `fetch-captcha.mjs:pickImageField` 识别。
- uni-app 页面若必须填验证码框，要用 `type` 键入，不能用 `fill`，因为 v-model 不会响应 fill。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "captcha_recognizer",
  "source_extraction_id": "90dab15087d2489ababfb0a53b711dad",
  "version": 1,
  "memory_type": "entities"
}
-->