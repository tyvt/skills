# 记录 bge-m3-ov（实体记录）

---
audit_status: valid
last_checked: 2026-11-28T15:13:02+08:00
verdict_note: 仓库 collection_meta.json 及 embed patch 命中 num_batch/num_ctx 与 bge-m3-ov 配置，embedding 模型描述属实
---
# bge-m3-ov
bge-m3-ov 是 OpenViking 本地使用的 embedding 模型，由本地 Ollama 运行。

## 描述
- 派生自 bge-m3，调大 num_batch=1024、num_ctx=8192
- 向量维度为 1024 维

## 关系
- 由本地 Ollama 运行，为 OpenViking 提供 embedding

<!-- MEMORY_FIELDS
{
  "category": "嵌入模型",
  "name": "bge_m3_ov",
  "source_extraction_id": "ca1b4cb0635f4bb9a375cf3998105289",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "嵌入模型",
  "name": "bge_m3_ov",
  "source_extraction_id": "ca1b4cb0635f4bb9a375cf3998105289",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "嵌入模型",
  "name": "bge_m3_ov",
  "source_extraction_id": "ca1b4cb0635f4bb9a375cf3998105289",
  "version": 1,
  "memory_type": "entities"
}
-->