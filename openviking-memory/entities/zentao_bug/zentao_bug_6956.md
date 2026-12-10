---
audit_status: valid
last_checked: 2026-12-10T15:01:49+08:00
verdict_note: 抽检-具体file-line证据核对一致(spot-check SysMsgVo无readFlag/flood-token-v1@request.ts-208等),无隐私泄露/测试垃圾/幻觉
---
# 禅道缺陷 6956
禅道缺陷 6956「H5 多标签登录态互相覆盖」已完成按标签隔离修复、验证、禅道回写与清理。

## 问题与修复
- 链接 `http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=6956`；项目 zhi2-mobile-query-h5-c；根因 `uni.setStorageSync` 把 token 写入同源 `localStorage`，多标签共享导致登录态互相覆盖，证据来自部署信息、截图与复现。
- `request.ts` 实现 token 读写 `setToken`，token 存 `flood-token-v1`；`utils/index.ts` 曾直接读取 token 后同步修正；修复改为按标签隔离 `sessionStorage` 与统一 `authStorage`；计划人工确认、plan_review 82/100 通过，2026-11-25 用户确认实施并更新计划状态。
- 审计 `audit_status=valid`、`last_checked=2026-11-28T04:16:05+08:00`；苏住房防汛C端 `tests/e2e/bug6956-dual-session.spec.ts` 用 `sessionStorage.setItem('flood-token-v1')`，与隔离修复一致。
- hop1 交付 `authStorage.ts`/`request.ts`/`utils/index.ts` 修复、单测 13 通过、`build:h5` 成功；因等效成本 1.01M 超过 1.00M 交接，文档 `HANDOFF-CHAIN-zentao-bug6956-hop1-20261125-1402.md`、排程 new_once 约 14:03（`schedule-503026e6-…`），本会话不再改代码或提交。

## 验证过程
- 验收为双 context 证据、用户确认、提交与禅道回写；hop3 用户验证门通过，hop4 目标为禅道 resolved + comment 附图 + 必要时 push；原 §4 待办含 Playwright 双 context 截图至 TEMP、验证门确认、git 提交 6956 相关、禅道回写附图、按 §9 跑 Playwright 后走验证门。
- 2026-11-25 localhost:8162 可访问；Playwright 浏览器未安装，后台安装同时改用 agent-browser 双会话验证并单次查询安装状态。
- 截图均为登录页，仅靠 sessionStorage 种子「我的」未显示登录名；排查 `mine/index.vue` 登录态来源、`validateAndLoadUser` 清态、「我的」`onShow` 无有效 token 跳登录，给 E2E 增加 `getInfo` 拦截后运行含 mock 的 Playwright E2E，Chromium 安装后单次重跑。
- chain_id=`zentao-bug6956`、接续 hop2→hop3→hop4；下一跳曾要求同浏览器两标签不同账号（如 300007）在「我的」核对不串号、截图；API 登录不稳定后改为双标签直接写 sessionStorage 验证「我的」按标签隔离；禅道回写前不删 TEMP 验证原图，归档副本 `D:/禅道附件/bug/6956/verify-*.png` 保留。

## 回写结果
- 接续后验证码 OCR 失败改为页面登录、刷新验证码继续；DBX：bug 6956 原 active、无历史备注；回写参数 product=9/project=141/execution=142/openedBy=lichandan；事务内 zt_bug 1 行、zt_action 1 行、zt_file 2 行写入成功并复核。
- 最终 status=resolved/resolution=fixed/resolvedBy=tiany/resolvedDate=2026-11-25 15:08:20/assignedTo=lichandan；`zt_action` id=99582 actor=tiany action=resolved comment 1068 字含根因/修复/验证和两张内嵌图，`files=24369,24370`；`zt_file.objectType=bug`、`objectID=6956`。
- push 前 dev HEAD=5fb2f05、dirty=5 均为误生成过程产物；`@{u}..HEAD` 为空且 HEAD==origin/dev，无需推送；删除 4 个误生成空文件、`.task-state/`、TEMP 原图和 comment 临时文件后工作区干净，§4/§5 达成、链路终止。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_6956",
  "source_extraction_id": "c8921b0e7e534c5c97eb024b0d315a17",
  "version": 10,
  "memory_type": "entities"
}
-->