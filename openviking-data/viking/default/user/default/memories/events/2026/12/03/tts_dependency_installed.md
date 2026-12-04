# Summary
On 2026-12-03, after the user reported 'No module named edge_tts', the missing dependency was identified: requirements.txt declared edge-tts>=6.1.9 but it had never been installed. edge-tts 7.4.2 was installed and source-side import edge_tts was verified.
# 2026-12-03 (Thursday) ChatLog:
**user**: No module named 'edge_tts'
**assistant**: 用户遇到 `No module named 'edge_tts'`——这是 TTS 启用时的依赖/打包问题。先窄定位代码里的 `edge_tts` 引用与依赖声明：
**assistant**: `edge_tts` 在 requirements.txt 已声明、`gsi_server.py:129` 惰性导入、spec:9 列为 hiddenimport。先确认当前环境是否真的安装、以及导入失败时的容错逻辑：
**assistant**: 当前环境未装 `edge-tts`（requirements 声明了但没装）。看惰性导入处是否有容错：
**assistant**: 根因明确：当前环境**未安装 `edge-tts`**（requirements.txt 已声明但从未安装），所以 TTS 惰性导入失败；之前的 selftest 都用 `TTS_ENABLED=0` 跳过语音才没暴露。打包时该模块也不在环境里，exe 自然也缺。

先安装依赖（可逆，符合"仅 pip 包"约束），再重建 exe：
**assistant**: 同时看 TTS 开关与错误日志语义——`gsi_server.py:122-123` 已 try/except 忽略播报失败，所以报错应来自别处。先确认用户报错来源场景：当前是 exe 运行还是源码运行未知，但先查 config 的 TTS 默认值：
**assistant**: 用户报错可能来自：exe 里 `edge_tts` 未打包进（构建时环境无该模块，spec 的 hiddenimports 找不到会静默跳过），运行时 `TTS_ENABLED` 默认跟随 config 的 `enabled=true`，点"测试播报"就触发惰性导入失败。

等安装完成：
**assistant**: `edge-tts 7.4.2` 装好了。现在判断报错来源：用户报错很可能来自 exe（构建时环境无该模块，exe 未打包 edge_tts）。先验证源码侧导入已恢复，并检查 spec 是否已含 edge_tts（有，:9）→ 重建 exe 即可带上：

<!-- MEMORY_FIELDS
{
  "event_name": "tts_dependency_installed",
  "goal": "Install TTS dependency",
  "summary": "On 2026-12-03, after the user reported 'No module named edge_tts', the missing dependency was identified: requirements.txt declared edge-tts>=6.1.9 but it had never been installed. edge-tts 7.4.2 was installed and source-side import edge_tts was verified.",
  "ranges": "0-13",
  "source_extraction_id": "41d340c646e04068b6134bfc5f807945",
  "version": 1,
  "memory_type": "events"
}
-->