# Summary
2026-12-11 Cend 本地登录验证门因后端返回 401「账号或密码错误」阻塞，无法进入用户确认与 commit 步骤；账号/密码/验证码输入正常、验证码校验通过，失败在 getUserInfo 返回 null；助手声明不 commit、不伪造成功截图，改为请用户定夺。
# 2026-12-11 (Friday) ChatLog:
**user [peer=D--repository----------H5]**: ERR http://192.168.1.110:18091/actuator/health -> The request was canceled due to the configured HttpClient.Timeout of 6 seconds elapsing.
ERR http://192.168.1.110:18091/system/user/getByUserName -> Cannot bind parameter 'Headers'. Cannot convert the "@{" value of type "System.String" to type "System.Collections.IDictionary".
**assistant [peer=D--repository----------H5]**: 验证门遇到**真实阻塞**：登录失败，无法进入"用户确认→commit"步骤。我先把证据图入会话，再说明并请示。
**user [peer=D--repository----------H5]**: Error: OpenViking MCP request timed out after 15000ms (http://127.0.0.1:1933/mcp). The server may still be processing (rerank can be slow) — check /health or raise OPENVIKING_TIMEOUT_MS.
**assistant [peer=D--repository----------H5]**: 验证门在最后一步遇到**真实阻塞**，我不能伪造成功截图，也不能在未确认前 commit。证据图已入会话：

![阻塞证据](<C:/Users/Administrator/AppData/Local/Temp/cend-login-blocker-20261211-175458.png>)
**user [peer=D--repository----------H5]**: Presented C:\Users\Administrator\AppData\Local\Temp\cend-login-blocker-20261211-175458.png
**assistant [peer=D--repository----------H5]**: 我已定位失败点，先给结论，再请你定夺。

**验证门结果：登录失败（阻塞，未达确认/commit 条件）**

证据链（均为本轮实测）：
- agent-browser 打开 `http://localhost:8202/` = 登录页（启动页正确），账号/密码/验证码输入正常，`type` 键入 v-model 生效。
- 登录返回后端 `401 {"code":401,"msg":"账号或密码错误"}`；直接 POST `/user/login` 用新验证码同样 401（排除浏览器交互或 OCR 问题）。
- 错误信息是「账号或密码错误」而非「验证码错误或已失效」→ 说明 `CendLoginService.login` 的 `captcha.verify` 已通过（`equalsIgnoreCase`，大小写无关），失败在 `remoteUserService.getUserInfo()` 返回 null（`CendLoginService.java:72-77`）。
- DBX 复核：`COMMON_FRAMEWORK.SYS_USER` 中 `{{ov_privacy:default:viking://~/privacy/credential/suzhou-lease-h5-local-cend-login#/values/username}}` 在 **门户Dameng-dev2**（presale 运行时库，`172.9.3.1`）存在，STATUS=0/DEL_FLAG=0，BCrypt hash 与 `{{ov_privacy:default:viking://~/privacy/credential/suzhou-lease-h5-local-cend-login#/values/password}}` 校验为 True；但在 **苏住房dev**（`172.9.1.1`）**不存在**。
- `getUserInfo` 是 Feign(`common-framework` → `/system/user/getByUserName`)；本机只有 presale(PID 21204) 与 dbx JRE 在跑，无本地 common-framework，Nacos 鉴权 403 无法查实例。

**根因判断**：hop19 把账号建在 presale 业务库（Dameng-dev2），但登录走 `RemoteUserService` 委托给 common-framework 微服务，其 `SYS_USER` 很可能落在另一套库（疑似苏住房dev，该库有 3.5w 账号却无 {{ov_privacy:default:viking://~/privacy/credential/suzhou-lease-h5-local-cend-login#/values/username}}）→ `getUserInfo` 取不到用户 → 401。这是**后端数据落库位置与登录查询链路不一致**，超出 hop20「仅前端验证门 + 本地 commit」的范围，且修它要改共享 dev 库/后端代码，属高风险越权，我不擅自做。

按你的原始目标是「真实用户可登录」，此门不通过我**不会 commit、不会伪造成功截图**。请定夺下一步：

<!-- MEMORY_FIELDS
{
  "event_name": "Cend登录验证门阻塞",
  "goal": "记录登录验证失败",
  "summary": "2026-12-11 Cend 本地登录验证门因后端返回 401「账号或密码错误」阻塞，无法进入用户确认与 commit 步骤；账号/密码/验证码输入正常、验证码校验通过，失败在 getUserInfo 返回 null；助手声明不 commit、不伪造成功截图，改为请用户定夺。",
  "ranges": "0-6",
  "source_extraction_id": "e848068e65aa47d1ba4c66b8521cf4c4",
  "version": 1,
  "memory_type": "events"
}
-->