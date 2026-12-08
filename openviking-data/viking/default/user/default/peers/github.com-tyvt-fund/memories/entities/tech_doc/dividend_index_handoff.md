# 红利图表改价格指数交接链
记录 fund 仓库 2026-12-07 将红利指数交易面板图表价格序列改用各指数自身价格指数点位、与实时价同口径的交接、排程、实现与验证结果。

## 链路与判定
- chain_id=红利图表改价格指数；hop1 文档 `D:/plan/fund/HANDOFF-CHAIN-红利图表改价格指数-hop1-20261207-1534.md` 共9节，新会话先读§9、先回报目标与待办，文档与上下文冲突以文档为准。
- 原 hop1 排程 `schedule-6fa9deef-ca7d-45fa-a6ca-f525f837ea99`（RRULE FREQ=DAILY COUNT=1，target=new_once，本地 2026-12-07 15:33:06 Asia/Shanghai，status=active），新会话 `session-19f535a9-5bc2-4255-9dbe-db8e7de43de8`，cwd=`D:\repository\fund`，agentPreset=standard。
- 当前 hop3 文档 `D:\plan\fund\HANDOFF-CHAIN-红利图表改价格指数-hop3-20261207-1538.md`；§5 P0 裁决链路不设 maxHops/最后一跳，终止只看§4清空或§9达成，历史 maxHops=10、hop≥10终止、最后一跳标记一律不生效。
- 完成判定：`dad5adb`（或 rebase 后新 SHA）推送到 origin/master 且远端 SHA 核对一致；唯一未完成项清空后回报链路终止、不排下一跳；无禅道链接、不回写禅道。
- 2026-12-07 15:41:26 取得 NOW；连通检查与 fetch 成功但 push 因 github.com:443 约21秒超时失败，hop4 排程准备中，DTSTART 命令因 MSYS shell 语法错误退出2，未见排程完成。

## 目标与约束
- 原目标逐字：「回测用的数据保留，HTML里面用实盘数据，和实时数据对齐」；「三个红利指数都要对应自己的价格指数」。
- 验收：回测收益口径不变；交易面板 HTML 图表价格序列改用各红利指数自身价格指数点位，与盘中实时价同口径；三指数各自对应、无串行错位。
- 等效成本 1.12M 越过 1.00M 档位（mid，10跳）触发 P0 强制交接；处于步骤边界且前端验证已完成，故可交接。
- 用户确认验证通过即授权提交推送，禁止再弹二次询问；计划 `D:/plan/fund/session-7dc8a3f7c1a4.md` approved_sha256=`7b33a7c3af2adce3e8ac3c83ae3e8b5996aa805d57ec56c504f4afaa58f273f9`、version=2，用户已确认，勿重跑。
- 硬约束：三对映射 H30269/H20269、000922/H00922、930955/H20955 独立；`backtest_trade_signals.py:561,574`、`buy_amount_ranking.py:129`、`backtest_break_even.py:151` 的 `valuation_price_col="total_return_close"` 保持不动。

## 实现与验证
- `backtest_trade_signals.py:971` 红利分支 `price_col="total_return_close"` 改为 `price_col="close"`（单处替换）；回测收益口径不动。
- 单测 `PYTHONPATH=. python -m pytest tests/test_backtest_html.py -q` 改动前后均 14 passed；数据断言末值 H30269=11341.04 / 000922=5432.61 / 930955=11739.67，无 NaN，MATCH=True，全收益值 25038/11855/23682 不出现。
- 产物 `output/backtest/trade_inception_present.html` 重建 exit 0（15:21:14），HTML ALL_DATA closes 同上无 NaN；agent-browser 三截图；用户确认「验证通过」，盘中价与末值差=当日涨幅。
- 本地提交 `dad5adb`（`dad5adba8c619f8dda737c3c3eeefc44935c4e1e`）成功，1 file changed（1+/1-），仅 `backtest_trade_signals.py`；提交前 `git-ab.mjs D:\repository\fund master`（不加 --fetch）ahead=0/behind=0 upstream=origin/master。
- 过程产物清零：删除 `.task-state/regen-tr.log` 与3张 TEMP 截图并复核 removed；`job_list` 无后台 jobs，旧 job `bash-9407ef5133774c5b` 无需再停；提交时未 `git add -A`，`.cursor/rules/*` 删除、`.plan` 删除、`_review.json` 未跟踪均未 add。

## 待办与坑
- 待办：网络恢复后仅做 push（本地 ahead=1/behind=0，无需 rebase），随后 `git ls-remote origin master` 核对远端 SHA；若期间远端有新提交，先用 `git-ab.mjs D:\repository\fund --fetch master` 查 behind，>0 则 `git pull --rebase` 再推；提交已完成，勿重复 commit。
- 网络：跨多跳 github.com:443 不可达；hop3 `git ls-remote origin master` 21s exit 128；当前会话 ls-remote 返回 `358f7c32e6c76f285d8b5f30bbdecccfac9b9840 refs/heads/master` EXIT=0、fetch 后 HEAD=`dad5adb` behind=0/ahead=1，但 push/ls-remote 约21s超时、PUSH_EXIT=128；无代理配置（http.proxy/https.proxy 空、无 proxy env）。
- 每跳只做一次轻量连通判断（`git ls-remote origin master`），通了再 push，勿在同会话连试多次；`git-ab.mjs --fetch` 网络不通会失败，本地查 ahead/behind 去掉 `--fetch`。
- 文件读取：本地文件读取勿用 `viking:// read`（INVALID_URI），`.md` 交接文档用文本行读取器，read_image 仅支持 PNG/JPEG/WebP/GIF。
- `ALL_DATA` 非 `window` 全局（JS 闭包内），勿用 `window.ALL_DATA` 断言；agent-browser `select @e3 "930955"` 不生效，需完整 label；验证已完成，勿重做改法论证/单测/实机验证/本地提交。

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "dividend_index_handoff",
  "source_extraction_id": "ecfa44a0d0b44538a39779a177c89753",
  "peer_id": "github.com-tyvt-fund",
  "version": 3,
  "memory_type": "entities"
}
-->