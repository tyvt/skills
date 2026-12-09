# Summary
On 2026-12-09, the user rejected code-level verification with an untested note as sufficient for bug7312 and required real browser verification, screenshot plus user confirmation before submission, push, or ZenTao writeback; if local data were absent, the user had to be told first and "fixed" must not be written back without instruction, while after verification commit, push, and writeback could proceed by default unless explicitly deferred.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: ...文档「剥 /api 会 405 登不进」警示针对**远程前端域名**；本地网关路由本就是 `/v3.0/**`，剥 `/api` 正确——须 agent-browser 实测登录不 405。收敛后定性 `total=0`：修复生效且本地确无数据→按用户指令如实报告、请测试建数据；有数据→重选同一楼幢→保存→落地端到端：full-page 截图落 `$env:TEMP` 长路径 → `read_image` 自检 → 同一条正文 `present` + `![验证证据](<C:/Users/Administrator/AppData/Local/Temp/...-YYYYMMDD-HHMMSS.png>)` 内嵌 → 弹 `ask_user_question` 验证门。勿用明文 JSON 直连 9214 判断业务。
19 | 2. 【P1·禅道回写】验证门通过后回写 bug 7312 comment（新禅道连接，附图，老禅道库禁写）。「本地无数据」分支则回报用户后按其指示，不擅自回写「已修复」。
20 | 3. 【P1·提交闭环】后端仓提交（仅 mapper xml `:186`/`:209`）→ 前端子模块提交（仅 `AppropriateTable.vue:243-249`）→ 父仓 gitlink（子模块先、父仓后，`GIT_EDITOR=true`）。收尾清理 `/tmp/jarcheck7312`、停 agent-browser 会话、job_list。
21 |
22 | ## 关键决策与约束
23 | - `chain_id=bug7312-rebuild-select`、`hop=24`、**不设 maxHops**（AGENTS.md P0 覆盖 skill 默认 10；终止只看第 4 节清空与否，与跳数无关，禁标「最后一跳」）、`原始目标=见第 2 节逐字`、`完成判定=第 4 节清空（真机验证+截图+用户确认 或 确认本地无数据并报告 + 禅道回写附图 + 提交闭环）`。
24 | - 计划已批准并人工确认（approved_version=1, approved_sha256=cb70f2c02d2520e7a33b759b68bfd6153905a8fd3b9c7546a90c9742738290f2，见 `bug7312-rebuild-select-hop3-20261209.md`），勿重写/勿重审。
25 | - 用户否决「代码级验证+标注未实测」捷径，必须真机；服务器服务已确认下线（hop16）。
26 | - 用户 hop22「本地启动gateway」hop23 已完成，勿重复启动；**勿 job_kill 网关 job `bash-e1c65e97b37c4a90` / PID 25652**（hop23 产物，跨会话保持存活）。
27 | - 前端验证门硬门：截图入会话+用户确认前禁止提交/推送/回写。「本地无数据」分支此门不适用，但须先回报用户确认分支判定。禅道任务免二次问：验证通过即默认提交推送+回写，除非明示暂不。
28 |...
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: 我已读完交接文档，先按第 9 节要求回报本跳目标与待办（不重跑 hop1~23）。

## 接到的目标与待办（hop=24）

**chain 元信息**：`chain_id=bug7312-rebuild-select`，hop=24，**不设 maxHops**；终止只看第 4 节「未完成项」是否清空，与跳数无关。

**原始目标**：修复禅道 bug 7312「删除成功后同一楼幢无法再次选择/选了不落地」，前后端一起改，真机验证后回写禅道。用户最高优先指令「本地启动 gateway」已由 hop23 完成。

**第 4 节未完成项（非空，3 项 → 本跳继续）**：
1. **【P0 头号待办】链路收敛 + 定性**：网关已起（PID 25652，勿 kill），但 nginx `/api/v3.0/` 仍指向远程未修复实例（192.168.10.10:8080）。需把流量收敛到本地网关 `127.0.0.1:8080`（剥 `/api` 保留 `/v3.0`），agent-browser 实测登录不 405，再用弹窗报文定性 `total=0`。
2. **【P1】禅道回写**：验证门通过后回写 bug 7312 comment（附图，新禅道连接）。
3. **【P1】提交闭环**：后端 mapper xml → 前端 AppropriateTable.vue → 父仓 gitlink（子模块先、父仓后）。

**冲突说明**：文档与当前上下文无实质冲突。需注意文档明确「网关已启动、勿重复启动或 kill」，与通用规则无矛盾。

现在按新会话第 1 步核实事实（只读窄查）：确认网关/本地后端进程存活、nginx 配置现状，再动手收敛。

<!-- MEMORY_FIELDS
{
  "event_name": "verification_gate_required",
  "goal": "Require real verification",
  "summary": "On 2026-12-09, the user rejected code-level verification with an untested note as sufficient for bug7312 and required real browser verification, screenshot plus user confirmation before submission, push, or ZenTao writeback; if local data were absent, the user had to be told first and \"fixed\" must not be written back without instruction, while after verification commit, push, and writeback could proceed by default unless explicitly deferred.",
  "ranges": "6-15,28",
  "source_extraction_id": "e1f17110175340588f294cb12badf2ff",
  "version": 1,
  "memory_type": "events"
}
-->