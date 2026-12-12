# uni-app H5 自动化技术要点
源自 uni-app H5 登录及租赁备案表单验证会话，记录 agent-browser 自动化验证时的事件触发、验证码提取、输入方式、控件交互与命令行为要点。

## 命令与脚本行为
- `eval` 只接受普通 JS 表达式（非语句）；可用 IIFE 一次读取多个 input 的 type/placeholder 与验证码 img 的 src。
- PowerShell 把 `@e2` 元素 ref 当数组 splatting，须给 ref 加引号；内联 JS 引号常被改写致求值失败，复杂提取可写 Temp 目录 JS 文件再 evaluate，并用合法选择器或 img 列表 filter；Windows shell 把 `|` 当管道符，含管道 eval 会失败。
- `type` 用法 `agent-browser type <selector> [--clear] [--delay <ms>] [--] <text>`；`--clear` 等选项须在 selector 之后、文本之前，否则报 “Element not found: --clear”。
- 命令执行后 stdout 持有浏览器使进程挂起但结果已返回，用 `timeout` 包裹；中途 kill job 会关闭浏览器导致重启，保持后台复用（无 “launched browser” 即复用成功）；写门禁禁止纯浏览器验证落地临时脚本，改用内联，本次 heredoc 经 stdin 喂入 XHR patch 规避 `|`/`||` 引号问题。
- 2026-12-12 PowerShell 保存 eval 输出的 base64 时出现 FromBase64String 非法字符与 `$out[0].Substring` 作用于 Char 的错误，需先规范 eval 输出和字符串类型再解码。

## v-model 输入同步
- 原生 `fill` 只填 DOM value，不触发 uni-app v-model `input` 事件，Vue data 仍为空、登录停留 `#/` 并提示“请输入用户名”；早期记录建议受控输入用 `type` 键入。
- 2026-12-11 story1546-cend 与 2026-12-12 本地 C 端登录确认：`fill`/`type` 都不能同步 v-model，须用原生 setter 写值并派发 `input` 事件；成功后导航到 `/pages/leaseContract/index`；input 元素读不到 `setupState`，直接点登录验证更省事。
- 2026-12-12 补验：value descriptor 在 `Object.getPrototypeOf(el)` 的 depth=0 直接原型（有 setter/getter），`el.constructor.prototype` 层级错误是上次取不到 value descriptor 的原因；用直接原型 setter 一次性赋值并回读三个输入框后登录成功。
- 2026-12-12 C 端验证码图为 `data:image/png;base64` PNG，200x80、1458 字节。

## 验证码提取与判读
- 验证码图位置/MIME 随页面变化：可为第 3 个 `data:image/jpeg;base64` img（约 2966 字节 JPEG），也可为 PNG；`.login-code` 中 base64 GIF img 实为 JPEG 数据（约 2892B，表达式曾为 8-2 和 3+5）；`find` 偶发返回 undefined，改用 `filter` 重试更稳定。
- 解码先去掉 base64 前缀污染；有效图约 2966 字节 JPEG 需视觉模型多轮确认，solver 可能返回空结果，改用视觉工具直接读图；图形算式易被误读（曾把“9-7”读成“8-7=1”，正确答案 2），须裁剪放大并以用户纠正为准。
- 验证码每次提交后刷新（md5/uuid 变化），须取当前图在同一轮判读+填写，禁用过期图答案。
- captcha-recognizer 技能用 `scripts/solve-captcha.mjs` 调本地 magpie 网关 `http://127.0.0.1:3425/v1/chat/completions`、模型 `auto/deepseek-v4.1-flash`（勿用 `auto/hy3`），默认 `--vote=3 --upscale=2`，支持文件/stdin base64、`--json` 答案/原始回显/置信度；key 默认 `magpie`，Node≥18。
- `scripts/captcha-login.mjs` 推荐 HTTP 级闭环：同一 `/code` 响应取 uuid+图片、stdin base64 不落盘、自动探测 `data/img/image`、空答案换图重试；能用 HTTP 登录就不要 agent-browser 表单，uni-app 若必须填验证码框用 `type` 不用 `fill`。

## 表单控件交互（产权核验）
- uni-picker 为自定义组件，遮罩 `display:none`；`span.click()` 合成事件不触发 Vue 绑定，须用 agent-browser 真实点击触发文本。
- agent-browser 选择器引擎不支持 `:has-text`；可 eval 给目标元素加临时 id 再真实点击；点击点可能被 `div.uni-mask.uni-picker-mask` 覆盖，需先处理遮罩。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "h5_login_automation",
  "source_extraction_id": "ba6c2ea76aa64fda8b0f716d51366f2d",
  "version": 12,
  "memory_type": "entities"
}
-->