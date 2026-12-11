# Story1546 请求封装
`src/api/request.js` 是 Story1546 C端 H5 的统一请求封装，基址通过环境变量 `VITE_BASE_API` 注入，并把后端 `JsonResult<T>` 解析为页面可用数据。

## 基址与响应
- 联调时 `VITE_BASE_API` 按部署面板配置注入，`BASE_URL = import.meta.env.VITE_BASE_API || ''`。
- 后端返回 `JsonResult<T>: { code, msg, data }`，`code=200` 视为成功。

## 请求行为
- `request(options)` 解构 `{ url, method='POST', data, header={} }`；因 Spring @RequestBody 需合法 JSON、uni H5 data 缺省易发空体导致 1104，GET 的 body=data，其他方法 body=`data ?? {}`。
- header 含 `Content-Type: application/json` 并合并自定义 header；成功判定 `res.statusCode===200 && (body.code===200 || body.code===undefined)`，resolve `body.data !== undefined ? body.data : body`。
- 失败弹 toast `body.msg || '请求失败'` 并 reject body；fail 弹 toast `网络异常` 并 reject err。


<!-- MEMORY_FIELDS
{
  "category": "租赁H5环境",
  "name": "lease_request_wrapper",
  "source_extraction_id": "2c5be9a9ede2402d9325c57d43f2fa3a",
  "version": 1,
  "memory_type": "entities"
}
-->