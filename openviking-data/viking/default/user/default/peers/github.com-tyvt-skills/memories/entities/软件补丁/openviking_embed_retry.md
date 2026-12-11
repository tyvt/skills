# OpenViking embed retry 补丁
OpenViking 嵌入重试补丁，记录从代码补丁转向配置限流的演进过程。

## 历史代码补丁
- 补丁副本位于 dsh/patches/openviking-embed-retry/litellm_embedders.py，对应 live 文件 C:\Program Files\Python310\Lib\site-packages\openviking\models\embedder\litellm_embedders.py；pip install -U openviking 会覆盖 live 文件。
- 旧补丁把文本含 client has been closed 的异常视为过期 httpx client（LiteLLM 会包成 APIConnectionError，只查 RuntimeError 不会重试），丢弃 LiteLLM 客户端缓存并重试一次；对 Server disconnected / OllamaException 也重试一次。
- 2026-11-14 起 OpenViking 0.5.5 内置 RetryEmbedder（models/embedder/retry_embedder.RetryEmbedder + utils/model_retry.py），EmbeddingConfig.max_retries 默认 3，_create_embedder 末尾自动包住 dense 嵌入器，旧补丁作废且无需再拷。

## 限流配置（现行方案）
- 根因是并发把单槽 CPU 的 Ollama 排队打爆（bge-m3-ov 纯 CPU、无独显）；40 并发实测 avg128s/max315s，读超时后触发 Server disconnected。
- 修复是在 ~/.openviking/ov.conf 的 embedding 段设 "max_concurrent": 2（原默认 10），改后重启 openviking-server.exe。
- 改后 16 并发压测全部 OK、0 disconnect；单条 200-3000 字嵌入耗时 6.7-16.5s。
- 升级/重装 OpenViking 后确认该键仍在；必要时同步调 OLLAMA_NUM_PARALLEL / OLLAMA_MAX_LOADED_MODELS=1（2026-11-14 本轮未动）。

## 文档关系
- README.md 末尾新增「相关补丁」交叉引用，指向 dsh/patches/openviking-zh-session-overview/。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "软件补丁",
  "name": "openviking_embed_retry",
  "source_extraction_id": "f95a3b93c92949d2a2a595662fba661a",
  "version": 1,
  "memory_type": "entities"
}
-->