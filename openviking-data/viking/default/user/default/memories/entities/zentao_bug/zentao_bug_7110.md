# 禅道 Bug 7110
禅道缺陷 7110「工作台常用功能链接全部跳转首页」：2026-11-30 完成根因定位、C端修复、8150 实机验证通过并推送提交 ecd9cdc；禅道回写待 hop3 接续。

## 问题与根因修复
- 提单 http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7110；工作台常用功能（巡查填报/隐患上报/物业自查/汛中巡检等）全跳首页；期望物业自查 → `/pages/project-check/records/index?checkType=1`；禅道截图 fileID 25048/25050/25051。
- 手持端 `h5RouteMap` 深链正确；`H5_BASE` 指向 C端 `unlimited.c.h5.query...` 网关，路由为 G端页面，期望截图域名 `g.shiqu.suzhou.test.zhi.com`。
- 根因：C端 `苏住房防汛C端/src/App.vue` 的 `onLaunch` 鉴权成功后无条件 `reLaunch('/pages/home/index')` 丢弃深链；该 reLaunch 自 11-12/13 存在，早于手持端深链（11-26），token 参数（11-27）触发，手持端不改。
- 修复：`App.vue` 新增 `pendingDeepLink` 在剥离 token 前缓存 hash 路由，两处鉴权成功分支回该路由（无深链仍回首页）；+22/-2 行。计划 PASS 86/100、用户确认、approved_sha256 回填；`npm run build:h5` 通过（仅 Sass 告警）。

## 环境纠错与实机验证
- 8185 是苏住房C端（root `D:/repository/苏住房C/zhi2-mobile-shimin/dist`，bundle `index-867d6f93.js`，build 2026-11-26 commit e5878850「现场拍照水印 禅道#2920」），另一项目；上一跳在此验证必然空白。修复在 8150 防汛C端（root 含 `index-Ba19-7vQ.js`，命中修复特征3处，目标页 `pages/project-check/records/index` 存在）。
- 不同端口 localStorage 不共享；8185 登录账号 `15190562801` 的 JWT（同网关）用于构造 8150 深链 `http://localhost:8150/#/pages/project-check/records/index?checkType=1&from=handheld&token=<JWT>`。
- reload 后验证通过：落地 `project-check/records/index?checkType=1&from=handheld`（未跳首页）、title「物业自查」、JWT 写入 sessionStorage `flood-token-v1`、真实数据（检查记录20条、路南苑/春馨园/和泰家园、物业服务企业、整改通知书编号）。
- 第二类入口 `inspection` 通过：落地 `inspection/index?kind=mid`、title「汛中巡检」、完整填报表单；入口共两类 `project-check/records` 与 `inspection/index`/`history/index`，均正确落地不跳首页。
- 全页截图 `C:/Users/Administrator/AppData/Local/Temp/zentao-7110/verify-7110-handheld-deeplink-20261130-161000.png`（1256×3012、190KB）自检有效；用户弹窗确认验证通过。旧空白根因确认为环境用错（8185 苏住房C端），非修复无效。

## 交付与禅道回写
- C端仓库 dev 分支，仅 App.vue（+22/-2）无其他脏文件；本仓无 eslint/lint 脚本；提交 `ecd9cdc` 已推送 origin/dev，`ls-remote` 确认远端一致；独立仓库非子模块，无需父仓 gitlink。用户已确认且禅道任务免二次问，直接进入提交推送与回写。
- 回写走 DBX 事务：新禅道连接 `4027e274-...`；bug 7110 当前 active/assignedTo=tiany，目标 resolvedBy=tiany、assignedTo=lichandan；zt_action 无历史 comment。
- 截图经 `zentao_upload.py` 上传得 fileID `25063`；`zentao-resolve.mjs` 生成回写模板（comment HTML 含 `<img src="{fileID.png}">`、files 列、zt_file 挂载），comment.html（根因+修复+验证+ecd9cdc）已写临时文件。

## 交接历程与遗留
- hop1：agent-browser CLI 静默无输出/不落截图，判定不可用；用户选「先修浏览器工具再验证」；改用 MCP 工具传输后恢复。hop1 曾因 `flood-token-v1` 为空早退误判为验证失败（停在路由非空并非证据）。
- hop1 交接 `schedule-2fbfeeac`，2026-11-30 15:40:21 +08:00，new_once，文档 `D:/plan/物业手持B端/HANDOFF-CHAIN-禅道7110工作台填报跳转首页修复-hop1-20261130-1539.md`（全文6节，按第61–64行接续，无第9节）；hop2 交接 `schedule-5a143d05…`，DTSTART 15:52:23 +08:00，文档 `D:/plan/物业手持B端/HANDOFF-CHAIN-禅道7110工作台填报跳转首页修复-hop2-20261130-1550.md`。
- P0 硬交接：等效成本 1.00M（mid/上限10跳；文档上限10与会话「链路不设最大跳数、任务未完成不得停止」规则冲突，以文档为准）hop2→hop3；文档 `D:/plan/物业手持B端/HANDOFF-CHAIN-禅道7110工作台填报跳转首页修复-hop3-20261130-1602.md`（9节，第4节3项未完成、第5节 chain 元信息）。
- 下一跳 `schedule-c5dc9b85…`、session `session-d96c4a24…`、DTSTART 2026-11-30 16:02:55 +08:00、new_once、15秒后投递。
- hop3 遗留：仅禅道7110 DBX 事务回写（resolved/fixed + comment 挂图 fileID 25063）+ 过程产物清理。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7110",
  "source_extraction_id": "0c4b5d14ffce4cb8958b5e0569e1696d",
  "version": 3,
  "memory_type": "entities"
}
-->