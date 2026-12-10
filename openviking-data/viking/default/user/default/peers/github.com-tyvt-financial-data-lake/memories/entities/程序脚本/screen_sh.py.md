# screen sh.py（实体记录）
沪市打新底仓/选股筛选脚本，隶属数据湖选股模块、产出沪市候选池；内含红利质量指标判定逻辑，可被探针复用逐项判定任意股票而不落盘。

## 基础池与门槛
- 基础池 SQL（386-398 行）：沪市主板 A 股、list_date ≤ base−3 年、剔 ST/退市/科创板（substr(symbol,1,3) not like '688%'；沪市无创业板）
- 准入须同时满足：连续三年分红且三年股息率>3.5%、净利同比正、资产负债率<60%、支付率 30-80%、OCF/分红>1、ROE>8%、现金流/净利>80%、近 12 月收益>−20%、净利 CAGR>3%、三年累计分红>10 亿、年化波动<25%、63 日均额≥5000 万、股息率/均值<2 倍
- C1 连续分红与 C4 上市满三年须分开算；2026-11-15 核实 n_years 是分红年数而非上市年限，已提醒实现者
- 银行另过专项门（核心一级≥9.5% 等），2026-11-14 起要求近三年平均股息率严格>5%（共用 bank_screen.bank_gate）；股息率缺失或无效即不通过，非银行不受影响

## 回测排障与提交
- 2026-11-15 回测首个失败原因：向不接受该参数的 bank_gate() 传 yld3=；--non-bank 按 PIT 行业快照排除银行、应跳过银行指标查询，正常筛选保留门槛，修正分支后重跑
- 2026-11-14 首次 watchdog 包装器误报沪市脚本失败，实际 SCRIPT_EXIT=0 且三份结果 CSV 已写出；2026-11-15 明确回测哈希保护范围为正式筛选 CSV、底仓组合与治理缓存
- 2026-11-11 与 2026-11-14 两轮改动均未提交 git

## 优化、验证与关系
- 2026-11-11 性能优化：div_agg（screen_sz.py）原嵌套 groupby 循环约 11.8 万组 13.96s，向量化为一次 groupby(code,year)+pivot 后 0.57s（32.5×），输出逐行一致（5696 代码相同）
- 两处列表列展开由 iterrows 改 (n,3) 矩阵取列，沪市全量 32.3s→约 15s（2.2×，距 2 分钟上限约 8× 余量），CSV 前后 DataFrame.equals==True（12 行×25 列）；深市同受益：全量 6.2s，结果仍 9 只不变；screen_sz.py、screen_sh.py 均 py_compile 通过
- 2026-11-11 SQL 加剔科创板形成沪深统一基础池（与 screen_sz.py 对称）；同日探针复用其函数对 24 只深市票逐项判定 14 项，矩阵输出至 分析产出/_沪标逐项对比.csv
- 2026-11-14 银行股息率门槛重跑：沪市入选 11 只，含渝农商行（三年均值 5.69%）、沪农商行（5.45%）；3 家银行被专项门剔除，其中 1 家均值 4.71%，另 2 家高于 5% 但监管指标不达标
- 与 screen_sz.py（深市筛选，pay3 同口径）、final_portfolio_v3.py、annual_review.py 同属数据湖选股模块；筛选标准细节见实体「数据湖筛选标准」

<!-- MEMORY_FIELDS
{
  "category": "程序脚本",
  "name": "screen_sh.py",
  "source_extraction_id": "5c3f3461b9314d5982bba71ac83df20c",
  "peer_id": "github.com-tyvt-financial-data-lake",
  "version": 12,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "程序脚本",
  "name": "screen_sh.py",
  "source_extraction_id": "5c3f3461b9314d5982bba71ac83df20c",
  "peer_id": "github.com-tyvt-financial-data-lake",
  "version": 12,
  "memory_type": "entities"
}
-->