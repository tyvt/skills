# 股票看板财报折叠合并交接
本交接链记录 2026-11-30 股票看板财报折叠数据合并及后续 2026 季报修复。

## 需求与数据
- chain_id=股票看板财报折叠合并 为 hop=1、maxHops=10；此前“完成”说明只指图表/本地化链，财报折叠链并未完成。
- 用户要求摘要与原文合并、年报/季报可折叠、单季合计等于年报、PDF 链接可点、两页实机验证、截图入会话、用户确认与清理产物。
- 已确认设计：使用单季值、按年份折叠并保留原文列、授权重新抓数。
- fetch.py:89-90 原仅保留 12-31；THS 源含全部季度；2023 单季 182.89+209.87+205.66+227.07=825.49 亿等于年报。
- 首轮仅布局：Y 轴标题横向（nameLocation='end'、nameRotate=0），grid 间距 4-6%→6-7%（约 55px），高度 780→920px，卡片标题“📄 财报（摘要 + 原文）”，分红表独立；截图 stock-layout-003816-20261130-172556.png 与 stock-layout-600900-20261130-172557.png 通过检查，但用户因更深数据需求推翻该版。

## 重构与文件
- 计划 v2 通过；fetch_finance 改为返回 finance/quarters 字典，fetch_reports 增加 fy/q 字段，compile/dry-run 通过。
- 重抓结果：600900 为 26 年、93 季、0 总计异常；003816 为 13 年、53 季、0 总计异常，另排除一个已知 404；重写 003816.html 折叠渲染。
- 交接文档 D:/plan/股票看板/HANDOFF-CHAIN-股票看板财报折叠合并-hop1-20261130-1727.md 共 9 节，链元信息在第 5 节，第 4 节有 7 个未完成项，下一跳 schedule-3ca08789-60e7-471d-8691-829cb638c170 时间 2026-11-30T17:35:55+08:00。
- 无 package.json；静态 HTML/Python 项目无 npm build，基线检查用 node --check 加 fetch.py compile。
- token 映射对称且各 4 次；003816.html 为纯 LF、600900.html 为 CRLF；规范化 diff 确认仅 v2 变更后重生成 600900.html 为 258 CRLF、0 裸 LF，且无旧 003816/中国广核 token。

## 浏览器验证与 2026 修复
- 初查：003816 有 13 年行、13 折叠体、62 季行、33 个 PDF 链接、12 项四季校验通过；600900 有 26 年行、26 折叠体、112 季行、111 链接、0 失败。
- 浏览器按预期把表头自动包进 tbody；即使 sameParent:false，box.querySelector 仍找到目标，切换可用，无需平铺行重写。
- 截图 stock-verify-003816-20261130-173821.png 和 stock-verify-600900-20261130-173821.png 有效、非空、标题正确，嵌入含 ▸ 年行，初获用户确认。
- 用户随后反馈 2026 季报无处显示；根因是 renderReports 仅从 stockData.finance 构建年行，而 2026 有 Q1/Q2/Q3 与报告、无年度 finance 行。
- 修复使年行取 finance、quarters、reports 并集，无年报行时跳过四季校验，保留切换标签“(年报未披露)”后缀，并应用到两页，node --check 干净。

## 终验与收尾
- 修复后 003816 为 14 年行、600900 为 27 年行；两者四季合计错位为 0、切换可用，2026 行可展开 Q1/Q2/Q3 且附日期 PDF 链接。
- 截图 stock-verify-003816-2026fix-20261130-174149.png 和 stock-verify-600900-2026fix-20261130-174149.png 自检通过，使用正斜杠、尖括号、.png、时间戳与 Temp 路径，嵌入会话后用户确认。
- 无年报行即无 2026 合计行属预期；静态 grep 的 has2026=False 是假阴性，因为 2026 由 JS 运行时生成。
- 终止残留浏览器 job，TEMP 扫描与直接 glob 检查后删除 13 个 stock- 前缀 TEMP 产物，最终检查确认两文件修复逻辑。
- 链路终止：第 4 节清空且无下一跳。


<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "stock_report_fold_handoff",
  "source_extraction_id": "a1835e1567454dd081f01cdc7891a8b4",
  "version": 4,
  "memory_type": "entities"
}
-->