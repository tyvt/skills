# fund-chart-tooltip-daily-metrics 交接链
记录 fund 仓库图表 hover 从当日值改为历史交易日真实指标读数的 hop8 交接状态、实现验证与提交前验证门。

## 链路与状态
- chain_id=fund-chart-tooltip-daily-metrics；当前 hop=8/maxHops=10；当前文档 `D:/plan/fund/HANDOFF-CHAIN-fund-chart-tooltip-daily-metrics-hop8-20261208-1548.md`（72 行，revision `73e9d17118c05c5bb6caf12a87ca48401ea843669087c600511763e71e289e7f`，bytes=11452），会话 2026-12-08 07:50-07:51，cwd=`D:\repository\fund`；文档冲突以交接文档为准，本链遵循 maxHops=10。
- 本跳因累计等效成本 1.01M 越过 1.00M 自动交接档位（mid，上限 10 跳）在步骤边界交接；浏览器验证受工具问题阻碍，非 commit/build/ask 进行中，验证门只管是否允许提交、不阻止如实交接；hop1-hop7 已存档勿重跑。
- 历史 hop7 文档 `D:\plan\fund\HANDOFF-CHAIN-fund-chart-tooltip-daily-metrics-hop7-20261208-1533.md`（78 行，revision `97deb0cb…`，bytes=12136），会话 2026-12-08 07:34；hop7 由 schedule-1fe126d3-4a2d-41e0-b573-328a27d4c263（RRULE DAILY COUNT=1，DTSTART Asia/Shanghai 2026-12-08 15:34:19）投递到 session-fc392ba7-a44b-447a-b413-fd757cd8e6a3，deliveredAt 2026-12-08T07:34:20.797Z，status=ended。
- 已批计划 `D:/plan/fund/20261208-1522-chart-tooltip-real-daily-metrics.md`：approved、human_confirmed true、approved_sha256=f1034de098acc445523c30ce0557d75c81cdab73e7476e17fb89aa5d43b8bb5c、approved_version 1，plan_review pass(84/100)；禁止重跑 plan_review/人工确认。
- 当前代码、测试、重生成、数据层核对全部通过但未提交；worktree master dirty，HEAD `799eba367a5c`，脏文件含 hop4 半成品、本跳改动和重生成 HTML；提交前按 submodule-commit/repo-safety 核对范围；若再次触顶且第4节未完成、hop<10，则交接 hop9，文档路径+第9节+chain 元信息+一句目标；第4节清空或 hop>=10 则终止不排程。

## 验收口径
- 用户目标：图表 hover 显示当日所有指标且每个指标一行；每个指数指标不同；美股和红利类无倍投逻辑、只有双创有；历史日期要显示历史那一天的值；当时买入日应显示当时条件符合，不能用今天不符合的指标。
- 验收：hover 历史交易日 D 显示 D 日真实指标读数（各指数不同）+ D 日达标状态（买入日显示当时条件符合）+ D 日涨跌幅 + D 日双创倍数（仅 399006/000688；红利/美股无倍数行）；hop4「今天值原样回显」口径作废。
- 三项早期口径已确认禁止重复问：各指数指标不同、红利美股无倍数、历史当日真值；changePct 与双创倍数口径（仅 399006/000688）不变。
- 完成判定=前端 hover 多日期截图入会话且用户确认 + 代码提交推送 + 临时产物清理；pytest/node --check/重生成/数据层核对已全过勿重跑。

## 实现与验证
- 逐日 criteria 生成器已落地：`backtest_buy_signals.py` L518 `_daily_criteria_snapshot`（行→evaluator snapshot，row_field 逐日取值）、L565 `_criteria_to_rows`（过滤 applicable+展平 display_rows）、L589 `_dividend_daily_criteria`（红利 bool evaluator 自组 detail，B 闸门读 describe_dividend_b_gate）、L645 `daily_conditions_by_code(code,panel,kind,...)`（kind∈cn_broad/cyb/us/dividend，异常/缺列回退 []，不硬失败）。
- 数据通道：`backtest_buy_signals.py:1004` `build_daily_table_range` 增 `cond_by_date=None`，L1050 写 `cond_json`（json.dumps，不影响原 5 列调用方）；`backtest_trade_signals.py:902` 导入生成器，L914 `_maybe_add` 增 `cond_kind/cond_growth`，dividend/cn_broad/cyb/us 分别在 L966/987/1001/1019 传参，us 带 cond_growth。
- 透出与建议：`backtest_html.py:314/320/326/330-334/360` `_table_to_series` 解析 cond_json→cond_by_date，`build_chart_payload` 自动带出；`backtest_html.py:485/499-507` `build_advice_by_date` 优先用 D 日真实 criteria（name/passed/detail 直出），缺失/空回退 recompute。
- 测试改动：`tests/test_backtest_html.py` 的 `test_build_advice_by_date_recompute_and_lookback` 删除被否决的「无 recompute 原样回显分位 20%」断言并改断言窗口随日变化；新增 `test_build_advice_by_date_uses_daily_conditions` 验证逐日 detail/passed 随日期变化、买入日达标。
- 验证结果：`py_compile`=COMPILE_OK，`pytest tests/test_backtest_html.py -q`=22 passed，`node --check`=JS_OK，`python backtest.py -m trade` EXIT=0；`output/backtest/trade_inception_present.html` 10.8MB，7 指数数据至 2026-12-04/07；数据层 `ADVICE_BY_DATE` 7 指数齐全，逐日条件真实变化（H30269 2901 天 2843 种、000922 2876 种、930955 2261 种），买入日全达标（H30269 1049/1049、000688 320/320、399006 763/763、NDX 1005/1005，未达标 0），非双创 mult=None，`ALL_DATA` 含 `cond_by_date`；前端 `buildAdviceTipLines(code,date)`/hover 透传 `labels[idx2]` 为 hop4 已落地结构，本跳未改。

## 待办与坑
- 前端验证门：用 agent-browser 打开 `file:///D:/repository/fund/output/backtest/trade_inception_present.html`，hover 同一指数买入日 vs 非买入日，确认 tooltip 指标读数随日期变化、买入日显示当时条件符合、红利/美股无倍数行；截图落 `$env:TEMP` 带时间戳，read_image/analyze_image 自检非空，present + 正文内嵌正斜杠绝对路径 `<C:/Users/用户/AppData/Local/Temp/图-YYYYMMDD-HHMMSS.png>`，再 ask_user_question 确认。
- 确认后收尾：先出图+用户确认→再提交；无禅道链接不回写，确认通过即提交推送且不再弹提交方式二次问；若用户明示暂不提交则从之；删除本仓 `.tmp_fundchart_verify.sh`，证据图在用户确认+提交后才清理（`$env:TEMP` 下 fc_test.png/fundchart_verify.log 等）。
- agent-browser：`agent-browser` 是 `.cmd` 包装器，MSYS bash 直接 exec 返回 126，须用 `cmd.exe /c "agent-browser ..."`；open 带 URL 会因 10MB HTML+外部行情请求 never-idle 卡住，用 `open --session X` 空白页→`network route '*' --abort --resource-type fetch/xhr`→`navigate <url>` 分步；每个独立 shell 逐条传 `--session <name>`，不要 job_kill 浏览器会话；`--full` 会丢 hover tooltip，使用 viewport 截图；hop9 直接用 cmd.exe 包装+分步导航，勿再逐形态试错。
- 禁止重跑 plan_review/人工确认/pytest/node --check/重生成/数据层核对；禁止全仓 grep 或整读 `trade_inception_present.html`，只 grep 窄模式；无 `task-watchdog.ps1`，长任务用 `ops_bash run_in_background` + `job_output`。
- Windows 取时间用 `date +%Y%m%d-%H%M%S`（MSYS）；schedule DTSTART 用 `Get-Date -Format 'yyyyMMddTHHmmss'` 配 TZID=Asia/Shanghai，在 pwsh 或宿主算，现算 +10~20 秒（≤30s）且必须晚于当前时刻，target=new_once，新排程显示在列表最顶部；用户 ask 曾等待约 330s，一次问清并给默认选项。

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "fund_chart_tooltip",
  "source_extraction_id": "ecfa44a0d0b44538a39779a177c89753",
  "peer_id": "github.com-tyvt-fund",
  "version": 9,
  "memory_type": "entities"
}
-->