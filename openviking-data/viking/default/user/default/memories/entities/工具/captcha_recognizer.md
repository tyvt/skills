# 验证码识别工具（captcha-recognizer）
该工具用于识别算术型或字母数字文本型图片验证码，供 Playwright/E2E 与脚本自动登录使用。

## 用途与前提
- 核心脚本 `scripts/solve-captcha.mjs` 调本地 magpie 视觉网关 `http://127.0.0.1:3425/v1/chat/completions`，模型为 `auto/deepseek-v4.1-flash`，做 OCR，算术题会自动计算结果。
- 适用于登录页有图片验证码且脚本/E2E 需自动填写的场景；已知目标苏州市房地产综合服务平台（商品房）`/api/v3.0/code` 返回 `{ code, data: base64图片, captchaOnOff: true, uuid }`，验证码为算术图 `a+b=?`，需填运算结果和 uuid。
- 其它带算术/文本图片验证码的站点同样适用；前置条件是 127.0.0.1:3425 上 magpie 网关可用，且模型支持图片输入。
- 勿用 `auto/hy3`，因为 hy3 不支持识图；脚本默认 key 回退为 `magpie`；Node 需 18 及以上以使用内置 fetch。

## 直接识别
- Skill 基础目录为 `C:\Users\Administrator\.dsh\skills\captcha-recognizer`，相对路径需先按该目录解析，引用资源只在需要时加载。
- 文件识别命令为 `node scripts/solve-captcha.mjs D:/path/captcha.jpg`，加 `--json` 输出结构化结果；stdin 可用 base64（可带 data: 前缀）配合 `-`。
- `--vote=K` 表示 K 次独立识别取众数（默认 3，K>1 时 temperature=0.3，平票按 confidence 等级优先）；`--upscale=N` 默认 2，并与 vote 合并为 `vote = max(vote, N)` 且提示放大图片细节；`--model=NAME` 覆盖默认模型。
- `--json` 输出 `answer`（答案）、`raw`（模型原始回显）、`confidence`（`high` 表示从算式自算，`medium` 表示纯结果或文本，`low` 表示离谱值且 answer 可能为空）。
- 退出码 0 表示成功，1 表示失败，失败原因写入 stderr。

## 闭环登录脚本
- `scripts/captcha-login.mjs` 把取码、识别、登录、判 token、退出封成一条命令；uuid 与图片同源，一次 `/code` 响应同时提供 uuid 和 base64，避免多次取码覆盖导致失配。
- 识别走 stdin base64，不落盘，规避 MSYS `/tmp` 与 Windows 临时路径不一致导致的 `FileNotFoundError`/`Device or resource busy`。
- 识别失败或 answer 为空时直接换图重试，不吞 stderr，也不拿空验证码提交；`/code` 返回 `data`/`img`/`image` 都能由 `fetch-captcha.mjs:pickImageField` 识别。
- 优先使用 HTTP 级登录，避免 agent-browser 表单；uni-app 页面若必须填验证码框，用 `type` 键入，不能用 `fill`，因为 v-model 不响应。

## 环境与默认值
- `CAPTCHA_VISION_MODEL` 默认 `auto/deepseek-v4.1-flash`。
- `CAPTCHA_GATEWAY_URL` 默认 `http://127.0.0.1:3425/v1/chat/completions`。
- `MAGPIE_GATEWAY_KEY` 默认 `magpie`，脚本已内置回退。


<!-- MEMORY_FIELDS
{
  "category": "工具",
  "name": "captcha_recognizer",
  "source_extraction_id": "a99e9a3db5ff4d4d8d3c56378ca819aa",
  "version": 1,
  "memory_type": "entities"
}
-->