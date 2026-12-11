# 禅道 Bug 7008
禅道 Bug 7008 记录了汛后检查整改复盘五项必填校验在提交与保存路径上的修复、验证、回写与交接。

## 审计与元数据
- audit_status: valid；last_checked: 2026-11-29T00:17:48+08:00；verdict_note: 苏住房G flood/inspection/detail.vue 与 docs/flood/common-errors.md 命中 validatePostExtraForm，防汛C端亦有对应校验，五项必填修复属实。
- 元数据：openedBy=lichandan，product=79，project=141，execution=142；第一轮 chain_id=bug7008-pc-postcheck-required（hop2/max10，已终止），commits e7b9eb0 与 0f429f4。
- 第一轮提交必填校验修复（称“汛后检查整改复盘五项提交必填校验修复”）于 2026-11-26 完成，含 comment + 两张图片回写、产物清理、status=resolved/fixed、链路终止；按“文档为准”解决 11:30 tiany 已 resolve 的 H5 round 但 zt_action 无 comment 的冲突并补回 PC 端修复；用户经 verify_gate2 确认，按“禅道任务免二次问”未二次询问。
- 上传验证图 fileID：toast 24640（134KB）、edit-state 24641（230KB）；事务 session=mcp-session-c2f7b563-83a0-4386-8e84-26b71b7d840d 中 UPDATE assignedTo=lichandan，INSERT zt_action（两张内嵌图，files=24640,24641）影响 1 行，attach 影响 2 行；复核 resolvedDate=17:13:55、latest action 100538；COMMIT 且 session 关闭。
- 第一轮 dry-run 确认 17 个文件全部匹配 `$TEMP/bug7008-*`、无嵌套目录，删除后 0 残留；P1 非阻断边界（status value 0 / upload failure / duplicate submit）未做。

## 第二轮保存校验修复
- 2026-11-26 17:39 lichandan 重新激活 bug（tiany 之前已 resolve 两次）：PC “Save” 在整改字段留空时仍成功。
- 根因：`validatePostExtraForm` 只挂到 `beforeSubmit`；“Save” 走 `handleSave → saveFloodRecord(..., {allowBlankItems:true})`，只运行 `validateFloodForms` + `validateFloodPayload`，从不调用 `validatePostExtraForm`，所以空字段可保存。
- 复现（test 8167）：记录 XHJC20261126000006（待提交，17:37 空值保存），formMode=edit/inspectionStage=4，四个整改字段留空后点 “Save” 成功跳到列表 `?type=back` 且无拦截，并已截图。
- 修复：`validatePostExtraForm()` 从仅 `beforeSubmit` 扩展到也挂 `handleSave`，覆盖五项字段；plan_review 两轮 88→94、0 P0，用户确认实现；sessionId=session-849090a5-da83-4408-a97d-2bcd1dba5089；`detail.vue` 在 handleSave 的 saveFloodRecord 前新增 hook 并更新注释（删除旧“草稿保存不受影响”表述），ledger E37 已更新。
- 校验：单文件 ESLint exit 0；baseline build exit 0（gitHash 5c5afbafe = 改动前 HEAD，watchdog 报 STALL）；post-change build exit 0，dist buildTime 2026/11/26 17:58:31；site 8167 root 指向本项目 dist，nginx 直接读新文件。

## 验证与证据
- 校验顺序（detail.vue:1100-1104）：整改措施 → 整改期限 → 整改状态 → 整改负责人 → 现场照片；五项全空命中“请输入整改措施”并停留表单，填整改措施后命中“请选择整改期限”，五项填全后成功保存并跳到 `?type=back`。
- 汛前/汛中未触发（`if (!this.isPost) return ''`，:1098；未点检，依赖代码守卫 + 汛后三场景）。
- 三张证据图位于 `$env:TEMP/zentao-7008/`：v1-empty-after-20261126-181853.png、v2b-deadline-20261126-182113.png、v3-full-save-20261126-182424.png；自检非空/内容正确/存在/内嵌；hop2 用 analyze_image 复核 v1/v3、用 read_image 复核 v2b；hop4 再确认三张仍存在且非空。
- 验证门确认请求多次中断（等待约 9335s 后中止、约 35 分钟中止、hop4 约 3.8 小时中止），直到 hop5 用户最终确认。
- 设计问答：曾问“能否使用表单内置校验？”——答复是可以但代价高：内置规则只覆盖 eventId/checkDate/complexId（detail.vue:464-468）；五个整改字段位于无 prop 的自定义网格 .result-table__row（:154-179），规则触达不到；handleSave（:1067-1076）经 saveFloodRecord 且无 `form.validate()`（bug 原因）；内置校验要改三处（给五个 el-form-item 加 prop、加 5 条规则、在 handleSave 调 validate()），比 14 行 guard 更大且不一致于 H5；当前 validatePostExtraForm（:1097-1109）是最小改动，已在 handoff 第 8 节冻结，无需再研究。

## 回写收尾与交接
- hop5 用户确认验证门；按“禅道任务免二次问”授权 commit+push+writeback 且无二次询问。
- 子模块：behind=2，incoming commit 触及 detail.vue 约 877（openEventDialog），与 1065-1093 的改动无重叠；stash → pull --rebase → restore，快进到 origin 1eb8aa61f（ahead=0）；guard 完整（detail.vue:1070-1071），ESLint exit 0；version.json 未提交（禁止），未重建（builds 已在 hop1 通过）；commit `e63530047` 仅含 detail.vue + common-errors.md，已推送并远端核对 e63530047；无关脏文件 ScreenHeader.vue、particles.js、env/.env、_review.json 未触碰。
- 父仓库：behind=1，incoming commit 把 gitlink 更新到 1eb8aa61f，而 worktree 位于其后代 e63530047；stash → rebase → restore → 将 gitlink stage 到 e63530047；父仓 commit `e1026c6` 已创建并推送；两端用 `git ls-remote` 核验。
- 禅道回写：bug status=active；已上传图片。清理：无后台任务，dry-run 核验路径，截图目录与 `.task-state/` 仅在图片进入 session 并落入 ZenTao 后删除；chain bug7008-pc-save-required 已终止，无待办、无 next hop。
- 交接链：hop1 文档 HANDOFF-CHAIN-...hop1-20261126-1812.md；hop2 ...hop2-20261126-1901.md（schedule-e66b1715-caa1-439b-baf1-9e5cc0c1504d，19:01:52 投递）；hop3 ...hop3-20261126-2233.md（计划 hop4 于 22:34:23 new_once；hop3 等效成本超 1.00M，约 186k 触发硬交接）；hop4（hop=4/10）读完 9 节、复核三图、未重做任何事项（未重跑 ZenTao read/根因/计划评审/代码改动/ESLint/两次构建/复现/修复后验证），第 4 节 todos 非空，hop=4<10，成本上限触发，无后台任务交给 hop5；hop5 文档 `D:\plan\苏住房G\HANDOFF-CHAIN-bug7008-pc-save-required-hop5-20261127-0437.md`（9 节，hop=5/10），schedule-1bee46f5-7b1d-4785-a5d8-a8ca6cc3b90e DTSTART 2026-11-27 04:38:12（+15s），target=new_once，session-c2471b74-45f5-4037-a296-d0897d5ae1ef。
- 工具/浏览器注意：工具集没有 session 排序/置顶能力，P0 “new session pinned” 无法程序化验证/重排（只确认 new_once 已调度且首次投递时创建了新 session）；浏览器怪癖：session 名 `bug7008-e91695ee90b8`，反复 job_kill 会杀掉 daemon 导致页面丢失，需要 daemon keep-alive，snapshot 容易挂起。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7008",
  "source_extraction_id": "98657e9109244e469a3840a8e0366470",
  "version": 8,
  "memory_type": "entities"
}
-->