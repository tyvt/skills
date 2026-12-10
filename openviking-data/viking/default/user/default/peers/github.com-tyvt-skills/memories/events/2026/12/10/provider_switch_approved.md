# Summary
On 2026-12-10, the user approved switching the dense embedding provider from litellm to openai, with api_base http://127.0.0.1:11434/v1, model bge-m3-ov, and dimension 1024, to resolve the embedding failures. Implementation was pending while the assistant gathered restart and configuration details before drafting the plan.
# 2026-12-10 (Thursday) ChatLog:
**assistant [peer=github.com-tyvt-skills]**: **结论**：不是 Ollama／bge-m3 模型的问题，是 OpenViking 0.5.5 的 litellm 异步嵌入客户端跨事件循环关闭，引发连接断连级联失败。服务进程没挂（watchdog 每分钟报健康），挂的是嵌入调用。

**证据**：
- `ollama ps`：bge-m3-ov 常驻 645MB、keep-alive Forever、ctx 8192；`/v1/embeddings` 实测返回 1024 维；日志中 `too large to process` 为 0 → 模型与上下文配置正常。
- `server.log`：`Server disconnected` 19,772 次、`attached to a different loop` 15,819 次、`Embedding failed` 32,233 次；16:22 仍实时复现，RetryEmbedder 3 次重试全失败。
- `ov.conf:20` 的 `max_concurrent: 2` 已生效，历史并发限流已做过；CPU/内存低是正常的——瓶颈在客户端会话生命周期，不是资源饱和，所以"提升空间"不在模型参数上。
- 代码定位：`litellm_embedders.py:209` 裸调 `litellm.aembedding()`；`openai_embedders.py:190` 用 `LoopScopedAsyncClientCache` 且 `:154` 允许本地无 key 的 `api_base`，可绕开该问题。

**建议方案**：dense provider 从 `litellm` 切到 `openai`，`api_base` 指向 `http://127.0.0.1:11434/v1`，model `bge-m3-ov`、dimension 1024（端点已验证可用）。性能项（另建 ctx 4096 短文本模型、OLLAMA_NUM_PARALLEL/FLASH_ATTENTION）有截断风险且历史结论是不建议无独显环境改，暂不优先。
**user [peer=github.com-tyvt-skills]**: {"answers":[{"id":"fix_choice","selected":["切换 provider 到 openai（推荐）"]}]}
**assistant [peer=github.com-tyvt-skills]**: User approved the fix. Per the plan gate, I'll gather the exact restart procedure, config validation rules, and session/plan paths before drafting the plan.

<!-- MEMORY_FIELDS
{
  "event_name": "provider_switch_approved",
  "goal": "Approve openai provider switch",
  "summary": "On 2026-12-10, the user approved switching the dense embedding provider from litellm to openai, with api_base http://127.0.0.1:11434/v1, model bge-m3-ov, and dimension 1024, to resolve the embedding failures. Implementation was pending while the assistant gathered restart and configuration details before drafting the plan.",
  "ranges": "42-44",
  "source_extraction_id": "418820447a114ae0826aa2a8ea6a03a1",
  "version": 1,
  "memory_type": "events"
}
-->