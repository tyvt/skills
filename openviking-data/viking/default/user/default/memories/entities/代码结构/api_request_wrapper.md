# 统一请求封装 request.js
`D:/repository/苏州市区租赁一件事H5/src/api/request.js` 是 Story1546 C端 H5 的 uni-app 统一请求封装。

## 请求配置
- 基址 `BASE_URL = import.meta.env.VITE_BASE_API || ''`，联调时按部署面板配置注入。
- `request(options)` 解构 `{ url, method = 'POST', data, header = {} }`，用 `uni.request` 发起。
- 请求头为 `Content-Type: application/json`，并与传入的 `header` 合并。

## 响应契约
- 后端返回 `JsonResult<T>`：`{ code, msg, data }`，`code=200` 视为成功。
- 成功条件 `res.statusCode === 200 && (body.code === 200 || body.code === undefined)`，返回 `body.data`（未定义时返回 `body`）。
- 失败时 `uni.showToast` 显示 `body.msg || '请求失败'` 并 reject；网络失败显示“网络异常”。

<!-- MEMORY_FIELDS
{
  "category": "代码结构",
  "name": "api_request_wrapper",
  "source_extraction_id": "0fc0520eadb545daa11c89c66b3a3588",
  "version": 1,
  "memory_type": "entities"
}
-->