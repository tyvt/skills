# 防汛C端HTTP登录
防汛C端H5 在 agent-browser 中绕过表单登录瓶颈的 HTTP 登录链路、凭据现象与输入要点。

## 实机输入与状态
- 早期新浏览器会话 localStorage 无 token，列表空态「暂无求援记录」即未登录，需按交接文档第 7 节重新完整登录；登录后求援工单列表首条为 QYGD20261123000006。
- 验证码输入框必须用 type 键入，不能用 fill（uni-app v-model 不响应 fill）；密码框报「位数不能多于16位」时先核对实际值长度，须先清空再 type，避免重复追加。
- 登录失败停留登录页、token 未写入，验证码刷新且输入框清空；成功跳首页（TOKEN_OK）。

## HTTP登录链路
- 2026-11-25 uni-app 登录表单在 agent-browser 中反复超时；HTTP 级登录（取码、识别、用应用 AES 加密 POST 登录接口）更可靠，得到 token、角色 admin、terminalType G；待处理工单 2125426551918952449（QYGD20261125000005）用于验证。
- 2026-11-25 C 端 HTTP 登录排查：验证码与 uuid 未配对导致登录失败，需检查 `captchaOnOff` 配置并核对验证码脚本调用方式；改用 agent-browser 同页填验证码以避免 uuid 失配，并用 8162 走 browser 注入 token 做历史页验证。
- 2026-11-26 8162 登录仍卡在图形验证码与会话绑定；改走直连 `userLogin` API 校验凭据，成功后把 token 注入浏览器做业务验证。
- 2026-11-26 防汛大屏 E2E 登录改用约定：从 `/v2.0/code` 取明文验证码完成登录，再进入大屏验证悬停不再出现详情卡。

## 2026-12-05补充
- 登录走 `/v2.0/security/auth/userLogin`，密码需 AES 加密，验证码 `/v2.0/code` 可取明文；正确凭据来自 `deploy_env.fangxun-c.dev.admin`，G 端账号在该网关报密码错误。
- 登录成功后 token 约 270 字符；注入浏览器后 reload，并写入 loginUser 缓存以避免头像/用户信息缺失。


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "防汛C端HTTP登录",
  "source_extraction_id": "89f3eedec5ed47c1a1896b089223549b",
  "version": 1,
  "memory_type": "entities"
}
-->