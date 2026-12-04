# ZenTao 7209 业主账户开户明细分页滚动
ZenTao 7209 是 zhi2-web-admin（苏住房G / 姑苏维修资金）的 codeerror 缺陷，处理人 tiany，2026-12-03 完成代码修复、提交推送、禅道回写与清理，链路终止。

## 缺陷与复现
- 链接 http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7209；类型 codeerror，环境为姑苏 test 环境。
- 页面：业主账户开户详情 → 新增开户明细弹窗「列表视图」tab，截图 URL `#/maintenance/account/openacc/homeowner/62?formMode=view`。
- 症状：列表设为每页 10 行，但滚动只能到达 8 行，第 9-10 行被分页栏遮挡、无可达滚动条。
- `zt_action` 无后端改动评论。

## 根因与修复
- 组件 `zhi2-web-admin/src/views/maintenance/accountOpen/owner/components/ScopeSelectDialog.vue`（L17-25 表格包裹与分页、L343-366 ResizeObserver、L754-760/870-873 CSS）。
- 根因：弹窗向 `zs-table` 传 `:container-height="containerHeight"`，但 `zs-table.vue`（props L44-97）未声明 `containerHeight`/`height` prop，该 attr 透传到 `el-table` 被忽略；表格高度由 `getBaseTableHeight()` 取 10 行，而 `.scope-select-table-wrap`（`flex:1; overflow:hidden`）只显示约 8 行，导致第 9-10 行被裁剪。机制来自迁移提交 `e0015f8a6`（2026-11-25）。
- 修复：`zs-table.vue:44` 新增 `containerHeight` prop，`:181` 的 `effectiveTableHeight` 优先采用；共 4 个调用方均传数字高度（两个派单弹窗本就期望 `container-height` 生效），默认值 0 不影响其它点。
- 计划评审 PASS 78/100、0 个 P0；用户 2026-12-03 确认实施，按确认不补单测；`npm test` EXIT=0。

## 验证与收尾（2026-12-03 hop2）
- hop1 姑苏 test 浏览器复现曾被 `ERR_BLOCKED_BY_CLIENT` 拦截且无登录态；hop2 前端实机验证用户已确认通过（第 9/10 行在内 10 行全显）。构建/测试沿用 hop1 基线未重跑（见上 `npm test` EXIT=0），version.json gitHash 与 HEAD 已核对一致；lint 未执行（eslint 未安装，vite build 已覆盖）。
- 子模块 commit `86b82df2a` 推送 `develop/v2.6.2-suzhufang-maintain`；父仓在 `develop/v2.6.2-suzhufang-story1558` 分支提交 `7fd1d7b7`（仅更新 gitlink 指向 86b82df2a），两端 ls-remote 一致（父仓 7fd1d7b7 / 子模块远端 86b82df2a / gitlink 86b82df2a）。
- 禅道 7209 事务回写并复核通过：status=resolved / resolution=fixed / resolvedBy=tiany / assignedTo 还原 openedBy(zszhangguojian)；product=17 / project=259 / execution=260；验证图 fileID=25563 已上传、内嵌 comment 并挂到 bug；UPDATE zt_bug（1 行）+ INSERT zt_action + 附件挂载，事务已 commit。
- 清理：12 个 `$env:TEMP` 临时产物清零、浏览器 session 关闭、无残留后台 job。交接文档 `D:/plan/苏住房G/HANDOFF-CHAIN-bug7209-openacc-scroll-hop1-20261203-1329.md`（9 节，chain_id=bug7209-openacc-scroll），本会话 hop2/10。
- 待定项：无，链路终止不排程。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7209",
  "source_extraction_id": "d87e7e5ee9b74b35b3b9cb529b7ced30",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->