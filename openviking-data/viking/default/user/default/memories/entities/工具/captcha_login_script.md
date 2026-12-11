# 验证码登录脚本 captcha-login.mjs
`D:\repository\skills\captcha-recognizer\scripts\captcha-login.mjs` 是可复用的图形验证码登录与 JWT 获取脚本，用于缺陷排查时向浏览器注入令牌。

## 位置与用途
- 路径：`D:\repository\skills\captcha-recognizer\scripts\captcha-login.mjs`
- 用途：自动完成图形验证码识别登录，提取 JWT token，并在登录成功后可选执行登出。
- 2026-12-11 的一次运行输出 `GOT_JWT len=270`，表示成功取得长度为 270 的令牌。

## 调用与参数
- `main()` 要求 `--base`、`--user`，以及 `CAPTCHA_PASSWORD` 环境变量或 `--password`。
- 按 `cfg.rounds` 轮重复登录，统计成功轮数与成功率；`--wantJson` 时输出 JSON 汇总，否则逐轮打印日志。
- 若任一轮失败则 `process.exitCode = 2`；汇总前删除 `item.login.token`，不回显令牌明文。

## 接口细节
- `loginOnce(cfg)` 按 `cfg.maxAttempts` 重试，从登录响应文本提取 token；失败时记录 attempt 错误信息。
- `logoutOnce(cfg, token)` 使用 `POST`，请求头含 `Authorization: Bearer <token>`、`zs-method: delete`、`User-Agent: Mozilla/5.0`。
- 因 request 拦截器会把 DELETE 改成 POST，逻辑登出走 POST + `zs-method:delete`；成功判定为 `res.ok` 或响应文本匹配 `"code":200`。


<!-- MEMORY_FIELDS
{
  "category": "工具",
  "name": "captcha_login_script",
  "source_extraction_id": "40815a5ea8a348d0a99ebf856a06ad70",
  "version": 1,
  "memory_type": "entities"
}
-->