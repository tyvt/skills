# 防汛C端HTTP登录
防汛 C 端 H5 的 HTTP 登录链路、凭据来源与核心代码行为。

## 凭据与网关
- 自 2026-12-05 起登录使用 `/v2.0/security/auth/userLogin`，密码 AES 加密，明文验证码来自 `/v2.0/code`；正确凭据来自 `deploy_env.fangxun-c.dev.admin`，G 端账号在该网关报密码错误。
- `D:\repository\苏住房防汛C端\src\stores\flood.ts` 的 `login(username, password, captcha?, mode: 'user' | 'org' = 'user')` 发账号登录到 `/v2.0/security/auth/userLogin`，统一社会信用代码机构登录到 `/v2.0/security/auth/companyLogin`。
- 载荷为 `{ username, password: aesEncrypt(password) }`；仅当验证码 code 与 uuid 同时存在才加 `code`/`uuid`；`authRequest` 用 `method: 'POST'`、`data: payload`、`token: false`、`raw: true`。
- 登录响应必须 `code === 200`，否则抛 `body.msg` 或“登录失败”；token 取 `data.accessToken` 或 `data.token`，缺失则在 `setToken(token)` 前抛“登录失败：未获取到令牌”。
- `userLogin`/`companyLogin` 直接返回 `nickName`、`userName`、`userId`、`phone`、`roles` 等用户信息；应用合并嵌套 `data.user` 与扁平 `data`，移除 `token`/`accessToken`/`user`，结果写入 `loginUser` 缓存。

## 头像修复
- bug6768 中登录响应缺 `avatar` 而“我的”页读 `loginUser.avatar`；`onLaunch` 仅冷启动校验，reLaunch 后新登录会灰头像直到重启。代码登录后立即调 `/v2.0/system/user/getInfo`，用 `extractLoginUser` 处理原始或 expand 加密响应，只合并非空 `avatar`/`phone`，避免 undefined 覆盖 `nickName`/`permissions`；timeout、500 或无头像不阻断登录。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "防汛C端HTTP登录",
  "source_extraction_id": "35091fc2d11848448cf558fd3620352b",
  "version": 3,
  "memory_type": "entities"
}
-->