# Dota2HelperHeroBuild 交接链
chain_id=Dota2HelperHeroBuild 聚焦「按英雄从 OpenDota 生成出装/分路/加点」任务；2026-12-03 hop2 时 §4 未完成项清零、§9 目标达成曾判定 chain 终止、不排 hop=3，但同日因新反馈重启，经 hop3 硬交接后 hop4 于 2026-12-03 完成全部待办、目标达成并终止链路（细节见「英雄装备中文与标点停顿返工」卡）。

## 目标与范围
- 原始目标：页面能选英雄；出装/分路/加点按所选英雄从 OpenDota 拉取的数据生成；构建/手动更新入库、运行时零联网；重建 exe 过 UI 门；非 git 仓不提交。
- 本 hop 新增反馈：英雄下拉改中文；文档指出「下拉中文化代码已改完但未验证」，接手后只验证未完成项、不重跑上游已完成项（端点探测、计划送审、数据/拉取/推荐层实现）。

## 验证与重建
- 验证通过：py_compile 四文件 OK；opendota_cache.py selftest 6 项 PASS；data/ 与 dist/data/ 词表均 7440 条（未抹），三表 36/78/21 行；hero 类目 127 条，("hero","1")→敌法师、("hero","2")→斧王。
- to_zh 按键 ("hero", str(hid))（按 id，非英文名）；先前查 ("hero","Anti-Mage") 返回 None 是键用错、非 bug。
- exe 重建：python build_exe.py（exit 0），18:21 产物 dist/Dota2Helper.exe 488M；build_exe.py:73-79 复制 data/opendota.db 到 dist/data/opendota.db（592K，7440 词表 + 三表 + hero1=敌法师）。

## UI 门与收尾
- UI 门通过：exe --selftest 选中 id=1 出图 C:/Users/Administrator/AppData/Local/Temp/dota2-helper-gui-20261203-182203.png（980×700、132K、非空有效），下拉「敌法师（#1）」中文、来源 opendota_builds、分路「优势路（辅助）」、出装/加点按英雄给出；路径五项自检（尖括号、无反斜杠、.png、时间戳、/Temp/）通过，present + 正文内嵌验证图，用户确认通过。
- 清理（顺序硬约束）：dry-run 复核路径后删除 _restore_names.py、data/opendota.bad.*.db、/tmp/dota2-*.log、TEMP 两张截图，删后复核产物清零；保留 data/ 与 dist/data/ 的 DB 和 exe；非 git 未提交。
- 无后台任务残留，concise-report 收尾；功能已交付。

## hop4 完成与终止
- hop4（2026-12-03）承接交接文档第 4 节 7 项待办并全部清空（gsi 播报文案中文化、config 加 pause_seconds、全量验证、重建 exe、重过 UI 门、产物清理、concise-report）；细节见「英雄装备中文与标点停顿返工」卡。
- §9 目标达成，链路按未完成项清零终止（非 maxHops 触发）；排程写 hop=4 与文档 §5 hop=3 的差异系文档由 hop3 写下、目标即 hop4，非实质冲突。

<!-- MEMORY_FIELDS
{
  "category": "workflow",
  "name": "dota2helperherobuild_chain",
  "source_extraction_id": "252e1e6c074b47959c826d3ef233e37d",
  "version": 3,
  "memory_type": "entities"
}
-->