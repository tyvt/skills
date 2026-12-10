# captcha-recognizer 验证码识别技能
captcha-recognizer 用于识别算术型或字母数字图片验证码，供 Playwright、E2E 和自动登录脚本填写答案。

## 使用范围
- 技能资源目录为 `C:\Users\Administrator\.dsh\skills\captcha-recognizer`，相对路径 `dsh\skills\captcha-recognizer` 按 `C:\Users\Administrator\.` 解析并按需加载。
- 登录页有图片验证码且脚本或 E2E 需要自动填时使用该技能；其它带算术或文本图片验证码的站点同样适用。
- 验证码可为算术题（如 `5+4=?`、`12-3=?`、`6×7=?`）或字母数字文本型。
- 已知目标：苏州市房地产综合服务平台（商品房）`/api/v3.0/code` 返回 `{ code, data: base64图片, captchaOnOff:true, uuid }`，验证码为算术题 `a+b=?`，登录需填运算结果和 `uuid`。

## 识别脚本
- `scripts/solve-captcha.mjs` 调本地 magpie 视觉网关 `http://127.0.0.1:3425/v1/chat/completions`、模型 `auto/deepseek-v4.1-flash` 做 OCR；`auto/hy3` 不支持识图，勿用。
- 前置条件是 magpie 网关可用和 Node ≥ 18；`MAGPIE_GATEWAY_KEY` 默认 `magpie` 且脚本内置回退，`CAPTCHA_VISION_MODEL` 与 `CAPTCHA_GATEWAY_URL` 分别默认上述模型和网关。
- 支持 `node scripts/solve-captcha.mjs <图片路径>`、`--json`、stdin base64（可带 `data:` 前缀）或原始二进制和 `-`；退出码 0 成功、1 失败，`--json` 输出 `answer`、`raw`、`confidence`（high=从算式自算，medium=纯结果/文本，low=离谱值且 answer 可为空）。
- 技能文档默认抗噪为 `--vote=3 --upscale=2`；`--vote=K` 取 K≥1 次识别众数（K>1 时 temperature=0.3，平票按 confidence），`--upscale=N` 放大并令 vote=max(vote,N)，`--model=NAME` 覆盖模型。
- `D:\repository\skills\captcha-recognizer\scripts\solve-captcha.mjs` 注释写默认 vote=1、upscale=1；脚本提示词要求算术题只输出最终数字、乘除用 `*` 和 `/`、字母数字区分大小写，`normalizeAnswer` 自行提取算式计算而不采信模型结果。

## 登录闭环
- `scripts/captcha-login.mjs` 把取码、识别、登录、判 token、退出封成一条命令，uuid 与图片同源以避免多次取码失配。
- 识别走 stdin base64 不落盘，规避 Windows/MSYS 临时路径不一致；空答案或识别失败直接换图重试，绝不拿空验证码提交。
- `/code` 返回字段自动探测 `data`/`img`/`image`，由 `fetch-captcha.mjs:pickImageField` 处理。
- 优先 HTTP 级登录而不是 agent-browser 表单；uni-app 页面若必须填验证码框，用 `type` 键入而不用 `fill`，因为 `v-model` 不响应。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "captcha_recognizer_skill",
  "source_extraction_id": "06742a849e1a41a582273fff7cd0dc0f",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->