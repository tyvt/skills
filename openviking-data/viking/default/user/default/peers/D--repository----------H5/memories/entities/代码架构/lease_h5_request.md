# 租赁一件事 C 端 H5 请求封装
苏州市区租赁一件事 C 端 H5（Story1546 C端）的统一请求封装，2026-12-12 会话查证其基址与 token 注入方式。

## 基址与响应
- `BASE_URL = import.meta.env.VITE_BASE_API || ''`，基址走环境变量 `VITE_BASE_API`，联调时按部署面板配置注入。
- 后端返回 `JsonResult<T>`：`{ code, msg, data }`，`code=200` 视为成功。

## 鉴权头
- `authHeader()` 从 pinia `useIdentityStore`（`../stores/identity`）读取登录 token，返回 `{ Authorization: 'Bearer ' + token }`；pinia 未就绪时返回空对象，不破坏既有请求。
- 后端 `TokenConstants` 使用 `Authorization` / `Bearer` 前缀；该发送方式与 `SecurityUtils.getAccessToken()` 对 Authorization 头裁剪 Bearer 前缀的解析对应。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "代码架构",
  "name": "lease_h5_request",
  "source_extraction_id": "86684427c38a4c988fbae9e0b80fec19",
  "version": 1,
  "memory_type": "entities"
}
-->