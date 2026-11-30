# ZenTao Bug 7097
禅道缺陷 7097 是苏住房智慧物业管理平台「安全台账」详情页样式与交互修复任务（chain `bug7097-electrocar-style`）；截至 2026-11-30 hop3，代码修复、构建、实机验证、用户确认、提交推送均完成，仅禅道回写与产物清理待下一跳。

## 需求与根因
- 禅道链接 `http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7097`；DBX 连接「新禅道」，无评论，steps 长 2030 字符分 5 段读取。
- 页面路径安全管理 → 安全台账；UAT 站点「UAT-苏住房智慧物业管理平台」，部署面板 project key `suzhufang-g`。
- 共 5 项样式/交互需求：列数 2→3、remark 占满、tooltip、应急显隐必填；7 张附件截图缓存至 `D:\禅道附件\bug\7097\`。
- 基本信息原为 2 列（md=12）改 3 列；remark 文本框在约 1181px 块中仅约 367px。
- 代码定位 `flood` 模块 `src/views/flood/electrocar/detail.vue`；子模块已有改动 `ScreenHeader.vue`、`particles.js`、`_review.json` 必须保留。
- remark 宽度根因：部署 DOM `el-col-sm-12 md-12`、源码 `:span="24"`，说明线上 dist 过期。
- 实机复现坑：算术验证码答错会清空、登录按钮被页脚遮挡需 JS 点击、产品导览遮罩用「关闭」消除，复现图 `bug7097-repro.png`；registry `frontend_url` 可能过期需另探端口，两站点均在线。

## 计划与验证
- 计划 `D:\plan\苏住房G\6a2d6649ef14.md`，复审 88 分、0 个 P0 阻塞，用户已确认；frontmatter 回填 `approved_sha256`、`status: approved`、`human_confirmed: true`，plan gate 放行。
- 代码修复（`detail.vue:260` 备注 el-col 加 `:xs/:sm/:md/:lg/:xl=24`、scoped CSS @936-939 保留）在 hop3 前完成；eslint、`npm test` 构建、编译产物、8165 服务对齐、5 点实机 DOM 验证（3 列、技防、tooltip、备注占满 944px、应急显隐）全部通过。
- hop3 重新登录：算术验证码「7-5=?」=2，首次答错清空，刷新后用 `eval` JS `button.click()` 登录成功。
- 用户先驳回旧图「截图不全，要滚动全屏截图」；用 `agent-browser set viewport 1500 2200`（`.app-main` 原 scrollHeight 1776/clientHeight 423）产出 3 张整页长图并自检、内嵌确认：`add-full-20261130-133531.png`、`view-full-20261130-133622.png`、`edit-full-20261130-133644.png`（`C:\Users\Administrator\AppData\Local\Temp\zentao-7097\`）。
- 用户提出技防/应急分区标签应左右排列；实测表单为 `el-form--label-top`、`detail.vue:987` CSS 注释写明「每格 label 在上、值在下」，且已批准计划 5 点不含此项，属计划外新需求；下载禅道设计稿 24974（技防）、24982（应急）等核对均明确上下排列，与现状一致，用户 2026-11-30 确认「以设计稿为准、维持上下排列」，未改布局。
- `common-errors.md` E39 验证状态由「待执行」改为「已通过」（line 654）。

## 提交与回写
- git credential helper `manager` 缺失（仅 `wincred`），用 `-c credential.helper=wincred` 覆盖；远端 SHA `a205ac62` 与本地 HEAD 一致，0/0 免 rebase（子模块曾被他人推进到 `5e3144cc1447`，含 bug7099/bug7100，与本文件无重叠）。
- 子模块提交 `d13839259`、父仓仅提交 gitlink `7ec781f`，分别推送并 ls-remote 核对；父仓 `env/.env` 为他人脏文件未提交。
- 禅道回写：3 图上传得 fileID add=25023/edit=25024/view=25025；事务已 `UPDATE zt_bug`→resolved（assignedTo=openedBy=lichandan），INSERT `zt_action` 因 shell 中文编码损坏受阻；成本触顶 1.02M 触发硬交接，事务完整回滚（bug7097 恢复 active/tiany，DB 干净无半成品）。

## 交接与待办
- 2026-11-30 因 P0 成本触顶（阈值 1.00M）按 session-handoff 交接停手；hop1 触顶 1.10M、hop4 触顶 1.02M。hop4 交接文档 `D:\plan\苏住房G\HANDOFF-CHAIN-bug7097-electrocar-style-hop4-20261130-1353.md`（9 节），下一跳 13:53:49 投递、新会话；hop1 文档 `D:\plan\苏住房G\HANDOFF-CHAIN-bug7097-electrocar-style-hop1-20261130-1146.md`（9 节，含 chain_id/hop/maxHops、未完成清单、文件锚点、验证状态、已知坑），由 `schedule-1826cb3d-...` 2026-11-30 11:47:26 触发，target=new_once、prompt 四项。
- 唯一实质待办：禅道 resolved/fixed 附图回写（复用 fileID 25023/25024/25025）+ 清理临时产物与残留后台任务；hop3 未重跑已通过的代码/构建/验证。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7097",
  "source_extraction_id": "1158a820494f4687a3919474f0ffe370",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->