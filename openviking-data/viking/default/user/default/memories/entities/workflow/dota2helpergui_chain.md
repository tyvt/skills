# Dota2HelperGui 交接链
chain_id=Dota2HelperGui 交接链用于把 Dota2 Turbo Helper 的 TTS 改造为纯离线 Piper；交接文档保存在 D:\plan\dota2-helper\，按九节 P0 硬交接在 §4 未完成项处停在步骤边界。

## 链路规则
- 终止条件为 §4 未完成项清零/目标达成，不是跳数；AGENTS.md P0 不设 maxHops 且禁止任务未完成时停止，尽管交接文档显示 maxHops=10。
- 下一跳提示只保留四项：交接文档路径、阅读 §9、链路元信息、目标；target=new_once。

## 早期跳次
- h1（2026-12-03）：生成 HANDOFF-CHAIN-Dota2HelperGui-h1-20261203-1457.md（9 节，hop=1/10）。未完成：GUI 中文字体修复与截图复核、用户确认、Windows exe 构建、README GUI 节、过程产物清理；早期截图中文为方框，UI 验证失败且当时未构建 exe，后续重建。
- 排程 1bdf11d0-40eb-4560-b75c-66de5044ca47 于 2026-12-03 14:58:15 +08:00 触发 session-6cac86c7-519f-41fe-b23a-7a8cd27e17ae；排程 d7031f65-91c5-4311-803d-9dbd3cd5562a 于 15:32:35 +08:00 触发 session-d9d91601-8ee9-4645-bfc3-d8fd4d921bf2，剩余工程交给 h2。
- h2（2026-12-03）：HANDOFF-CHAIN-Dota2HelperGui-h2-20261203-1531.md（9 节，hop=2/10，§4 有 7 项）：确认中文音色列表；4 节计划审核+用户确认；gsi_server.py 离线引擎；GUI 音色下拉；spec/requirements 打包；README 同步；重建 exe+selftest+≥2 音色真实验证+清理。h2 未重跑 h1 的 py_compile、截图确认、edge-tts 安装或 git rev-parse。
- h3（2026-12-03）：完成计划审批（84/100 PASS）+用户确认、Piper 引擎、3 离线音色、GUI 下拉、config/spec/requirements/README 更新、exe 重建 GUI_SELFTEST_OK、源码级 3 音色离线合成与边界验证；P0 硬交接在任务接近完成但 §4 未清时触发。文档 HANDOFF-CHAIN-Dota2HelperGui-h3-20261203-1552.md；剩余：UI 验证门、冻结 exe 音色验证、过程产物清理、收尾报告。

## 后期跳次
- h4（2026-12-03）：从 D:/plan/dota2-helper/HANDOFF-CHAIN-Dota2HelperGui-h4-20261203-1615.md（hop=4）接续；完成 UI 验证门（新 exe --selftest TTS_ENABLED=1 出图，截图 980×700/155KB、中文正常，正文内嵌验证证据，用户确认通过），确认冻结日志无 zh is not supported（selftest 仅 300ms/daemon，根因以归档 zh.xml 证据为准），清理 build/、2 处 __pycache__、Temp 日志/探针/备份，验证图最后删，交付收尾报告且无待定项。
- 排程 958e56a8-a0de-4a36-900e-f8ce611bf086（2026-12-03 15:52:51 +08:00，target=new）触发 h4；该阶段按目标达成终止，后因新增英文英雄/装备名中文化需求重启为 h5。
- h5（2026-12-03，最终跳并完成）：HANDOFF-CHAIN-Dota2HelperGui-h5-20261203-1645.md（hop=5/10），目标为播报文本上屏+断句+英雄/装备/技能名中文化、重建 exe 过 UI 门、零联网产物、非 git 仓不提交。因 gist 仅 116 英雄而 hero_stats.json 有 127，用户要求先审查完整性；改用 Valve 官方 datafeed（127/127 英雄、529 装备、2466 技能全中文）生成 dota_names_zh.py（HERO_ZH 127 + NAME_ZH 3583 + to_zh），接入 speak()，spec 加 hiddenimports，修复 CJK 词边界，回填 v3 approved sha（709406cf…）。py_compile+smoke test 通过；exe 重建 BUILD_EXIT=0（17:07，512206172 字节）；--selftest 出图 980×700/171658 字节、present+内嵌、用户确认 UI 门通过；验证图与过程产物清零。
- 排程 8a687061...（2026-12-03 16:45:54 +08:00，target=new_once）触发 h5；§4 最终六项全清、目标达成。h6（2026-12-03，完成）因用户新增「所有数据进 SQLite + 打包只打一种语音」任务并同意交接而重启，文档 D:/plan/dota2-helper/HANDOFF-CHAIN-Dota2HelperGui-h6-20261203-1722.md（9 节，含文件锚点、验证状态、已知坑），采集语音包结构/复制逻辑/DB 结构，排程 17:23:01 新会话（new_once）接续；明确不重跑上游根因定位、音频后端安装、中文源拉取、播报/日志中文化、旧计划审核。用户确认保留 huayan、GUI 下拉收窄为 1 个、dota_names_zh.py 迁移后删除；计划 PASS（82/100，0 个 P0）并纳入 3 个 P1 建议。完成 name_map/name_db 迁移、单音色打包、rc=None 复制修复、exe --selftest 出图、截图自检、present+内嵌、用户确认 UI 门通过，清理截图、build_h6.log/exit、build/、__pycache__，保留 dist/与 data/opendota.db；非 git 未提交，待定项无。

## 终止状态
- h4 和 h5 均曾按 §9 判定链路终止；h5 后因 h6 新任务重启，h6 目标达成后 chain_id=Dota2HelperGui hop6 完成，无需再排下一跳。


<!-- MEMORY_FIELDS
{
  "category": "workflow",
  "name": "dota2helpergui_chain",
  "source_extraction_id": "99cb462547c147a3bec80059c306dc71",
  "version": 6,
  "memory_type": "entities"
}
-->