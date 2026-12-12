# 租赁H5 request.js 实现
租赁H5 的 `src/api/request.js` 负责接口基址、鉴权头、请求体规范、成功判定和 401/网络异常处理。

## 基址与鉴权
- `src/api/request.js` 基址取 `import.meta.env.VITE_BASE_API || ''`。
- `authHeader()` 从 identity store 取 token，返回 `Authorization: Bearer` 前缀 token。

## 请求体与头
- `request()` 中 GET 直接传 data，其余方法用 `data ?? {}` 保证 `@RequestBody` 合法 JSON（避免空体 1104）。
- header 合并 `application/json`、authHeader 与自定义 header。

## 响应与异常
- 成功判定为 statusCode 200 且 body.code 为 200 或 undefined，优先 resolve body.data。
- 2026-12-12 确认 request 在 200 时解包 body.data，与原接口契约一致，P1-1 无需改。
- 401 时清登录态并 reLaunch 到登录页（`/user/login`、`/user/captcha` 除外）。
- 网络异常 toast「网络异常」。


<!-- MEMORY_FIELDS
{
  "category": "前端工具",
  "name": "h5_request_js",
  "source_extraction_id": "f45031adcbb34bda9f57a06e11abd3b7",
  "version": 1,
  "memory_type": "entities"
}
-->