# captcha-recognizer 技能与 PowerShell 网关调用
在 DSH 环境中用 captcha-recognizer 技能脚本配合 PowerShell 调用验证码识别与登录网关时，记录脚本位置与常见报错规避方式。

## 技能脚本
- 技能目录为 `C:\Users\Administrator\.dsh\skills\captcha-recognizer\scripts\`，含 `fetch-captcha.mjs`、`solve-captcha.mjs`、`captcha-login.mjs`、`captcha-login.test.mjs`、`captcha-login.bench.mjs`。
- `captcha-login.mjs` 是 HTTP 级闭环脚本，内部处理网关，可绕过外部网关探活语法问题。
- 环境 node 为 v22.23.2；solve 脚本曾静默退出（EXIT=0、COUNT=0，stderr 报 `InvalidOperation: You cannot call a method on a null-valued expression`），需改用其他方式取输出。
- 验证码可用 `analyze_image` 视觉工具识别，PowerShell 负责取码与提交，须按同一 clientId 当轮判读并提交。

## PowerShell 调用要点
- PowerShell 5.1 中 `-Headers` 传 `@{Authorization=...}` 会被当成字符串，报 `Cannot bind parameter 'Headers'. Cannot convert ... System.String to System.Collections.IDictionary`；改用 `Invoke-WebRequest` 加显式字典构造。
- PowerShell 管道会把 node 输出当对象导致方法调用报错；改用 cmd 重定向到文件再读取。
- 含 `{{ov_privacy:default:viking://~/privacy/credential/suzhou-lease-h5-local-cend-login#/values/username}}` 凭据占位符的 hashtable 内联会触发 ParserError（`Unexpected token`），凭据需单独处理。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "captcha_recognizer_powershell",
  "source_extraction_id": "a682262700d64ff1b55aea759abdf7f0",
  "version": 1,
  "memory_type": "entities"
}
-->