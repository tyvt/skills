# zhi3 管理端 H5（8098）验证码登录要点
苏州房产管理端 H5 在 8098 用区县账号实机登录的接口、验证码流程与踩坑。

## 登录链路
- `POST /api/v3.0/security/auth/userLogin` 登录；`POST /api/v3.0/code` 取验证码；HTTP 200 且 body code=500「验证码错误」表示验证码不对。
- 提交体须带前端加密密码（如 `NE3Cqwy3nFw3Nna6VXxScQ==`）；明文会报「密码格式错误」。
- 验证码为算术图（如 `6*9=?`），图片与 uuid 同轮绑定且短时效，识别过久会过期。
- 登录成功跳 `http://localhost:8098/#/home/todo`；登录态在 sessionStorage 的 `Admin-Token`。

## 取码与提交坑
- `getCode()`（`login.vue:430` 的 `this.$post('/code')`，skipCrypto）取 base64 验证码图，实际路径 `/api/v3.0/code`（`VITE_APP_BASE_API='/api/v3.0'`）；初始占位「点击刷新」（`.login-code-placeholder`），盲点无效。
- 禁止手动 `fetch('/code')`：后端会生成新验证码（uuid=B），页面 img/前端 uuid 仍是 A，提交 code(X)+uuid(A) 必失败；只刷新页面走原生流程。
- 验证码与账号密码须用 MCP fill 触发 Vue 事件；原生 setter 会被忽略。
- 视觉模型多次误读：`6*0=0` 读成 10，`6*9=?` 的波浪线实为手写等号；用 read_image 放大判读且不重新请求验证码；截图脚本无输出或只切到验证码上沿时，按图片实际位置重截再识别，也不重新请求验证码。
- 登录态失效会重定向登录页；验证码随刷新立即更换，旧答案失效。

## 环境与导航
- 跳 8101 不是链路故障，仅为登录失败后的错误跳转；8098 的 `/code`、`userLogin` 在代理指向可用后端时都正常。
- 2026-12-02：`127.0.0.1:8080` 空网关时，8098 `/api/v3.0/code` 返回网关自身 404、`data` 无验证码图，根因是本地核心业务后端未启动，非登录流程问题。
- 2026-12-02：探测 `http://localhost:8082/api/v3.0/code` 返回 JSON `404 NOT_FOUND "No static resource v3.0/code."`（代理到 `unlimited.g.h5.admin...dev.zhi.com`）；脚本登录仍拿不到验证码，实机楼盘表三项 UI 暂不能验。
- 直链跳 hash 路由会绕过菜单/登录态导致白屏，须从登录页按业务入口进入；agent-browser eval 脚本引号被 shell 吞时改用 base64 传脚本。

## 实测验证码
- 本轮算式与答案：`6*0=0`、`3+2=5`、`6*9=54`、`3*8=24`、`6+7=13`、`3+3=6`、`8×7=56`。
- 2026-12-03（8103）：验证码为 `img.login-code-img` data URL（160×60）；用脚本文件 + `eval --stdin` 规避 shell 转义，提取 data URL 落文件解码后用 vision 识别，本轮答案「2」，同轮立即提交登录成功。
- 2026-12-07（8103）：账号密码先 fill 填好；从 `img.login-code-img` 的 base64（160×60）解码读图，算术题 `0-0=?` 答案 0，同轮提交登录成功；全新 session 打开未复现旧快照挂起，solve-captcha.mjs 网关 400 时回退直接 vision 读图。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "zhi3_h5_captcha_login",
  "source_extraction_id": "d35d711502804da0af11139cba3ef5b9",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "version": 6,
  "memory_type": "entities"
}
-->