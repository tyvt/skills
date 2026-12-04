# 禅道缺陷 7186 业主决策明细勾选列修复
无锡锡山V2 zhi2-web-admin（前端子模块 zhi2-web-admin-h5）的禅道缺陷 7186：备案单进入「业主决策明细」时无勾选列、无法线下投票；代码已修复推送且用户确认验证通过，禅道回写已于 2026-12-03 通过 DBX 事务完成。

## 问题与根因
- 缺陷链接 `http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7186`；项目无锡锡山V2 / zhi2-web-admin。
- 现象：备案单（bizState=2）进入「业主决策明细」（UI 名，组件名「决策明细」）无勾选框，无法点「投票」做线下录入。
- 根因：提交 f2254804b 把勾选列限制为仅 bizState=='0' 时渲染。

## 修复与构建
- 仅改 `zhi2-web-admin/src/views/autonomy/election/components/decision/DecisionDetailTable.vue`（约 14、74-80 行）。
- 对齐业主表决 DecisionRangeTable.vue：`showVoteSelection` = bizState==0 或（bizState==2 且 decisionState==2）。
- `npm run build` 通过；构建产物 `assets/DecisionDetailTable-*.js` 含 `showVoteSelection`，本地 8193 nginx 返回 200。
- 计划 `D:/plan/无锡锡山V2/bug7186-owner-election-checkbox-f186ea73.md` 已审核并人工确认。
- 工作区另有 form.js/version.json/report.html 脏文件；提交时仅暂存该 Vue 一处。

## 验证与提交
- 本地 127.0.0.1:8193 登录验证码+蒙层阻断自动化登录；dev 域名 agent-browser 被 ERR_BLOCKED_BY_CLIENT 拦截。
- 用户已确认验证通过：锡山 dev/UAT 打开 `#/autonomy/ywhgl/ownerElection/vote/2128083461511606272?formMode=view`→「业主决策明细」，备案且选举中出现勾选列并可点「投票」。
- 子模块 fb1c23596 已 push 到 develop/v2.6.2-xishan；父仓 0912805 更新子模块指针已 push。

## 回写与收尾
- 2026-12-03 按交接文档第 9 节接续执行 DBX 事务回写：窄路径定位 `zentao-resolve` 输出、bash 生成 SQL 并查询 bug 7186 当前状态与 openedBy/product/project/execution；`zt_bug` 置 status=resolved、resolution=fixed、resolvedBy=tiany、assignedTo=zszhangguojian。
- `zt_action` id=104149：action=resolved、files=25475；附件 `zt_file` 25475 已挂 bug 7186；事务已 commit 并 close_session，链路结束。
- 交接文档 `D:/plan/无锡锡山V2/HANDOFF-CHAIN-bug7186-owner-election-checkbox-hop1-20261203-0850.md` 已排程 new_once（约 08:50:15）；回写命令 `node C:/Users/Administrator/.dsh/skills/zentao-analyzer/zentao-resolve.mjs 7186 --comment-file ../zentao7186-comment.html --attach 25475:png`。
- 已删临时文件 `verify-7186-*.png`、`zentao7186-comment.html`、`cap-20261203-084333.png`；未批量删全局 `cap-*`，避免误伤其他工单。
- 无残留后台 job。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7186",
  "source_extraction_id": "4d55f424501b44a7a63580c49146ba33",
  "version": 2,
  "memory_type": "entities"
}
-->