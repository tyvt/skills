# Piper TTS（记录）
Piper 是由 rhasspy 社区维护的本地离线语音合成工具，适合在 CPU 上实时播报。

## 定位与许可
- 项目由 rhasspy 社区活跃维护。
- 许可证为 GPL-3.0-or-later，可商用；对 Piper 自身的修改需要开源。
- 适合本地桌面工具、CPU 运行和打包为可执行文件。

## 技术与音色
- 使用 ONNX 模型和轻量运行时，每个音色包通常为几 MB 到几十 MB。
- 可通过 piper-tts pip 包或 onnxruntime 集成到 Python。
- 2026-12-03 已确认 piper-tts 1.8.0 的 Python API：`pip install piper-tts` 后可用 `PiperVoice.load(model_path, config_path, use_cuda=False)` 加载，`synthesize_wav(text, wav_file)` 写入内存 BytesIO；纯 CPU、离线。
- 中文音色是固定模型包，运行时按配置加载；切换音色等价于切换模型文件。
- 已知中文音色包括 zh_CN-huayan-medium（华燕，女声，官方 rhasspy 模型）和社区第三方 xiao-ya（晓雅，中文女声 medium）。

## 局限
- 中文音色数量少于 edge-tts 在线服务。
- 如果重点是大量中文音色和音质，edge-tts 更合适但需要联网。

<!-- MEMORY_FIELDS
{
  "category": "语音合成工具",
  "name": "piper_tts",
  "source_extraction_id": "96e1e4fec054489fb17d13cd17056ec6",
  "version": 2,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "语音合成工具",
  "name": "piper_tts",
  "source_extraction_id": "96e1e4fec054489fb17d13cd17056ec6",
  "version": 2,
  "memory_type": "entities"
}
-->