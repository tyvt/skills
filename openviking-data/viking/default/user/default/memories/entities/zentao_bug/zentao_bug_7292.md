# ZenTao Bug 7292
禅道 7292 是苏州住房防汛 C 端移动查询 H5 提交后错误跳转到「选择子系统」的缺陷，2026-12-05 完成根因确认、修复、验证、提交推送与禅道回写，链路终止。

## 问题与根因
- 现象：门户 H5 登录后提交检查跳到「选择子系统」而非停留工作台；从手持 B 端进入应回手持 B 端，从当前项目 tab 进入应正常回 tab 页。
- 根因：`src/utils/request.ts:151` 的 `peekUrlReturnUrl()` 只做 `zhishusz.com`/`zhi.com` 域名白名单校验、不判来源；门户 H5 跳转 URL 在 outer search 携带登录回跳用 `returnUrl`，被误当成提交后跳转地址。
- 相关缺陷：bug7216 引入 returnUrl 回跳工作台修复但未做来源门槛；手持 B 端携带 `from=handheld` 是唯一合法来源。

## 修复方案与实施
- 修复：`peekUrlReturnUrl()` 增加来源门槛——`from` 与 `returnUrl` 须在同一 query 容器（search 或 hash）且 `from=handheld` 才消费 `returnUrl`；门户 H5 / 当前项目 tab 返回 null，走 `navigateBack`/`redirectTo('/pages/workbench/index')` 回工作台。
- 范围：仅改 C 端本仓 `src/utils/request.ts` 与 `tests/request.test.ts` 两个文件；不动手持端仓、不动 `closeAfterSubmit()` 兜底逻辑。
- 验证：`tests/request.test.ts` 新增 6 类回归用例，该文件 19 项（13 原 + 6 新）通过、全量 140/140 通过，两文件 `node --check` exit 0。
- 计划审核 PASS 88/100（0 P0，3 轮），用户已确认实施。

## 验证门与确认
- `build:h5` exit 0，产物含新守卫 `if("handheld"!==t.get("from"))continue`；浏览器 eval `consumedByGuard:false`，未跳选择子系统。
- 门户式 `returnUrl`（无 `from=handheld`）实机进入后停留汛前检查填报页 `#/pages/inspection/index?kind=pre`，未跳 `#/pages/systems/index`。
- 带时间戳截图 `bug7292-verify-20261205-102250.png`（1256×652 PNG）已自检、入会话并经用户确认通过；此前完整提交流程实机复现受登录阻挡（需验证码+短信），本次以直达填报页 URL 完成验证。

## 提交回写与收尾
- 禅道元数据：bug 7292 active，assignedTo=tiany、openedBy=lichandan、product=36/project=141/execution=142；仓库解析约定 resolved/fixed/trunk、resolvedBy=tiany。
- 代码：dev 分支提交 `32ab4a5` 已推送 origin（src/utils/request.ts、tests/request.test.ts）。
- 禅道回写：状态 resolved/fixed/trunk、resolvedBy=tiany、指派回创建人 lichandan；comment 含根因/修复/验证/提交号，附图 fileID=25902 挂到 bug 7292（action 105589），经 SQL 事务执行并验证提交。
- 收尾：浏览器 job 已关，`$env:TEMP\zentao-7292\` 已删并复核，git status 干净；链路起点 hop1 硬交接文档 `D:/plan/苏住房防汛C端/HANDOFF-CHAIN-bug7292-returnurl-source-gate-hop1-20261205-1020.md`，本跳 hop2 完成 4 项待办后终止，不排下一跳。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7292",
  "source_extraction_id": "81c5fae2a30649fab80b7126c043dd2d",
  "version": 2,
  "memory_type": "entities"
}
-->