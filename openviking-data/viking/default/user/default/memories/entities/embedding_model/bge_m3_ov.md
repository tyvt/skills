# 摘要
# bge-m3-ov
Derived Ollama embedding model used by OpenViking for Chinese semantic vectors.

## Identity
- Built from bge-m3 with Modelfile settings FROM bge-m3, PARAMETER num_ctx 8192, and PARAMETER num_batch 1024.
- Installed as bge-m3-ov:latest with ID fe46cd7338fe and size about 1.2 GB as of 2026-12-10.
- The config file path is C:\Users\Administrator\.openviking\bge-m3-ov.Modelfile.

## Usage
- OpenViking calls the model through LiteLLM using the model name ollama/bge-m3-ov.
- The configured api_base is http://127.0.0.1:11434 and the configured dimension is 1024.

## Troubleshooting
- num_batch 1024 was chosen to avoid the default batch 2048 limit that caused "Server disconnected".
- On 2026-12-10, embedding crashes were still reported even though this model and OpenViking max_concurrent=2 were in use.



（正文技术细节保留英文。）

<!-- MEMORY_FIELDS
{
  "category": "embedding_model",
  "name": "bge_m3_ov",
  "source_extraction_id": "6c620cd74f3543f0a6d9ed70b4e31f06",
  "version": 1,
  "memory_type": "entities"
}
-->