# captcha-recognizer 验证码识别技能
本地用于识别算术型/文本型图片验证码、供自动化登录使用的技能与脚本。

## 位置与模型
- 技能目录 `C:\Users\Administrator\.dsh\skills\captcha-recognizer`；相对路径按该目录解析。
- 视觉网关 `http://127.0.0.1:3425/v1/chat/completions`，默认模型 `auto/deepseek-v4.1-flash`；勿用不支持识图的 `auto/hy3`。
- key 环境变量 `MAGPIE_GATEWAY_KEY` 默认 `magpie`；Node ≥ 18 用内置 fetch。

## 脚本
- `scripts/solve-captcha.mjs`：识别单张验证码；`--vote=K`（默认 3）取众数、`--upscale=N`（默认 2）、`--model=NAME` 覆盖模型、`--json` 输出 answer/raw/confidence。
- `scripts/captcha-login.mjs`：一条命令闭环取码→识别→登录→判 token；uuid 与图片同源、走 stdin base64 不落盘、空答案换图、字段自动探测；HTTP 级登录优先于 agent-browser 表单。
- `scripts/fetch-captcha.mjs`：取验证码图，`pickImageField` 支持 data/img/image 字段。

## 已知目标与踩坑
- 目标站点苏州市房地产综合服务平台（商品房）`/api/v3.0/code` 返回 `{code, data: base64图, captchaOnOff:true, uuid}`，算术图需填运算结果 + uuid；uni-app 页面验证码框用 type 而非 fill（v-model 不响应）。
- 2026-12-07：solve-captcha.mjs 报网关 HTTP 400（`invalid_request_error`／供应方 400101），回退为直接解码图片用 vision 读图成功。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "技术模式",
  "name": "captcha_recognizer_skill",
  "source_extraction_id": "d35d711502804da0af11139cba3ef5b9",
  "version": 1,
  "memory_type": "entities"
}
-->