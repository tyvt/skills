# Dota2 加速模式辅助工具
本地模拟 Dota2 Turbo 辅助项目位于 D:\repository\dota2-helper，不启动 Dota2，不使用真实 GSI，也不做内存读写/注入/OCR。

## 结构与技术
- gsi_server.py：aiohttp POST 端口 53000，负责 draft/game 解析、幂等和三种 TTS 触发（选人后播报阵容与推荐分路/技能、金币达下一装备价、升级时给技能建议）；Piper 按音色懒加载并加锁，模型/json 从 _APP_DIR/models/ 解析，显式 espeak_data_dir/download_dir，rate/volume 经 _parse_pct 映射并有非法值保护与音色回退；hop6 后 PIPER_CN_VOICES 收窄为 huayan，旧配置自动回退。
- gsi_simulator.py：模拟发送端，支持 draft/game 切换和英雄/金币/等级/装备变化，以及单帧、周期、交互模式。
- opendota_cache.py：Turbo 缓存与离线查询，回退顺序 Turbo → normal → template → LLM。
- config.toml 有 voice/LLM/cache-update 开关；README.md、requirements.txt 存在；依赖 aiohttp、piper-tts、soundfile、sounddevice、pygame（回退）、py<3.11 的 tomli，以及离线音素化依赖 unicode_rbnf、sentence-stream、transformers（无 torch）。
- 后端为 aiohttp；音频走 BytesIO 无临时文件并用文本队列去抖；TTS_ENABLED=0 时禁用语音仅记录日志。GUI（app_gui.py）有中文音色下拉、_voice_label 友好名助手和 toggle_tts 附近的 change_voice 处理；hop6 后下拉仅华燕。

## 打包与离线语音
- PyInstaller onefile exe；build_exe.py 构建后把外部 models/ 复制到 dist/，并修复 PyInstaller run() 的 SystemExit 捕获；spec 打包运行时数据和固定 hiddenimports，transformers/torch 经 hiddenimports 打包，models 外置。
- 用户要求纯离线（"我不要在线的"）；XTTS 因非商用许可、GPU、重依赖被否；Piper 胜过 edge-tts 并被选中，edge-tts 已移除；piper-tts 1.8.0、Python API 与 SynthesisConfig API 已确认。
- hf-mirror.com 上找到四个中文音色（每个约 63MB onnx + 小 json）；CDN 403 后用带 User-Agent 的 curl 下载并 md5 校验。
- 原内置三个离线中文音色：huayan（espeak phonemizer，需 20MB espeak-ng-data）、xiao_ya 与 chaowen（pinyin phonemizer，需 g2pW g2pw.onnx、g2pw 包 --no-deps 安装的 3 个查表文件，以及从本地目录加载的 bert-base-chinese BertTokenizer；models/g2pW/config.py 通过 __file__ 设置 model_source）；三者均可完全离线合成。hop6 后打包只保留 huayan + espeak-ng-data + g2pW + SQLite 词表。
- 2026-12-03 hop6 修复 PyInstaller run() 成功返回 None 导致复制块跳过的问题，补跑复制后 dist/models 仅 huayan 一对 onnx/json，onnx 计数=1。

## 需求与验收
- 所有模拟均本地完成：不启动 Dota2、不用真实 GSI、比赛期间不请求外部 API。
- 载荷遵循社区 Dota2 GSI 格式以便切换到真实数据；替换 mock 源基本不需要改业务逻辑。
- 目标形态为 Windows .exe 和 Linux 版本；包含 GSI 连接测试和 mock GSI 语音播报测试。
- 支持 OpenDota 数据更新存入 SQLite；软件可运行、停止、暂停。

## 验证与当前状态
- py_compile 三个文件、四项 opendota_cache.py 自测、语法、SQLite 自测和 GUI 离屏启动通过；端到端检查覆盖选人锁定、金币触发（1500≥1400）、等级触发（5→6）、draft 不重播、坏 JSON 400、/health 200 和 TTS mock 队列去重。
- 2026-12-03 三音色离线合成、边界值验证与修改文件编译通过；冻结包 zh is not supported 与只合成不出声修复详见 Dota2Helper技术/tts_zh_rbnf_packaging_fix、Dota2Helper技术/audio_playback_fix。
- 工作区不是 git 仓库且未提交/推送；sounddevice/pygame 曾在构建环境缺失，已于 2026-12-03 安装并打包。
- 2026-12-03 播报改造完成：speak() 已加播报文字上屏与标点断句/拆短句，英雄/技能/装备名改用 Valve 官方 datafeed 全量中文化（127 英雄、3583 tokens）；exe 重建 BUILD_EXIT=0（512206172 字节）并过 UI 门。
- 2026-12-03 hop6 完成：中文名词表迁入 SQLite（3710 条）、静态模块删除、单音色打包、exe --selftest EXIT=0、UI 门用户确认、过程产物清理；详见「Dota2Helper技术/数据与语音打包现状」。


<!-- MEMORY_FIELDS
{
  "category": "软件项目",
  "name": "Dota2加速模式辅助工具",
  "source_extraction_id": "99cb462547c147a3bec80059c306dc71",
  "version": 11,
  "memory_type": "entities"
}
-->