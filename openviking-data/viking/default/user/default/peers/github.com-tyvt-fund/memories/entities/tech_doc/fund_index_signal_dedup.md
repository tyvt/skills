# 指数信号展示去重交接链
记录 2026-12-07 fund 仓库「指数信号展示去重」P0 成本交接 hop1 的目标、已完成改动与未完成待办。

## 交接元信息
- chain_id=fund-index-signal-dedup，hop=1，maxHops=10；第4节未完成项非空且 hop<10，本跳继续不终止。
- 交接文档 `D:/plan/fund/HANDOFF-CHAIN-fund-index-signal-dedup-hop1-20261207-134813.md`（9节66行）；等效成本 1.01M>1.00M（档位 mid，上限10跳）触发强制 P0 handoff。
- 计划 `D:/plan/fund/1fb867e188a5.md`：status approved / human_confirmed true，approved_sha256 `21dfff602a37b65763af27b6da07bd41fa24ef391308451c957d9e9731390b2e`，plan_review PASS。

## 目标与决策
- 用户原话「趋势熔断ⓘ距近252日高点 13.9%（需≥0%）…当前定投✓…买入上限 29,663.46…这些是不是都冗余了，我感觉都在说一件事」。
- 已选「按精简方案改（推荐）」：字段区只留买入上限；规则说明收进 ⓘ 移入提示；删近252日高点独立字段与当前定投标签；修复说明块买入上限错值与空值；所有指数统一处理；不再问方案。
- 验收口径：NDX/SPX 卡片各两行（趋势熔断回撤%、买入上限），ⓘ hover 显示规则说明，错值/空值消失，所有指数统一，用户确认通过后才提交。

## 已完成改动
- `us_index_signal.py:76-84` 删 detail 当前定投/停投；`:94-118` display_rows 删近252日高点行，只留趋势熔断+买入上限。
- `backtest_html.py:79-81` `_CONDITION_TIPS["趋势熔断"]` 改为「距近252日高点回撤达标即可定投（收盘低于买入上限）」。
- `web/advice_engine.js:66-68` threshold null/空串回退 config 0.05；`:91-99` trend detail 只回显回撤%与阈值；low/high/range detail 去重复「收盘 X」前缀。
- `tests/test_us_trend_fuse_dca.py:41-77` 更新断言：detail 不含当前定投、display_rows 2 行、conds 2 行。
- 单测 9 passed、node --check OK、`python backtest.py -m trade` EXIT=0、产物禁词 grep 0 次/新 tip 2 次；实机 NDX 两行 13.9%/29,663.46、SPX 两行 6.7%/7,427.98；截图 `C:/Users/Administrator/AppData/Local/Temp/fund-dedup-verify-20261207-134500.png` 自检有效。

## 待办与坑
- 修 ⓘ hover 无显示：`web/advice_engine.js:178` 的 cond-info span 缺 `data-tip`（DOM eval dataTip=null、afterContent=none），需加 `data-tip="${esc(c.tip)}"`；CSS `#daily-advice .cond-info:hover::after{content:attr(data-tip)}` 取不到内容。
- 改后 `python backtest.py -m trade` 全量重建（内嵌 JS 由 backtest_html.py:406 读入）；MCP agent-browser 打开 `file:///D:/repository/fund/output/backtest/trade_inception_present.html` eval 验证 data-tip+hover，截图存 %TEMP% 带时间戳、read_image 自检、present+内嵌发会话，ask_user_question 确认后才提交推送。
- P0 前端验证门：无禅道链接，用户确认通过即默认提交推送、禁止二次问提交方式；提交前核对脏文件，不提交 `env/.env`、`public/version.json`；确认后清理 `.task-state/regen-trade*.log` 与临时截图。
- 坑：浏览器 CLI 挂起须用 MCP gateway（server=agent-browser）；push.py 只刷新 advice 数据块须全量重建；不重跑已通过的单测/node--check/重建/grep/两行验证，不重新探索文件位置，不重复问方案；会话成本 1.01M 只做剩余项。
- 本跳进展：已读文档回报目标待办、加载 session-handoff 技能、读 `web/advice_engine.js:170-183` 确认缺 data-tip；首次编辑触发 orchestrator-gate（编码/样式改动须先 todo_write 出计划再落盘），已补 todo_write（6 pending/1 in progress/0 completed）。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "fund_index_signal_dedup",
  "source_extraction_id": "ea23ff321d5e4889a11373221c2f75d0",
  "version": 1,
  "memory_type": "entities"
}
-->