# 禅道 Bug 4928
淮安存量房资金监管协议详情页选择「部分监管」时自行划转金额未随监管金额变化，2026-12-11 用户要求重新排查修复，并明确切换资金监管类型也要生效。

## 基本信息
- 链接 http://zentao-biz.zhi.com/index.php?m=bug&f=view&id=4928；项目为淮安存量房（cunliangfang）前端。
- 禅道状态 closed、类型 codeerror、严重程度 3；openedBy zhouzhijing、openedDate 2026-09-29 16:02:25。
- 历史动作：opened/assigned（zhouzhijing，2026-09-29 16:02:25）→ resolved（tiany，2026-09-29 16:10:43）→ closed（zhouzhijing，2026-09-29 18:00:45）。
- DBX 核实：resolution=fixed；复现步骤为部分监管时自行划转金额=合同金额−监管金额；附件 17342 截图 analyze_image 确认「部分监管/监管金额320000/自行划转91800」。

## 问题与修复诉求
- 缺陷：资金监管协议详情页选择「部分监管」时，自行划转金额应为「合同金额-监管金额」，但当前不随监管金额变动、始终为 0。
- 用户 2026-12-11 要求重新排查修复该问题。
- 用户补充要求：「切换资金监管类型」也要生效。
- 该 bug 此前已 resolved/closed，本次为重新排查修复，不是首次提单。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_4928",
  "source_extraction_id": "0d3215ef8f9744a489430709879c7805",
  "version": 2,
  "memory_type": "entities"
}
-->