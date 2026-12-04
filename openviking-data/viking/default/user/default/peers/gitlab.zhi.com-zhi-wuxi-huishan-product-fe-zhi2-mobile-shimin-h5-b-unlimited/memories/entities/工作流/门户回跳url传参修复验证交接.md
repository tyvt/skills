# 门户回跳URL传参修复验证交接
该工作流记录 2026-12-03 returnUrl 修复代码推送后，因测试服重建外部依赖阻塞而逐跳交接轮询的实机验证门。

## 目标与规则
- 目标：完成真实链路 `returnUrl` 传参的实机验证与收尾；验收四条：①票据免登不闪登录页；②退出后整页回跳门户 dev 地址；③真实链路下 `portal-return-url` key 非 null；④直接本地登录退出仍回本地登录页。
- 终止只看交接文档第 4 节未完成项清零，不看 hop 数；reminder 若带「上限 10 / hop≥10 终止」，按 AGENTS.md P0（2026-11-23）否决、不标末跳，maxHops 仅作历史字段（hop9/10 prompt 未带 maxHops、未设末跳）。
- 排程：DTSTART 须用 `Get-Date` 现算本地时间 +15s 左右（date 命令返回 UTC 03:56、与北京时间差 8 小时，否则落过去不投递），target=new_once。

## 已完成与待办
- 已完成不重跑：计划复审 PASS；两仓改码已 commit+push（手持端 `3edd58c`、门户 `7f89f9575`，约 11:51 本地推送）；基线/改后构建 exit 0；白名单脚本 6/6；代码层确认 `stripUrlTicket()` 保留 `returnUrl`。
- 第 4 节待办 P0 验证门：轮询两仓测试服上线新 commit（手持端 `3edd58c` / 门户 `7f89f9575`）后，agent-browser 实机跑真实链路 + eval 断言（URL 含 `returnUrl`、`localStorage['portal-return-url']`=门户 dev、退出整页回跳门户 dev、免登不闪登录页）+ 双截图落 `$env:TEMP` 带时间戳、自检后 `present`+内嵌。
- 第 4 节待办 P0 用户确认：截图入会话后 `ask_user_question` 确认，不通过则 revert 两仓并重推；本任务无禅道、确认通过即已授权提交推送。
- 第 4 节待办 P0 收尾：清理 `$env:TEMP` 过程产物、`job_list` 无残留、两仓 `git status --short` 复核。
- 第 4 节待办 P1 回归：直接本地登录退出仍回本地登录页。

## 阻塞与持久证据
- 两仓测试服重建走外部 webhook，本地无 CI（无 `.github/workflows`）不可主动触发；须用户/运维触发 webhook 重建（手持端上线 `3edd58c`、门户上线 `7f89f9575`）方可推进，等待期间按 P0 不主动终止、逐跳轮询；交接 §57 禁 mock，验证须真实远程链路。
- 轮询持久证据：手持端 test 仍 `build-commit=0de6b75`（build-time `03:32:01Z`，期望 `3edd58c`）；门户 dev 用户 URL 返回 200、size 494-495、为「苏住房防台防汛」uni 页、标题异常、无 build-commit 标记、无 `7f89f9575`，地址疑似串部署（预期门户 admin 页）。
- 8099 部署面板属 taicang 项目，面板登记门户 dev 主机 `unlimited.g.h5.admin.web…zhi.com` 与用户验证 URL `unlimited.b.h5.admin.mobile.v2…zhishusz.com` 实为不同部署。
- 交接目录 `D:/plan/物业手持B端/`；每跳 9 节文档、第 4 节 4 项未完成保留、chain_id 不变、不设末跳。

## 逐跳交接记录
- hop1（成本 >1.00M）：`HANDOFF-CHAIN-门户回跳URL传参修复-hop1-20261203-114425.md`，下一跳 11:45:01、new_once、session `session-5247e47d…`，hop=2<10 链路继续。
- hop3：冲突处理后交接 `...hop3-20261203-1154.md`，新会话 `session-cc647221…`、11:55:31；执行 11:55-11:57 轮询旧包、触发 cost-meter「未命中 11k 极高」触顶信号；TEMP 产物 `z7120-ticketauth-test.mjs` 待清理、后台任务无残留。
- hop4（11:57-12:01）：三轮轮询旧包；hop5 交接 `...hop5-20261203-1200.md`、`schedule-0c8f400c…`、DTSTART 12:01:22、status=active、session `session-0962f67f…`，执行 12:01-12:03 读 65 行文档并两次轮询。
- hop6：交接 `...hop6-20261203-1202.md`、`schedule-4a02ea72`、DTSTART 12:03:37、schedule_list 首位 active；执行 12:03-12:04 轮询旧包、无代码改动/产物/job；hop7 交接 `...hop7-20261203-1204.md`、`session-bcece7ce…`、12:04:49、schedule_list 第一位 active。
- hop9（12:08，session 时间 04:08）：轮询手持端仍 `build-commit=0de6b75`、门户 dev size 495 无 `7f89f9575`，与 hop4-8 同一阻塞；未进可验证态，未出图/提交/推送/回写、无后台残留。hop10 交接 `D:/plan/物业手持B端/HANDOFF-CHAIN-门户回跳URL传参修复-hop10-20261203-1209.md`（9 节、第 4 节 4 项保留），下一跳 `session-98ba39c8-d543-468e-9d08-ebab7d78c063` 排 12:10:07、new_once、prompt 仅含文档路径/第 9 节/chain 元信息/目标，是否置顶无工具核验。
- hop15（occurrence 2026-12-03T05:36:58Z，session 时间 05:37）：读交接文档确认目标/待办（不重跑：门户H5 `d28de6c`、手持端 `3edd58c` 已 commit+push，plan 已 approved，不改 `zhi2-web-admin`，不做本地/mock 代替真实链路；文档与上下文无冲突、以文档为准）；轮询两仓仍未重建（手持端 test `build-commit=0de6b75` 期望 `3edd58c`；门户 dev 入口 bundle `index-BDYgmR6_.js` 未变、`returnUrl` grep=0）；未完成项非空、外部 webhook 未触发、本地无 CI，按协议继续交接 hop16（先取本地时间建跟踪；Bash 吞 `$` 变量，改用脚本文件）。

<!-- MEMORY_FIELDS
{
  "category": "工作流",
  "name": "门户回跳URL传参修复验证交接",
  "source_extraction_id": "dd9b1be059964f62af7b1945744eb21d",
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "version": 3,
  "memory_type": "entities"
}
-->