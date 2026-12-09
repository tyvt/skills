# Dota2Helper 中文 TTS 只合成不出声修复
冻结 exe 中 TTS 音色可离线加载但播放失败，根因是 build 环境缺少 sounddevice/pygame wheel，PyInstaller 对找不到的 hiddenimport 只告警不打包。

## 问题与根因
- 2026-12-03 日志显示 `zh is not supported` 已消除、`zh_CN-huayan-medium` 音色离线加载成功，但报 `[音频] sounddevice 播放失败，尝试 pygame：No module named 'sounddevice'` 与 `pygame 亦不可用：No module named 'pygame'`，结果「本条只合成不播放」
- `dota2-helper.spec:15` hiddenimports 已列两后端、`requirements.txt:14,17` 已声明，源码无需改动；根因是 build 环境未装 wheel，PyInstaller 对缺失 hiddenimport 只告警不打包
- 属既有缺陷、非 zh 修复引入；此前验证只到「合成成功」、未到「实际出声」

## 修复与验证
- 用户批准修复与重建；装 pygame 2.6.1、sounddevice 0.5.6，源码环境三音频模块 + PortAudio 导入正常
- 重建 exe（job bash-91759539073149fd，BUILD_EXIT=0，产物 512121886 字节≈512MB，新 exe 16:26）
- 归档探针确认冻结 exe 含 pygame（39 binaries + 13 PYZ 模块）、sounddevice（3 PYZ 模块）、libportaudio64bit.dll，`No module named` 根因在归档层消除

## 收尾与局限
- 2026-12-03 UI 验证门通过：新 exe `--selftest` 出图 980×700/157KB、中文正常、TTS 离线加载无报错，用户确认通过
- 过程产物清零（build/、Temp 日志/探针/备份/旧截图，验证图最后删），TEMP 无 `dota2-*` 残留，无后台任务；非 git 仓未提交
- selftest 300ms daemon 不驱动真实出声，真机「测试播报」audible 确认由用户自行点验，是离屏环境唯一无法自动验证项

<!-- MEMORY_FIELDS
{
  "category": "Dota2Helper技术",
  "name": "audio_playback_fix",
  "source_extraction_id": "da850fa4c4b744739a49017e22eb046b",
  "version": 1,
  "memory_type": "entities"
}
-->