# 租赁一件事 V0
租赁一件事 V0 后端仓库是 stock-house（库存房模块）、产权核验与租赁业务实现的遗留代码来源。

## 描述
- 该仓库定位为租赁一件事 V0 的后端仓库。
- 它承载 stock-house（库存房模块）、产权核验与租赁业务实现的遗留代码。

## 访问
- 路径：`D:/repository/租赁一件事V0`。
- 相关分支：`origin/shiqu-stock-dev`。
- 必须以只读方式检查，使用 `git -C <repo> show origin/<branch>:<path>` 或 `git grep`。
- 不要 checkout 或切换分支。

## 产权核验锚点
- `http://spf.szfcweb.com/fymfb/fyhy_1.ashx` 见 `SQBDC_ServiceImpl.java:51`（`QSHY_URL`），另有 GET 方法 `shiqu_qshy()` 走此地址。
- `http://221.224.132.158:8763/data-open-platform/serviceInterface/remoteData` 见 `SQBDC_ServiceImpl.java:53`（`shiqu.qlrUrl`）。
- 鉴权参数为 `resourceId/username/propertyCertificate/searchType=cqzh/region/idCard` + `generateKey(MD5(...))`。

<!-- MEMORY_FIELDS
{
  "category": "软件仓库",
  "name": "rental_v0_repo",
  "source_extraction_id": "d6c97dffe27b4f6aae10578b3a376882",
  "version": 2,
  "memory_type": "entities"
}
-->