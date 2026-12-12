# captcha-recognizer 验证码识别技能
captcha-recognizer 是用本地 magpie 视觉网关识别图片验证码（算术型或字母数字文本型）的 DSH 技能，供 Playwright/E2E 与脚本自动登录使用。

## 核心脚本与网关
- 技能目录 `C:\Users\Administrator\.dsh\skills\captcha-recognizer`，核心脚本 `scripts/solve-captcha.mjs` 调 magpie 视觉网关 `http://127.0.0.1:3425/v1/chat/completions`，默认模型 `auto/deepseek-v4.1-flash`（勿用不支持识图的 `auto/hy3`），算术题自动算结果。
- 环境变量：`CAPTCHA_VISION_MODEL` 默认 `auto/deepseek-v4.1-flash`，`CAPTCHA_GATEWAY_URL` 默认上述地址，`MAGPIE_GATEWAY_KEY` 默认 `magpie`；需 Node ≥ 18（内置 fetch）。
- 用法：`node scripts/solve-captcha.mjs <图片路径或-> [--vote=K] [--upscale=N] [--model=NAME] [--json]`；支持文件或 stdin base64（可带 data: 前缀），退出码 0 成功、1 失败。
- 抗噪参数默认已开启：`--vote=K` 默认 3（K>1 时 temperature=0.3，平票按 confidence 优先），`--upscale=N` 默认 2 并与 vote 合并（vote=max(vote,N)）且提示放大细节。
- `--json` 输出 `answer`（答案）、`raw`（模型原始回显）、`confidence`（high=算式自算 / medium=纯结果或文本 / low=离谱值，answer 可能为空）。

## 登录闭环与目标站点
- `scripts/captcha-login.mjs` 把取码→识别→登录→判 token→退出封成一条命令：uuid 与图片同源（一次 /code 响应同时给 uuid+base64）、走 stdin base64 不落盘、空答案直接换图不吞 stderr、字段自动探测 data/img/image、默认 --vote=3 --upscale=2。
- 能用 HTTP 级登录就不用 agent-browser 表单；uni-app 页面若必须填验证码框，用 `type` 键入、不能用 `fill`（v-model 不响应）。
- 已知目标：苏州市房地产综合服务平台（商品房）`/api/v3.0/code` 返回 `{ code, data: base64图片, captchaOnOff:true, uuid }`，验证码为算术图 `a+b=?`，需填运算结果 + `uuid`。


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "captcha_recognizer_skill",
  "source_extraction_id": "cbbe498fca97459ab10d5a135ee8faa1",
  "version": 1,
  "memory_type": "entities"
}
-->