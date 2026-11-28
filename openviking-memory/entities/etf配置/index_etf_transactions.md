---
audit_status: invalid
last_checked: 2026-11-28T20:23:44+08:00
verdict_note: savedTransactions/513880/518880 全仓源码0命中，index.html 无所述ETF买入流水，记忆描述与现状证据不符
---
# index.html ETF买入交易流水
`index.html` 中 `savedTransactions` 新增的 ETF 买入交易记录。

## 交易流水
- `id:24`：标的 `513880` 日经225，买入 6000 股 @1.806，金额 10836，手续费 5，无 lint 报错
- `id:26`：标的黄金ETF `518880`，买入 1400 股 @10.990，金额 15386，手续费 5，无 lint 报错

## 验证与归属
- 所属项目：repository
- 验证证据：extracted source=cursor project=repository
- 验证证据：session 5e61bba2（新增513880）、session 552a8855（新增518880）
- 涉及文件：index.html；来源会话：5e61bba2-5a53-4c49-8fd0-fc5535c622d1、552a8855-21c6-4a4a-9949-b15abaf1b7bd；代码基线：none

<!-- MEMORY_FIELDS
{
  "category": "ETF配置",
  "name": "index_etf_transactions",
  "source_extraction_id": "0e7434ba154d436d894fccd84beaef7d",
  "version": 1,
  "memory_type": "entities"
}
-->