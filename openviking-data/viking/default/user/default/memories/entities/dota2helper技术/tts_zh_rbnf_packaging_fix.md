# Dota2Helper 中文 TTS 播报 zh is not supported 修复
冻结 exe 中 TTS 播报报 `zh is not supported`，根因是 PyInstaller 未打包 unicode_rbnf 语言数据导致中文音素化失败。

## 问题与根因
- 2026-12-03 用户报告 `[TTS] 播报失败（已忽略）：zh is not supported`，推翻上一轮「冻结 exe 音色验证完成」结论
- 报错唯一来源：`unicode_rbnf/engine.py:616` 的 `RbnfEngine.for_language(language)`，由 `phonemize_chinese.py:215` 以 `"zh"` 调用
- 根因：`RbnfEngine.for_language("zh")` 查 `_LANG_DIR/zh.xml`（实际为 `unicode_rbnf/rbnf/zh.xml`），frozen exe 未打包该数据文件
- 源码环境 huayan/chaowen/xiao_ya 三音色合成全 PASS，只有 frozen exe 失败，差异在数据打包
- selftest 仅等 300ms 且 worker 为 daemon 线程，进程退出强杀合成，「无失败告警」是假阴性

## 修复与验证
- 计划经 plan_review PASS（88→92），用户确认后实施
- `dota2-helper.spec` 的 datas 加入 `collect_data_files('unicode_rbnf')`（顶部显式 import），返回 94 项含 zh.xml
- 重建 exe：BUILD_EXIT=0，产物 504MB，models 355M 齐全
- 归档验证：exe 内含 `unicode_rbnf/rbnf/zh.xml`（rbnf 相关 102 项），落到 `_MEIPASS/unicode_rbnf/rbnf/zh.xml`

## 收尾验证与完成
- 2026-12-03 UI 验证门通过：新 exe `--selftest`（TTS_ENABLED=1）出图，截图自检 980×700、155KB、中文正常，present + 正文内嵌 `![验证证据]`（路径 `C:/Users/Administrator/AppData/Local/Temp/dota2-helper-gui-20261203-161634.png`），用户确认通过
- 冻结日志出现 `[TTS] 播报线程已启动, 音色=zh_CN-huayan-medium backend=auto` 与 `[TTS] 加载 Piper 音色=zh_CN-huayan-medium (离线)`，无 `zh is not supported`
- selftest 仅 300ms、worker 为 daemon，「无失败告警」为假阴性；根因消除以归档 zh.xml 证据为准，frozen 内 g2pW 真实出声合成未直接触发
- 过程产物清零：`build/`、2 处 `__pycache__`、Temp 日志/探针/备份全删，验证图最后删，TEMP 无 `dota2-*` 残留，无后台任务；非 git 仓未提交
- 2026-12-03 本轮待办全部完成并收尾，`zh is not supported` 根因已消除，无待定项

<!-- MEMORY_FIELDS
{
  "category": "Dota2Helper技术",
  "name": "tts_zh_rbnf_packaging_fix",
  "source_extraction_id": "1d2e0c3666544d8bb78ee0ebe9ca2a82",
  "version": 2,
  "memory_type": "entities"
}
-->