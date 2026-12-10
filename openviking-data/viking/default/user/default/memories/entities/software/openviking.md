# 摘要
# OpenViking
Local memory and knowledge service whose embedding path uses an Ollama model through LiteLLM.

## Runtime
- On 2026-12-10, the service was healthy and used VikingFS storage.
- The server listens on 127.0.0.1:1933.
- The active config path is C:\Users\Administrator\.openviking\ov.conf.

## Embedding Configuration
- embedding.max_concurrent was 2 on 2026-12-10.
- embedding.allow_metadata_override was true.
- Dense embedding provider was litellm, model was ollama/bge-m3-ov, api_base was http://127.0.0.1:11434, and dimension was 1024.
- retrieval.enable_intent was false and retrieval.recall_intent_timeout_s was 2.0.

## Current Issue
- On 2026-12-10, the user reported repeated crashes during embedding while CPU and memory appeared low.
- The earlier concurrency mitigation max_concurrent=2 was already applied, and no final fix was confirmed in the recorded facts.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "software",
  "name": "openviking",
  "source_extraction_id": "6c620cd74f3543f0a6d9ed70b4e31f06",
  "version": 1,
  "memory_type": "entities"
}
-->