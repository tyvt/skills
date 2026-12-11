---
id: "7d4b871c-99d2-455e-baa9-3b27e463935d"
title: "OpenViking 本地性能瓶颈诊断与 Embedding 模型选型（2026-12-11）"
description: "实测定位本地 OpenViking 慢的瓶颈在 embedding（bge-m3-ov 走 Ollama 纯 CPU 推理、队列积压），非 VLM 并发/锁轮询/RAGFS 缓存；评估 magpie 网关替代与轻量模型可行性。"
status: "active"
created_at: "2026-12-11T06:46:06.934Z"
updated_at: "2026-12-11T06:46:06.934Z"
content_hash: "c4fcfd0468a5783036a2bc8e68d54b558bacfba1f1f54de503174fab3fe3d6da"
source_paths:
  []
session_ids:
  - "mnemon-review-v1-3d07c30e-7b35-467c-83cb-3b6a643c62ce"
memory_body_ids:
  []
---

# 适用场景

本地 OpenViking 检索/入库变慢、`ov status` 的 queue 组件 unhealthy（Embedding pending 堆积）时，先按本诊断定位真正瓶颈，再决定是否调 VLM 并发 / 锁轮询 / 缓存或换 embedding 模型。避免照搬通用贴文建议而改错参数。

# 结论（2026-12-11 实测）

本机慢的瓶颈在 **embedding 后端**：`bge-m3-ov` 经 LiteLLM 走本地 Ollama（`http://127.0.0.1:11434/v1`）**纯 CPU 推理**，单次 3–53s，把 Embedding 队列拖出积压。**不是** VLM 并发、锁轮询或 RAGFS 缓存问题——这三项调整对本机无效，尤其别把 VLM 并发降到 3–5（会拖慢记忆抽取）。当前"限流=2、单条 6–16 秒"是有界但慢的稳定态。

# 证据（本轮实测 2026-12-11 14:37）

| 排查项 | 实测 | 判定 |
|---|---|---|
| `/health` | 200，latency 32ms，healthy，v0.5.5，auth_mode=dev | 服务未卡死，排除事件循环被协程拖垮 |
| VLM 并发 | `~/.openviking/ov.conf`：`vlm.max_concurrent=8`、`query_planner.max_concurrent=8`；近 2000 行日志 VLM slow call **0 条** | 不是瓶颈（11-09 已从 4→8 验证 8/8 成功） |
| 锁轮询 | 全 `~/.openviking/server.log` `Still waiting for lock` **0 命中** | 不是瓶颈，无需调 `v2_lock_retry_interval` |
| Embedding | 末 1500 行日志 slow call **694 条全是 bge-m3-ov**，avg 11863ms、min 3032ms、max 52907ms，`wait_ms` avg=0（时间全在 Ollama 内部，非 OpenViking 排队） | **真瓶颈** |
| 后端进程 | `llama-server` PID 12028 实时 ~0.41 核、WS 236MB，持续在算 | CPU 推理确认 |
| 队列 | `ov status`：Embedding **150 pending / 14 running / 2 errors**；retrieval 115 queries / 20% zero-result | 下游积压，是嵌入慢的结果而非原因 |
| 缓存 | 配置中 `cache/redis/ragfs` 命中 **0**（未开启） | 文件系统非慢点，开了也帮不上 |

历史印证：11-14 已定位本机无独显（Intel UHD 770 + R5 430），bge-m3-ov 在 Ollama 纯 CPU 单槽串行，并发排队触发读超时 → `OllamaException - Server disconnected`；当时按用户"最小止血"偏好把 `embedding.max_concurrent` 从 10 降到 2 并验证 16 并发 0 断连，此设置至今仍在（12-10 的 embedding 崩溃不是并发配置回退）。

# magpie 网关能否替代 embedding（否）

网关 `http://127.0.0.1:3425/v1`（OpenAI 兼容）实测：

- `GET /v1/models` 返回约 33 个模型，全是 chat/VLM（hy4flash、grok、deepseek、composer、kimi、glm、doubao…），**无任何 embedding 模型**。
- `/v1/embeddings` 端点存在但无可用向量模型：调 `auto/hy4flash-free` → 500 `embedding model [hy4flash-free] not found`；调 `text-embedding-3-small` / `bge-m3` → 404 `magpie knows no model`。
- 所以把 `ov.conf` 的 `embedding.dense.api_base` 从 11434 改指 3425 **只会拿 404/500，不会加速**。
- 若要走网关，须在**网关后端**（报错里的 workbuddy）配置并暴露一个 embedding 模型且维度对齐——改的不是 OpenViking。

# 轻量模型权衡

本地仅 `bge-m3-ov` / `bge-m3`（均 1.2GB / 1024 维），vectordb ~232MB 按 1024 维建。

- **质量**：bge-m3 ~568M、8192 上下文、稠密+稀疏+多向量，长文档强；`bge-small-zh-v1.5`（24M / 512 维 / 512 上下文）短句尚可但长文本被**截断**丢语义，对记忆检索（条目本身是长文本）损失比降维更致命；`nomic-embed-text`（137M/768/8192）英文为主、中文弱于 bge 系列。
- **性能**：参数量差 ~20x，短文本实测可从 10s 级降到 1–3s；但长文本截断是"砍内容"换来的、Ollama 有固定开销，拿不到全额提速。
- **隐性成本**：换 512/768 维须改 `ov.conf` 的 `dimension: 1024` 并**重建 232MB 向量库 + 全库重嵌**，CPU 上几十分钟到数小时，可能吃掉日常省下的时间；1024 维里没有真正的"轻量"选项。
- **可行路径**：① 先不动模型，保留 bge-m3-ov + 限流 2 的稳定态；② 零迁移成本提速＝把 `~/.openviking/bge-m3-ov.Modelfile` 的 `num_ctx` 从 8192 下调到贴近真实需求（2048/4096），不改维度不重建；③ 确需换仅在条目普遍 <512 字时选 `bge-small-zh-v1.5`，先在临时模型上做一组 query 召回对比再决定。

# 关联文档

- 队列积压清理：`c95f7a22-3788-421e-abce-14d7aab4e417`（OpenViking queue.db 积压清理，Embedding/AddResource）。
- 队列恢复 SOP：`f29e5197-eb26-453f-ac21-3ce21bc3f22e`（ROOT 禁 cancel、磁盘任务 JSON）。
- 待定：150 条 pending 是否按上述 SOP 清理；是否需在临时模型上做召回对比。本轮只读、未改任何配置或网关状态。

# 证据来源

2026-12-11 14:37 只读探测：`~/.openviking/ov.conf` 及 `ov.conf.bak-*`、`bge-m3-ov.Modelfile`、`~/.openviking/server.log`（末 ~1500–2000 行 slow-call 统计）、`ov status` / `/health`、llama-server 实时 CPU、`/v1/models` 与 `/v1/embeddings` 探测、`ollama list`、vectordb 目录大小（~232MB）。配置中 api_key 已脱敏，未记录任何密钥。
