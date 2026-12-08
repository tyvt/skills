# captcha-recognizer
用于识别图片验证码答案的 DSH 技能，支持算术计算与字母数字文本识别，供 Playwright/E2E 和脚本自动登录使用。

## 位置与用途
- 技能资源从基础目录 `C:\Users\Administrator\.` 按相对路径 `dsh\skills\captcha-recognizer` 解析；另有 DSH Web 无需重启即可使用的 junction `C:\Users\Administrator\.dsh\skills\captcha-recognizer` → `D:\repository\skills\captcha-recognizer`。
- 核心脚本为 `scripts/solve-captcha.mjs`；可选脚本包括 `scripts/fetch-captcha.mjs` 和推荐的闭环登录脚本 `scripts/captcha-login.mjs`。
- 已知目标：苏州市房地产综合服务平台（商品房）；`/api/v3.0/code` 返回 `{ code, data: base64图片, captchaOnOff:true, uuid }`，验证码为算术图 `a+b=?`，需填运算结果并传 `uuid`。

## 识别功能
- 识别算术验证码图（`5+4=?`、`12-3=?`、`6×7=?`）和字母数字文本验证码；算术支持 `+ - * / × ÷`，文本识别区分大小写。
- 输入为文件路径或 stdin base64（可带 `data:` 前缀）；验证码也可用已验证的 selector+jpeg 形式截取，示例算式 `1×7=?`。
- `--json` 输出 `answer`、`raw`、`confidence`（`high`=从算式自算 / `medium`=纯结果或文本 / `low`=离谱值，`answer` 可能为空）；退出码 0 成功、1 失败，stderr 含原因。
- 默认 `--vote=3` 与 `--upscale=2`；`vote=K` 取 K 次独立识别众数，K>1 时 `temperature=0.3`，平票按 confidence 优先，upscale 通过 `vote=max(vote,N)` 合并；`--model=NAME` 可覆盖默认模型。

## 登录流程
- `captcha-login.mjs` 把取码→识别→登录→判 token→退出封成一条命令；uuid 与图片来自同一 `/code` 响应，同会话须复用 uuid，base64 经 stdin 传递不落盘，空答案直接换图不提交，`data`/`img`/`image` 字段自动探测。
- 优先 HTTP 级登录而非 agent-browser 表单；uni-app 若必须填验证码框用 `type` 而非 `fill`（v-model 不响应）；浏览器表单不可避免时用原生 DOM click 提交，因为 `.login-button` 可能被底部浮层遮挡。
- 环境变量：`CAPTCHA_VISION_MODEL` 默认 `auto/deepseek-v4.1-flash`；`CAPTCHA_GATEWAY_URL` 默认 `http://127.0.0.1:3425/v1/chat/completions`；`MAGPIE_GATEWAY_KEY` 默认 `magpie`；勿用 `auto/hy3` 因不支持识图；需 Node ≥ 18（内置 fetch）。
- 密码等私有凭据须用完整 owner-bound URI 解析，简写形式返回 INVALID_ARGUMENT（2026-12-01 确认）；交接文档第 8 节列出三条排障路径：直接用 curl 调网关、调用 normalizeAnswer、或临时 patch CLI guard。

## 评估与已知问题
- 2026-11-14 根因复查：`auto/hy3` 已于 2026-11-09 确认不支持识图，但仍是 `solve-captcha.mjs` 第 21 行默认值，且 SKILL.md 错误称 hy3 支持图片。
- 本地 magpie 测试：普通噪声下 24 张图 `auto/hy3` 70.8%（17/24）、`auto/deepseek-v4.1-flash` 100%（24/24）；极端噪声下 30 张图两者约 53-57%，K=5 多数投票提升到 73.3%。
- 优化杠杆：P0 把默认模型改为 `auto/deepseek-v4.1-flash`（70.8%→100% 零成本）；P1 加 K=3 多数投票、有效性检查和可选 2-3× 放大；P2 加刷新重试与多模型回退。评估报告在 `D:\nepository\skills\.tmp_cap\captcha-evaluation.md`，仅评估未改代码，代码改动须走计划→评审→确认。
- 2026-12-01 模型列表变为 `auto/hy4flash-free`，而 solver 默认 `auto/deepseek-v4.1-flash` 仍存在。
- 2026-12-01 `solve-captcha.mjs` 静默退出（exit=0、无输出），为 hop16 成功后的回归，疑似 Windows 路径下尾部 CLI guard 不匹配。


<!-- MEMORY_FIELDS
{
  "category": "DSH技能",
  "name": "captcha-recognizer",
  "source_extraction_id": "d42d509504e4446898f305811947ee3a",
  "version": 4,
  "memory_type": "entities"
}
-->