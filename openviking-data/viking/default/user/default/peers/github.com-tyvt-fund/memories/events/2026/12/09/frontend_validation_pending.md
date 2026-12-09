# Summary
As of the 2026-12-08 handoff, front-end hover screenshots and user confirmation were not executed because agent-browser CDP repeatedly failed; commit was blocked, and the next step was viewport hover validation on a buy day and a non-buy day followed by commit and push after confirmation.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...52 | - build/test：**已通过**（py_compile COMPILE_OK；pytest 22 passed；node --check JS_OK）。
53 | - 重生成：**已通过**（backtest.py -m trade EXIT=0）。
54 | - 数据层核对：**已通过**（逐日条件随日期变化、买入日全达标、非双创无倍数，详见第 3 节）。
55 | - 前端 hover 截图/用户确认：**未执行**（本会话 agent-browser CDP 反复失效，见第 5 节调用要点）；验证门只管「是否允许提交」，不阻止如实交接，hop8 据此续接。
56 | - 当前代码状态：全部实施完成、测试全过、重生成完成；**未提交**。
57 |
58 | ## 已知坑与禁止重做
59 | - 禁止重跑 plan_review/人工确认（已批已确认）；禁止重跑已通过的 pytest/node --check/重生成/数据层核对。
60 | - 禁止沿用 hop4「无 recompute 项原样回显今天值」口径——用户明确否决，已改。
61 | - evaluator 签名不一：cn_broad keyword-only `buy_only`（本生成器不传 buy_only，取 criteria）；红利仅 bool 已自组 detail。
62 | - agent-browser 坑（关键）：① `.cmd` 包装器须 `cmd.exe /c "..."` 调用，MSYS 直接 exec 返回 126；② open 带 URL 因 10MB+外部请求 never-idle 卡住，分步 open(blank)→network route abort fetch/xhr→navigate；③ 独立 shell 逐条传 `--session`；④ 勿 job_kill 浏览器会话（杀守护进程致 CDP 全断）；⑤ `screenshot --full` 丢 hover tooltip，用 viewport 截图；⑥ 截图落 `$env:TEMP`，内嵌路径正斜杠 `<C:/Users/.../Temp/图-YYYYMMDD-HHMMSS.png>`，确认通过前勿删。
63 | - 无 task-watchdog.ps1；长任务用 ops_bash run_in_background + job_output。
64 | - 禁止全仓 grep / 整读大文件；`trade_inception_present.html` 10.8MB 只 grep 窄模式。
65 | - Windows 取时间用 `date +%Y%m%d-%H%M%S`（MSYS）；schedule DTSTART 按 skill 用 `Get-Date -Format 'yyyyMMddTHHmmss'` 配 TZID=Asia/Shanghai（在 pwsh 或由宿主算），现算 +10~20 秒（≤30s）必须晚于当前时刻。
66 | - 用户 ask 曾等待约 330s，一次问清并给默认选项；前端验证门确认通过即提交推送，不再弹提交方式二次问。
67 | - 本跳（hop8 会话）教训：agent-browser 调试耗费大量成本触顶——hop9 直接用 cmd.exe 包装 + 分步导航形态，勿再逐形态试错。
68 |
69 | ## 新会话第一步
70 | 1. 读本文件第 5 节 chain 元信息并回报目标与待办：代码/测试/重生成/数据层核对**全部通过，勿重跑**；唯一待办=前端 hover 验证门 + 提交收尾。hop=8<10 且第 4 节未完成项非空，继续接续。
71 | 2. 用 `cmd.exe /c "agent-browser ..."` + 分步导航（见第 5/8 节要点）完成 hover 买入日 vs 非买入日多日期 viewport 截图 → read_image 自检 → present + 正文内嵌正斜杠绝对路径 → ask_user_question 确认 → 确认后提交推送（无禅道不回写）→ 清理 .tmp_fundchart_verify.sh 与证据图。
72 | 3. 若再次触顶且未完成项非空、hop<10，按 skill 交接 hop=9（prompt 四项：文档路径+读第9节+chain 元信息+一句目标）；未完成项为空或 hop≥10 则回报链路终止、不排程。
[Notice: 1 rendered line(s) use reversible escapes; ops_edit_file matches oldText as raw bytes first, then as this displayed form decoded.]
[Notice: 72 items displayed; complete=true; TruncatedBy: none; nextOffset=73; omitted=0; matched=72; failed=0.]

(Omitted 3605 bytes. Full formatted result stored at: C:\Users\ADMINI~1\AppData\Local\Temp\dsh-spill-6CAIQG\session-af98d902edc8\36e78c641d08-ops_inspect_local_file.txt. Use read with offset/limit, or grep this path to search within it.)

<!-- MEMORY_FIELDS
{
  "event_name": "frontend_validation_pending",
  "goal": "Record pending validation",
  "summary": "As of the 2026-12-08 handoff, front-end hover screenshots and user confirmation were not executed because agent-browser CDP repeatedly failed; commit was blocked, and the next step was viewport hover validation on a buy day and a non-buy day followed by commit and push after confirmation.",
  "ranges": "25-41",
  "source_extraction_id": "be9591c12d3d471eac3301d13fa60c33",
  "version": 1,
  "memory_type": "events"
}
-->