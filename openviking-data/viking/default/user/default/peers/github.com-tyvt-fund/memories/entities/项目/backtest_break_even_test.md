# 回本时间极端场景测试
投资推送项目 2026-12-06 新增的回本时间极端测试，需求变更为仅输出 Markdown、不再写入 HTML 面板。

## 目标与口径
- 原始目标：埋时间序列追踪，输出绝对回本时间、最长水下时间、浮亏最深点时间坐标；对比系统低位定投、无脑普通日定投、首日一次性买入三策略，本金统一 100,000。
- 回本口径：一次性买入为账户市值 ≥ 初始本金；定投为账户总市值 ≥ 累计投入本金（浮动盈利 ≥ 0）。
- 指标：绝对回本时间为首次浮亏转浮盈的交易日/自然日并与同日一次性买入对比；最长水下时间为连续亏损天数；另记浮亏最深点时间坐标。
- 场景：A 买在历史大顶（美股 2021-12 加息熊市前夕或 2000 初科网泡沫顶；A股红利 2015-06 股灾顶或 2018-01）；B 底部长期震荡（A股 2011-2014，美股 2000-2003 真实窗口）。
- 预期：系统较一次性买入回本缩短 50% 以上、最大浮亏减轻 30% 以上；计划审核 84/100 无 P0，用户确认全部推荐默认值与美股磨底窗口。

## 实现与数据
- 新增 `backtest_break_even.py`；`backtest.py` 注册 `--mode break-even`（+2 行）；`backtest_html.py` 原加的回本区块渲染与原子刷新已撤销；产物仅 `output/backtest/break_even.md`（10 组场景×指数，141 行），命令退出码 0。
- 数据源：FRED NASDAQ100 至 1986（覆盖 2000 顶与 2000-2003 磨底）；FRED 标普500 至 2016；akshare 自 2004；config 原裁剪至 2010/2013，长历史改为更长超时抓取并缓存。
- Bug1：`simulate()` 第 199 行 `if amount <= 0: continue` 使 lump 首日后每日跳过、仅 1 个点；已修复为逐日记录持仓市值。
- Bug2：`compute_metrics()` 第 229–232 行以「首次 profit>0」判定，造成 NDX「回本 1 日/水下 813 日」冲突；已改为「先水下、后转浮盈」，全程未水下记 0 日，同步 Markdown 脚注与 docstring。
- 修复后 NDX lump 真实浮亏 -82.8% / 水下 2456 日、回本日不再失真；精简单元断言通过（3 点、be_days=2、worst<0、未水下=0）。

## 变更与提交
- 用户 2026-12-06 变更需求：回本测试只写 md、不写 HTML，前端验证门取消；正确命令 `python backtest.py --mode break-even`（无 `--no-refresh-panel` 参数）。
- 撤销 HTML 侧：整体还原 `backtest_html.py` 的 129 行 BREAK_EVEN 注入；从 `backtest_break_even.py` 移除 `build_html_tables()`、面板注入段、`--no-panel` 参数及无用导入；清理面板历史残留 BREAK_EVEN 区块（残留 0）。
- 用户选择「重跑 HTML，仅提交」：用 `--mode trade` 正式重建干净面板替代手工清理，本地提交不推送；此前 agent-browser 验证过的回本区块渲染随需求取消。
- 本地提交 `07fe0b7`，仅含 `backtest.py`（+2）与 `backtest_break_even.py`（新增）；`_review.json`、`docs/backtest_validation.md` 非本任务产物，保留工作区。
- 改动前后 py_compile 三文件通过；全量测试套件未跑（仓库无回本测试文件），仅窄编译与断言；原交接文档 `D:/plan/fund/HANDOFF-CHAIN-fund-break-even-extreme-hop1-20261206-0943.md`（hop1/10，下一跳 schedule-b1ddd12c），链路已终止。

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "backtest_break_even_test",
  "source_extraction_id": "11b5fcdc46b64a02af7e3ffe149498a3",
  "peer_id": "github.com-tyvt-fund",
  "version": 3,
  "memory_type": "entities"
}
-->