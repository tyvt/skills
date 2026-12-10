# 摘要
# Ollama
Local model-serving software that runs LLM and embedding models, including models used by OpenViking.

## Current State
- Version 0.40.16 was running on 2026-12-10.
- Installed models on 2026-12-10 were bge-m3-ov:latest (ID fe46cd7338fe, about 1.2 GB) and bge-m3:latest (ID 790764642607, about 1.2 GB).
- The service listens on port 11434 and exposes an OpenAI-compatible /v1/embeddings endpoint.

## OpenViking Role
- Ollama supplies the embedding model bge-m3-ov through LiteLLM as ollama/bge-m3-ov.
- The derived model is configured with num_ctx 8192 and num_batch 1024 to avoid earlier batch-size failures.
- OpenViking's live dense embedding config points to http://127.0.0.1:11434 with dimension 1024.

## Troubleshooting
- On 2026-12-10, the user reported that OpenViking embedding often crashed and suspected the Ollama vector model.
- The user felt model CPU and memory usage was not high and asked whether performance could be improved.
- OpenViking max_concurrent=2 was already active on 2026-12-10, so the earlier concurrency mitigation was not new.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "software",
  "name": "ollama",
  "source_extraction_id": "6c620cd74f3543f0a6d9ed70b4e31f06",
  "version": 1,
  "memory_type": "entities"
}
-->