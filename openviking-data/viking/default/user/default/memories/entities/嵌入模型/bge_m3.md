# 记录 bge-m3（实体记录）

---
audit_status: valid
last_checked: 2026-11-26T20:17:54+08:00
verdict_note: 实机 ollama list 命中 bge-m3-latest(1.2GB)，记忆所述嵌入模型属实。
---
# bge-m3
Ollama 托管的嵌入模型，用于中文语义向量化。

## 基本信息
- 向量维度 1024，模型大小约 1.2GB，参数量 566.70M，上下文长度 8192，当前量化 F16（ollama show bge-m3）
- 中文嵌入效果强，于 2026-11-02 拉取成功
- 在 litellm 中模型名需写作 ollama/bge-m3

## 用途
- 作为 OpenViking 的 embedding 模型（dimension: 1024）
- 被 LiteLLMDenseEmbedder 通过 Ollama 调用

## 量化与变体（2026-12-11）
- Ollama 官方 bge-m3 三个 tag（latest/567m/567m-fp16）均为 F16：567m 的 model layer digest 为 sha256:daec91ff…，即本地那个 1.2GB blob，无传统 Q4/Q8 tag
- 量化 GGUF 来源：hf-mirror.com 的 gpustack/bge-m3-GGUF（60 likes、约 55k 下载），提供 Q2_K 到 Q8_0 全套量化
- bge-m3-Q8_0.gguf 大小为 634553760 字节（约 634MB），量化后维度仍为 1024，无需重建向量库
- huggingface.co 直连超时，hf-mirror.com 与 modelscope.cn 均返回 HTTP 200，下载量化模型无需开 VPN
- 2026-12-11 选定 Q8_0 为量化等级，新建独立模型 bge-m3-q8 并改 ov.conf 指向它

<!-- MEMORY_FIELDS
{
  "category": "嵌入模型",
  "name": "bge_m3",
  "source_extraction_id": "ce8eea326edf4cb3a79c8a1b5a8b85b1",
  "version": 2,
  "memory_type": "entities"
}
-->