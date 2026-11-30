# 禅道缺陷7120退出登录返回门户
禅道7120「退出登录返回门户」修复已完成前端实机验证、用户确认、提交推送、禅道 resolved 附图回写与产物清零，链路因任务完成而终止。

## 问题与根因
- 禅道7120「退出登录返回门户」需验证两条分支：直接登录退出跳本地登录页、ticket 来源退出跳门户地址；chain_id=禅道7120退出登录返回门户，hop2/10。
- `redirectAfterLogout()` 只消费 localStorage 的 `portal-return-url` key：有值跳门户、无值跳本地登录页；`profile/index.vue:279-282` catch 分支即使 `signOut()` 失败也会调用它。
- 不重跑禅道取证/截图取证/根因定位/计划审批/4文件代码改动/build/node --check（均已完成）。

## 实机验证
- 本地 8182 + agent-browser：patch pinia 登录态绕过 401，network mock `**/api/v2.0/**` 返回 200，logout 接口实调返回 200。
- 分支A 直接登录退出 → 跳本地登录页 `#/`，portal key 已清除。
- 分支B ticket 来源退出 → 整页跳 `http://127.0.0.1:8182/portal-return-test?from=zhi2-web-admin&src=portal#/`，`portal-return-url` 读后即删为 null。
- 截图带验证结论横幅（仅页面 DOM，未改仓库）：`C:/Users/Administrator/AppData/Local/Temp/zentao-7120/branchA-local-20261130-173125.png`、`branchB-portal-20261130-173110.png`；已自检有效并经用户确认。

## 提交与回写
- `main-suzhufang` 提交 `ea6c0be` 已推送、远程 SHA 一致，推送前 ahead=0/behind=0；eslint exit 0、改动后 build exit 0（hop1 基线 17:18:30）；独立仓无父仓/子模块。
- 改动 4 文件：`src/utils/ticketAuth.js`、`src/pages/login/index.vue`、`src/store/user.js`、`src/pages/profile/index.vue`。
- 禅道7120回写 resolved/fixed：resolvedBy=tiany、assignedTo=lichandan（=openedBy）、product=36、project=141、execution=142。
- 验证图上传 fileID：分支B=25087、分支A=25088，内嵌 comment 并挂 bug/7120；DBX「新禅道」连接、8步事务已提交。
- 完成判定四项全达成（验证门+用户确认、提交推送、禅道回写附图、产物清零），链路终止不排下一跳。

## 清理与收尾
- 已删 `.task-state/`、`$env:TEMP\zentao-7120\`，关闭浏览器 session `bug7120-6dc9db39ac91`。
- 残留 `bun.lock`（hop1 遗留、非本任务产物、不在清零清单）未删，待用户决定是否清理。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "禅道缺陷",
  "name": "zentao_bug_7120",
  "source_extraction_id": "c2200d7c114f4e48bb152e3df4b90cc2",
  "version": 1,
  "memory_type": "entities"
}
-->