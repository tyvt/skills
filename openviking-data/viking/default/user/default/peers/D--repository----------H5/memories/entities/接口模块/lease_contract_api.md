# Lease Contract API（记录）
`src/api/leaseContract.js` 是 C端租赁备案接口模块（Story1546 3.1–3.11），统一前缀 `/leaseContract/c`，数据按登录态隔离，前端不传 userId。

## 调用方式
- 从 `./request` 导入 `request`，常量 `P = '/leaseContract/c'`；各接口以 `request({ url, data })` 形式调用。

## 主流程接口
- `loginByTicket` → `/user/loginByTicket`；`propertyRightVerification` → `/propertyRightVerification`；`verificationInfo` → `/verificationInfo`。
- `save` → `/save`；`detail` → `/detail`；`mine` → `/mine`。
- `submit` → `/submit`；`certificate` → `/certificate`；`extensionSave` → `/extensionSave`。

## 人员与共有人接口
- `lessee` 的 `list`/`add`/`update`/`delete` → `/lessee/list`、`/lessee/add`、`/lessee/update`、`/lessee/delete`。
- `lessor` 的 `list`/`add`/`update`/`delete` → `/lessor/list`、`/lessor/add`、`/lessor/update`、`/lessor/delete`。
- `coOwner` 的 `save`/`list` → `/coOwner/save`、`/coOwner/list`。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "接口模块",
  "name": "lease_contract_api",
  "source_extraction_id": "09479f53ed39431ab8b53d9399050f84",
  "version": 1,
  "memory_type": "entities"
}
-->