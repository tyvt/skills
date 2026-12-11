# dsh-mnemon-provider-openviking
dsh-mnemon-provider-openviking 是把 dsh-mnemon 接入已有 OpenViking HTTP 服务及其文件系统式记忆资源的适配器。

## 写入机制
- 要求端点支持 POST /api/v1/content/write（mode:"create"、wait:true），随后用 POST /api/v1/content/set_tags 设置标签
- 记忆写为唯一 Markdown 文件，返回前校验索引完成与全文精确读回，并给出可逆 id
- 不创建抽取会话（extraction session）
- 支持范围为 viking://user/<user>/memories；旧 viking://user/memories 设置经配置用户或 /api/v1/system/status 身份解析，不改写本地 registry
- 失败响应、超时或读回不一致即报错；HTTP 4xx（非 408/409）表示未写入，否则含请求 URI，须先检查再重试

## 输入与检索
- 仅接受 RememberRequest.content 文本并存为 Markdown，不上传图片/附件/content_base64；文本嵌入配置即可，通常无需重建索引
- 图片与附件写入支持跟踪于 issue #453
- keyword 搜索走 POST /api/v1/search/grep 做大小写不敏感字面匹配并转义正则元字符，uri 限定用户记忆根，node_limit 1–50（默认 10）
- smart/basic 仍用 search/find；缺少 grep 端点或响应无效时报错而非语义兜底
- 请求使用 OpenViking 0.4.16 与 0.5.1.1 的公共字段

## 用户解析
- 2026-12-11 在 dsh-mnemon-provider-openviking 中发现 discoveryUser 逻辑：descriptor 的 key 为 discoveryUser，index.js 用 String(connection.discoveryUser ?? "").trim() 解析 selectedUser，并以 discoveryUser(connection) !== undefined 判断 keyBound。

## 使用与兼容
- 默认 dsh-mnemon Starter 已安装此包；在 DSH Mnemon 页面 Plugins 下启用配置，再查看同步的 Memory Spaces
- 降级不会删除该适配器写入的文件，已有记忆仍可读

<!-- MEMORY_FIELDS
{
  "category": "插件",
  "name": "mnemon_openviking_provider",
  "source_extraction_id": "e179fda3b8994ea59e7fd3b6f0d8c621",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->