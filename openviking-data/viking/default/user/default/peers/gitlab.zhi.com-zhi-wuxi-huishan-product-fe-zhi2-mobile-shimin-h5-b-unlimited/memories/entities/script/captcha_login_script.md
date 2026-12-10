# captcha-login.mjs（实体记录）


# captcha-login.mjs
`D:\repository\skills\captcha-recognizer\scripts\captcha-login.mjs` 是惠山物业手持端 H5 后台的闭环验证码登录助手。

## 工作流
- 以 JSON 读取验证码接口，用 `pickImageField()` 提取图片字段，并使用带非空 base64 图片的 `uuid` 或 `uuidStr`。
- 通过 stdin 将 base64 传给 `solveFromBase64()` 来识别验证码，不写文件；空答案或识别失败会触发重新取图。
- 提交登录 JSON，包含 `username`、AES 加密的 `password`、`code` 和 `uuid`，然后从响应中提取 token；请求头为 `Content-Type: application/json`、`Accept: application/json` 和 `User-Agent: Mozilla/5.0`。
- `logoutOnce()` 通过 POST 并附带 `Authorization: Bearer <token>` 和 `zs-method: delete` 来模拟逻辑 DELETE。

## 执行与限制
- `main()` 解析 `--base`、`--user` 以及来自 `CAPTCHA_PASSWORD` 或 `--password` 的密码，循环 `cfg.rounds`，可选登出，对 token 明文脱敏，输出 JSON 或行，任一回合失败则 exit 2。
- 该通用 HTTP 流程省略了前端必需的 `sign`、`nonce`、`timestamp` 和 `zhi-project-id` 请求头。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "script",
  "name": "captcha_login_script",
  "source_extraction_id": "30c00044c7634214b9a43c8954ce37d9",
  "version": 1,
  "memory_type": "entities"
}
-->