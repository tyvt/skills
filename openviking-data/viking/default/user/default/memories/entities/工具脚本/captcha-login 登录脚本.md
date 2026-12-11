# captcha-login 登录脚本
位于 `D:\repository\skills\captcha-recognizer\scripts\captcha-login.mjs`，用于对苏住房系统验证码登录并提取 token，供自动化测试取鉴权。

## 登录流程
- `loginOnce`：循环 maxAttempts，先 GET codePath 取 JSON（含 uuid + 图片字段），图片转 base64 交给 `solveFromBase64`（spawn solver，参数 `- --json`，stdin 传图不落盘），再用 AES 加密密码，POST 登录带 username/password/code/uuid。
- 失败会重试换图：验证码错误（code 500「验证码错误」）与服务未找到（code 404）都会记录 errs 并重试；错误经 `text.slice(0,120)` 截断。
- `logoutOnce`：按前端逻辑用 POST + `zs-method:delete` 头（request 拦截器把 delete 改成 post），带 `Authorization: Bearer <token>`。

## Token 提取
- `extractToken` 优先取 `data.accessToken`（JWT）作为 Bearer，兼容 access_token/data.token/accessToken/token 等字段。
- 苏住房 G 前端用 `data.accessToken`（JWT）作 Bearer；登录成功响应形如 `{code:200, data:{tokenType:'user', token, accessToken}}`，token 长度约 270。


<!-- MEMORY_FIELDS
{
  "category": "工具脚本",
  "name": "captcha-login 登录脚本",
  "source_extraction_id": "6de6c893821a4ef9834e51f6d77bb395",
  "version": 1,
  "memory_type": "entities"
}
-->