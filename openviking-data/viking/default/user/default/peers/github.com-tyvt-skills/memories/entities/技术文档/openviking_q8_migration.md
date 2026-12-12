# OpenViking embedding F16 换 Q8 与并行度任务
github.com-tyvt-skills 的 OpenViking embedding 从 F16 切到 Q8_0 并提升 Ollama 并行度的运维配置任务（chain_id=openviking-embed-q8，2026-12-11 hop=1/10）。

## 目标与决策
- 原始目标：「1和2都做，2重新找镜像，如果网络受限告知我，我开VPN」；1=OLLAMA_NUM_PARALLEL=2 提并行，2=embedding F16 换 Q8_0。
- 验收口径：embedding 维度 1024 不变（不重建向量库）、服务健康、队列积压清除、延迟下降。
- 用户确认量化档 Q8_0（634MB，质量几乎无损）；部署方式=新建独立模型 bge-m3-q8 + 改 ov.conf 一行，保留 F16 可回退。
- 硬门：配置改动需 plan + 人工确认，本轮已用 ask_user_question 取用户确认。

## 切换实施与验证
- 网络探测（2026-12-11）：huggingface.co 直连超时；hf-mirror.com HTTP 200 但约 3MB/min 过慢；modelscope.cn HTTP 200（4.8MB/s）。结论无需 VPN，走 modelscope。
- 官方 bge-m3 三个 tag（latest/567m/567m-fp16）全是 F16、无量化版；改用 gpustack/bge-m3-GGUF 的 bge-m3-Q8_0.gguf（634553760 B）。
- 下载到 C:/Users/Administrator/.openviking/bge-m3-Q8_0.gguf，SHA256=950f4a8e5e19477a6d3c26d2f162233c20002c601f75e4b002e3239997821167，与官方 manifest 一致。
- 新建 bge-m3-q8.Modelfile 并 ollama create 成功：bert/566.70M/ctx 8192/embed 1024/Q8_0/num_batch 1024；本地 /v1/embeddings 实测 model=bge-m3-q8 返回 1024 维。
- 备份 ov.conf.bak-20261211-q8 后改 ov.conf:26 「bge-m3-ov」→「bge-m3-q8」（dimension 1024 保持）；重启后 /health 200、ov status Connected/Healthy、Embedding=bge-m3-q8、Pending 3/in progress 6/errors 0（原 150 pending/14 running/2 errors）。

## 未完成待办
- 【P0】llama-server 仍 -np 1，OLLAMA_NUM_PARALLEL=2 未生效（详见 Ollama embedding 并行度实体）。
- 【P1】Q8 延迟样本不足：最近 400 行仅 2 条 q8 slow call，avg 8562ms/min 4797/max 12328（F16 基线 avg 11863ms）。
- 【P1】队列 pending 归零后再做最终延迟/队列验收；【P2】清理 %TEMP%/ms-speedtest.bin（若存在）。
- 完成判定：ov status 显示 bge-m3-q8 且队列 healthy/pending 归零，llama-server -np 2 生效（或明确记录 np 无法生效原因），延迟有可复现对比。

## 文件锚点
- C:/Users/Administrator/.openviking/ov.conf:26 — model 已改 bge-m3-q8。
- C:/Users/Administrator/.openviking/ov.conf.bak-20261211-q8 — 改动前备份。
- C:/Users/Administrator/.openviking/bge-m3-q8.Modelfile — 新建（FROM ./bge-m3-Q8_0.gguf; num_ctx 8192; num_batch 1024）。
- C:/Users/Administrator/.openviking/bge-m3-Q8_0.gguf — 新模型权重（634MB）。
- C:/Users/Administrator/.openviking/start-server.bat:5-13 可注入 env 持久化 np；watch-openviking.ps1:52-64 的 Ensure-Ollama 会重启 ollama，可能覆盖手动启动的 env。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "openviking_q8_migration",
  "source_extraction_id": "e36a406ea4c641bd8c94c95e4999f3c6",
  "version": 1,
  "memory_type": "entities"
}
-->