# Summary
On 2026-12-03, dist/Dota2Helper.exe was rebuilt with edge_tts included; the PYZ contained 14 edge_tts modules, the warn file had no edge-related warnings, and exe selftest returned GUI_SELFTEST_OK. Real online voice output through Microsoft speech service was not tested.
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
**assistant**: 等构建完成：
**assistant**: 构建成功。现在验证新 exe 里确实打进了 edge_tts —— 用 PyInstaller 的 archive 查看工具确认，再跑一次 exe 自检：
**assistant**: 新 exe 已含 14 个 edge_tts 模块。最后一步：实机验证 exe 点"测试播报"不再报 `No module named 'edge_tts'`。用 exe 的 selftest + 强制 TTS 启用（但 selftest 里 `TTS_ENABLED=0` 会关语音）。改用直接跑 exe 的 Python 侧调用验证惰性导入在打包环境可用：

更可靠的方式是检查 warn 文件确认没有 edge_tts 缺失警告，然后跑 exe selftest 确认整体可启动：
**assistant**: 无 edge 相关警告，exe 自检通过。清理这次构建/验证的过程产物（`build/`、`__pycache__`、新截图），保留 dist：
**assistant**: 清理命令因 `for` 循环最后一项 `__pycache__` 不存在而返回 1，中断了后续。改成分号分隔的稳妥写法：
**assistant**: `dist/data` 是 exe 自检运行时按 `APP_DIR` 生成的数据目录，属正常产物。确认 job_list 无遗留：
**assistant**: 无遗留后台任务。

**`No module named 'edge_tts'` 已解决。**

**根因**：requirements.txt 声明了 `edge-tts>=6.1.9`，但之前从未安装；旧 exe 是缺该模块时打包的。你打开旧 exe 点语音播报时，惰性导入 `gsi_server.py:129` 失败，被 `gsi_server.py:122` 记成 `[TTS] 播报失败（已忽略）`。

**处理**：
- `pip install edge-tts` → 装了 7.4.2，源码侧 `import edge_tts` 已验证；
- 关掉两个占用旧 exe 的进程后重建 → 新 `dist/Dota2Helper.exe`（15:10）PYZ 内含 14 个 edge_tts 模块、warn 无 edge 警告；
- exe 自检 `GUI_SELFTEST_OK`，打包环境可正常启动。

**待定项**：edge-tts 为在线合成，实际出声需联网访问微软语音服务；本机未做真实联网播报验证（只验证模块已打包、惰性导入不失败）。你现在重新打开 `dist/Dota2Helper.exe` 点"测试播报"即可确认。

<!-- MEMORY_FIELDS
{
  "event_name": "tts_exe_packaged",
  "goal": "Package and verify TTS",
  "summary": "On 2026-12-03, dist/Dota2Helper.exe was rebuilt with edge_tts included; the PYZ contained 14 edge_tts modules, the warn file had no edge-related warnings, and exe selftest returned GUI_SELFTEST_OK. Real online voice output through Microsoft speech service was not tested.",
  "ranges": "0-44",
  "source_extraction_id": "41d340c646e04068b6134bfc5f807945",
  "version": 1,
  "memory_type": "events"
}
-->