# Summary
On 2026-12-03, rebuilding dist/Dota2Helper.exe first failed with PermissionError WinError 5 because two Dota2Helper.exe processes, PID 27572 and PID 31088, locked the old exe. The user closed them and the rebuild was retried without force-killing the program.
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
**assistant**: 源码侧已恢复。现在重建 exe 把 edge_tts 打进去（后台）：
**assistant**: 构建期间确认一件事：`gsi_server.py:122-123` 的 try/except 会忽略播报失败，所以用户看到的 `No module named 'edge_tts'` 若是**源码直接跑 CLI/gsi_server.py** 的顶层报错，可能来自别处。检查是否有其它未包裹的导入路径：
**assistant**: 只有一处惰性导入且被 try/except 包裹，**源码侧不会抛未捕获异常**。所以报错来源最可能是之前打包的 exe（不带 edge_tts）。等重建完成：
**assistant**: 构建到 EXE 阶段失败：`PermissionError: WinError 5` —— 旧 `dist/Dota2Helper.exe` 被占用（用户可能正开着 exe 才报的 edge_tts 错误）。PKZ/PKG 都已成功，只差替换 exe。

先确认占用进程，提示用户关闭；同时不能强杀用户程序。查占用：
**assistant**: 确认：有两个 `Dota2Helper.exe` 进程在跑（PID 27572、31088），正是它们锁住了 exe 文件——也解释了用户为何看到 `No module named 'edge_tts'`（旧 exe 运行时点语音触发）。

需要请用户关闭这两个进程，我才能重建 exe 替换文件。这是必须用户配合的一步（不能强杀用户正在用的程序）：
**assistant**: 用户已关闭进程。确认无占用后重建：
**assistant**: 进程已清空。重建 exe（后台）：

<!-- MEMORY_FIELDS
{
  "event_name": "exe_build_unlocked",
  "goal": "Resolve exe build lock",
  "summary": "On 2026-12-03, rebuilding dist/Dota2Helper.exe first failed with PermissionError WinError 5 because two Dota2Helper.exe processes, PID 27572 and PID 31088, locked the old exe. The user closed them and the rebuild was retried without force-killing the program.",
  "ranges": "0-27",
  "source_extraction_id": "41d340c646e04068b6134bfc5f807945",
  "version": 1,
  "memory_type": "events"
}
-->