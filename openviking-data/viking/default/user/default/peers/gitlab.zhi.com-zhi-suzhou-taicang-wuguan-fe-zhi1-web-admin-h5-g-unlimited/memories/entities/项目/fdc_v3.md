# fdc-v3（实体记录）
fdc-v3 是 deploy-env 注册表中的项目，显示名为 `苏州市房地产监测V3`，端口基数为 8100。

## 端口
- fdc-v3 的 local/dev/test/uat/prod 端口依次为 8100/8101/8102/8103/8104。
- `selftest.py` 预期 `fdc-v3/prod` 返回 port=8104 与 url=`http://localhost:8104`。

## 归并
- fdc-v3 含 6 个 env。
- 8098 原 `苏州市房地产监测V3/local` 已改挂为 `fdc-v3/local-8098`，用于保留原站点。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "项目",
  "name": "fdc_v3",
  "source_extraction_id": "ca06abf4b09e47a39fe5841cef3d10dd",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "项目",
  "name": "fdc_v3",
  "source_extraction_id": "ca06abf4b09e47a39fe5841cef3d10dd",
  "version": 1,
  "memory_type": "entities"
}
-->