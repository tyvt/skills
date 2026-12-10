# Flood H5 请求配置
苏住房防汛 H5 请求层负责解析 API base URL、构建请求 URL、注入 headers，并管理 auth storage。

## Base URL
- `getApiBase()` 在每次调用时读取 `import.meta.env`，并返回 `VITE_API_BASE_URL ?? VITE_AUTH_BASE_URL ?? ''`，支持测试桩和 `.env.test` 隔离。
- `.env` 定义 `VITE_API_BASE_URL`、`VITE_AUTH_BASE_URL`、`VITE_PROJECT_ID`、`VITE_LOGIN_USER` 和 `VITE_LOGIN_PWD`；`.env.test` 定义 `VITE_API_BASE_URL` 和 `VITE_PROJECT_ID`。
- 构建后的 bundle 注入 `/api` 作为 API base，并包含 `VITE_API_BASE_URL` 以及 `property/monthlyReport/detail` 路径。

## 请求构建
- `createRequest(transport, string)` 保留旧的透传行为；`createRequest(transport, config)` 会注入 headers 并解包 envelopes。
- 配置对象请求会设置 `Content-Type: application/json`、`zhi-project-id` 和 `Authorization: Bearer ...`；旧的字符串配置使用 `projectId: 'suzhufang'`。
- Token 选择使用 `options.token` 或 `config.getToken?.()`，`options.token === false` 会禁用 Token 注入。
- 最终 URL 按 `${baseUrl.replace(/\/$/, '')}/${path.replace(/^\//, '')}` 构建，从而在模拟精确请求时避免重复斜杠。

## 认证存储
- 在 H5 非测试模式下，`authStorageGet`/`authStorageSet` 使用 `sessionStorage`；`flood-token-v1` 和 `flood-login-user-v1` 是 sessionStorage 键，而不是 localStorage 键。
- 当 `import.meta.env.MODE === 'test'` 或 H5 存储不可用时，auth storage 会回退到 `uni.storage`。
- 管理端登录响应已经提供 `nickName`、`userName`、`userId`、`phone` 和 `roles`，因此我的页面将它们缓存在 `flood-login-user-v1` 下，不会调用 `/v2.0/security/ctAuth/profile`。

## 未授权处理
- 401 响应会通过 `handleUnauthorized` 清除 token 和登录用户。
- 对于 `bug7390`，portal-source 用户会被重定向到 portal 登录页，而 direct-login-source 用户保留本地登录页。
- 401 handler 会跳过 user login 和 company login endpoints。

<!-- MEMORY_FIELDS
{
  "category": "technical_mode",
  "name": "flood_request_config",
  "source_extraction_id": "61801c657bc74e3faea0f899487e68b1",
  "version": 1,
  "memory_type": "entities"
}
-->