# Dota2Helper TTS 方案选型历史
Dota2Helper 在 2026-12-03 从 edge-tts 转向纯离线 Piper 的评估与决策过程。

## 早期 edge-tts 状态
- 早期 selftest 使用 TTS_ENABLED=0；requirements.txt 声明 edge-tts>=6.1.9 但从未安装，旧 exe 被认为未含 edge_tts 构建。
- 2026-12-03 安装 edge-tts 7.4.2，源码导入验证通过；config 开启 TTS 后测试语音命中 gsi_server.py:129。
- 2026-12-03 重建 dist/Dota2Helper.exe（15:10），编入 14 个 edge_tts 模块，无 edge 警告，GUI_SELFTEST_OK；真实在线语音需联网到 Microsoft speech service，未测试。

## 方案评估与决策
- 2026-12-03 评估：本地离线/CPU/exe/少量中文音色优先 Piper；多音色或高质量保留 edge-tts；edge 默认 + piper 离线兜底的可切换架构仅为建议。
- 用户最终选择纯离线 Piper 方案，去掉 edge-tts。

<!-- MEMORY_FIELDS
{
  "category": "Dota2Helper技术",
  "name": "TTS方案选型历史",
  "source_extraction_id": "6c4ac860cb614e4595caab8d31148f04",
  "version": 1,
  "memory_type": "entities"
}
-->