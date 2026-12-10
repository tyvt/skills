# OpenViking（实体记录）
OpenViking 是通过 `ov` CLI、MCP 工具和 REST API 访问的内容与记忆存储。

## 接口
- `ov` CLI 支持 `read` 和 `write` 操作，但 `ov write --wait` 会在 embedding 期间挂起。
- MCP `read` 对已审计的 URI 可用，而带 `wait=true` 的 MCP `edit` 会在 embedding 期间超时。
- MCP `write` 和 `ov` CLI 会清理包含空格的叶子名称，将其中的空格改为下划线。
- REST API 暴露 `/api/v1/content/write`，在 JSON body 中接受 URI；`/content/read` 是一个 GET 端点，使用 URL 编码的 URI 查询参数。

## URI 处理
- 服务器会规范化包含空格或 `~` 的叶子名称，因此这类写入会写入下划线形式或无扩展名的杂散文件，而不是原始 URI。
- 含空格命名的叶子 URI 与其下划线对应项是不同文件；服务器端规范化会阻止直接回写到原始含空格命名的 URI。
- 带 `raw=true` 的 REST `/content/read` 会返回一个元数据 HTML-comment 包装层，而 `raw=false` 返回用于哈希校验的确切 CLI body。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tools",
  "name": "openviking",
  "source_extraction_id": "bb4cbeaa34964c0e8b440ee9842c0d99",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tools",
  "name": "openviking",
  "source_extraction_id": "bb4cbeaa34964c0e8b440ee9842c0d99",
  "version": 1,
  "memory_type": "entities"
}
-->