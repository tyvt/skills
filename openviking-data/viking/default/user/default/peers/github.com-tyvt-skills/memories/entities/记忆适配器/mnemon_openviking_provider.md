# dsh-mnemon-provider-openviking
用于连接既有 OpenViking HTTP 服务和文件系统式记忆资源的适配器。

## 运行环境
- README 路径：C:\Users\Administrator\.dsh\profiles\web\node_modules\dsh-mnemon-provider-openviking\README.md。
- 需要可达的 OpenViking 端点，支持 `POST /api/v1/content/write`，并使用 `mode: "create"` 与 `wait: true`。
- 服务端提供 `POST /api/v1/content/set_tags` 时，适配器会在写入后设置标签。
- 支持的记忆范围是 `viking://user/<user>/memories`。
- 既有 `viking://user/memories` 配置会通过配置用户或经 `/api/v1/system/status` 认证得到的身份解析，不改写本地 registry。

## 写入行为
- Agent 生成的记忆使用唯一 Markdown 文件；适配器确认索引完成且全文回读一致后返回 `stored` 和可撤销的 `id`。
- 适配器不创建 extraction sessions。
- 失败响应、超时或回读不一致会报错，而不是返回已提交收据。
- 服务端拒绝写入（HTTP 4xx，408 或 409 除外）时错误说明未存储任何内容；其他情况会包含请求的 URI，提示远程内容可能残留并在重试前检查。

## 输入限制
- 当前只接受 `RememberRequest.content` 文本，并将其存为 Markdown 文件。
- 不上传图片或文件附件，也不发送 `content_base64`；服务端的多模态能力不扩展该适配器的输入契约。
- 为该适配器写入的内容应使用接受文本的嵌入配置；文本嵌入模型足够，既有模型需支持文本。
- 降级不会移除该适配器写入的文件，已有记忆仍可读。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "记忆适配器",
  "name": "mnemon_openviking_provider",
  "source_extraction_id": "22d3ee78bfbf4eda9d93454453a0556d",
  "version": 1,
  "memory_type": "entities"
}
-->