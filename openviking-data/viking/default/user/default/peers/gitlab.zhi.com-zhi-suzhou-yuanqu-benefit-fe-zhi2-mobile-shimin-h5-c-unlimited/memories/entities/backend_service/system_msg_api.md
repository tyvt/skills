
# System Msg 公告接口
系统服务公告接口可通过 C 端网关访问，但写操作被发布权限拦截。

## 端点
- 通过 C 端网关 GET /api/v2.0/system/msg/page 返回 HTTP 200，含 2536 条真实公告。
- POST /api/v2.0/system/msg（SysMsgController.add）能成功接收并校验请求体。

## 权限阻塞
- 2026-12-08 该 POST 返回 HTTP 403“无发布权限”，因为 C 端 token（userId=157）缺少 G 端 `system:msg:add` 权限。
- 发布需要有 `system:msg:add` 权限的 G 端 token。

## 公告体
- 构造的请求体使用 msgUrl=/pages_sinking_fund/apply-list?projectId=64162&stage=Y、sourceType=maintenance、sourceId=64162 以及 base64 编码的 msgContent。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "backend_service",
  "name": "system_msg_api",
  "source_extraction_id": "2cf39149aaa74997bd6117694e12c9f4",
  "version": 1,
  "memory_type": "entities"
}
-->