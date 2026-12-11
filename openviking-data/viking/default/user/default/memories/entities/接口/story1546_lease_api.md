# Story1546 租赁备案接口
Story1546 C 端 H5 的租赁备案 API 模块统一封装在 `src/api/request.js`，业务接口集中在 `src/api/leaseContract.js`。

## 基础约定
- C 端租赁备案接口覆盖 Story1546 3.1–3.11，路径前缀为 `/leaseContract/c`；数据按登录态隔离，前端不传 `userId`。
- 2026-12-11 `.env` 将 `VITE_BASE_API` 设为 `http://127.0.0.1:9213`，注释说明这是 Story1546 C 端 H5 接口联调基址，部署面板确认 `backend_gateway`。

## 请求封装
- `src/api/request.js` 的 `BASE_URL = import.meta.env.VITE_BASE_API || ''`；请求 URL 为 `BASE_URL + url`，默认 `method='POST'`，`Content-Type: application/json`，并合并传入 header。
- 后端返回 `JsonResult<T>`：`{ code, msg, data }`，`code=200` 视为成功；`res.statusCode === 200` 且 `body.code === 200` 或 `body.code === undefined` 时 resolve `body.data !== undefined ? body.data : body`；否则 toast `body.msg || '请求失败'` 并 reject body，fail 时 toast `网络异常` 并 reject err。

## 接口清单
- 顶层导出：`loginByTicket` → `/user/loginByTicket`，`propertyRightVerification` → `/propertyRightVerification`，`verificationInfo` → `/verificationInfo`，`save` → `/save`，`detail` → `/detail`，`mine` → `/mine`，`submit` → `/submit`，`certificate` → `/certificate`，`extensionSave` → `/extensionSave`。
- 分组接口：`lessee` 含 `list`/`add`/`update`/`delete`，`lessor` 含 `list`/`add`/`update`/`delete`，`coOwner` 含 `save`/`list`，均挂在 `/leaseContract/c` 前缀下。

<!-- MEMORY_FIELDS
{
  "category": "接口",
  "name": "story1546_lease_api",
  "source_extraction_id": "f1de039100784cafb19bc964722492db",
  "version": 1,
  "memory_type": "entities"
}
-->