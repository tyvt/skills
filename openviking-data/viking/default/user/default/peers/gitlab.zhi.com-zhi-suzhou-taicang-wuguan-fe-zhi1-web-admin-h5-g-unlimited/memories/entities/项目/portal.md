# portal（实体记录）
portal 是 deploy-env 注册表中的项目，显示名为 `门户`，端口基数为 8090。

## 端口
- portal 的 local/dev/test/uat/prod 端口依次为 8090/8091/8092/8093/8094。
- `selftest.py` 预期 `portal/test` 返回 port=8092 与 url=`http://localhost:8092`。

## 查询
- 查询 portal 环境应使用 `query_env.py portal <env>` 或看板 `/api/state`。
- portal 的端口来源遵循 `port = port_base + env_index` 规则。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "项目",
  "name": "portal",
  "source_extraction_id": "ca06abf4b09e47a39fe5841cef3d10dd",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "项目",
  "name": "portal",
  "source_extraction_id": "ca06abf4b09e47a39fe5841cef3d10dd",
  "version": 1,
  "memory_type": "entities"
}
-->