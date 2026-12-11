# captcha-login.mjs 验证码登录脚本
captcha-recognizer 技能中的 `captcha-login.mjs` 把取码、识别、登录、判 token、退出封成一条命令；优先使用 HTTP 级登录，不要用 agent-browser 表单。

## 脚本位置与运行
- 会话中出现路径 `C:\Users\Administrator\.dsh\skills\captcha-recognizer\scripts\captcha-login.mjs` 与 `D:\repository\skills\captcha-recognizer\scripts\captcha-login.mjs`。
- 主函数要求 `--base`、`--user` 及密码，密码可来自 `CAPTCHA_PASSWORD` 或 `--password`。
- 支持 `--rounds`、`--wantLogout`、`--wantJson`；失败轮次会使进程退出码为 2。

## 登录流程
- `loginOnce()` 从验证码接口读取 JSON 图片字段和 `uuid`，用 `solveFromBase64()` 通过 solver 识别，stdin 传 base64 且不落盘。
- 登录请求向 `cfg.base + cfg.loginPath` POST JSON，包含用户名、AES 加密密码、验证码答案与同一响应的 `uuid`，按 `cfg.maxAttempts` 重试。
- `extractToken()` 优先取 `data.accessToken`，兼容 `data.access_token`、`data.token`、`access_token`、`accessToken`、`token`；输出摘要前删除 token 明文。
- `logoutOnce()` 用 `POST` 加 `Authorization: Bearer <token>` 与 `zs-method: delete` 调用退出，因为前端 request 拦截器会把 delete 改成 post。

## 使用约束
- 验证码识别失败、空答案或登录无 token 会记录错误并直接换图重试。
- 响应摘要记录轮次、是否成功、尝试次数、耗时和错误，不回显 token 明文。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "captcha_login_script",
  "source_extraction_id": "8b6e010b742341afbd2e7e365864bfc7",
  "version": 1,
  "memory_type": "entities"
}
-->