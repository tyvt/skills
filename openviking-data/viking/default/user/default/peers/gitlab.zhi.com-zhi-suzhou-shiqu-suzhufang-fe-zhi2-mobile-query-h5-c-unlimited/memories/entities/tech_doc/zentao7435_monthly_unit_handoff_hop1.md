# HANDOFF-CHAIN-zentao7435-monthly-unit-hop1-20261210-0840（实体记录）
记录禅道 7435 月报单位修复 hop1 交接状态，写于 2026-12-10，文档为权威且未完成项非空。

## 位置与链路
- 路径：`D:/plan/苏住房防汛C端/HANDOFF-CHAIN-zentao7435-monthly-unit-hop1-20261210-0840.md`；chain_id=`zentao7435-monthly-unit`，hop=1，maxHops=10；完成判定=三页实机截图带单位+用户确认+代码提交推送+禅道 comment 附图回写+过程产物清零。
- 交接原因：会话累计等效成本 1.01M 越过自动交接档位 1.00M（档位 mid，上限 10 跳），触发 P0 硬交接；交接发生在两个后台验证任务完成后的步骤边界，无 build/test 进行中；若自己触顶按 hop=2 交接，hop≥10 或未完成项清空则链路终止、不排程。
- 新会话第一步：先读本文件第5节 chain 元信息并确认第4节未完成项非空→继续接续；回报接到的目标与待办，不重跑已完成项。

## 目标与验收
- 用户原话链接：`http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7435`；禅道 7435 标题：`【苏住房】管理端APP：物业管理信息月报表检查项缺少单位`；步骤：物业管理信息月报表统计详情和详情检查项二级标题、三级标题均缺少单位。
- 验收口径：详情/统计详情/填报三页检查项标题显示单位（住宅(个)、获批金额(万元)、支付率(%) 等，对齐 G 端）；不改接口与提交载荷；`unitName` 缺省返回原名（对齐 G 端与 e2e mock），不改 `itemKey`/接口/校验/提交载荷。
- 部署面板：防汛C端/local `http://localhost:8150/`（registry id=42，status=up）；用户已确认「确认实施（推荐）」，确认通过即默认提交推送+回写禅道，禁止二次问提交方式，若用户明示暂不提交才跳过；无实机截图证据、用户未确认前禁止提交/推送/回写，截图时序为入会话+落禅道后再清理。

## 已完成与锚点
- 禅道取证：DBX 新禅道连接 `4027e274-...`，`zt_bug id=7435` status=active/type=codeerror；`zt_action` 108153-108155 无备注；截图 26533/26535（填报页缺单位）、26537（统计详情缺单位）、26536（G端期望带单位）下载到 `D:/禅道附件/bug/7435/` 并经 `analyze_image` 逐字确认。
- 根因定位：`D:/repository/苏住房G/zhi2-web-admin/src/utils/monthlyReport.js:335-339` G端 `formatItemNameWithUnit` 用 `name(unit)`，`:358-365` 用 `leaf.unitName`；C端 `detail.vue:87/92/97`、`stats.vue:109/115/120`、`form.vue:31/35` 原直接渲染 `itemName` 丢单位。
- 计划：`D:/plan/苏住房防汛C端/session-cc284fee-5e00-46eb-9d74-53a82c5c1710.md`，plan_review verdict=pass 86分，approved_sha256=`c2b4937966183700763c7cd70a178a2c564fa43c365beac156e20a49e2974a89`，approved_version=1，frontmatter status=approved/human_confirmed=true；用户 `ask_user_question` 选「确认实施（推荐）」。
- 代码改动已落盘未提交：新增 `src/utils/monthlyReport.ts:1-9`（`formatItemNameWithUnit`）；`detail.vue:5/:88/:93/:98` 与 `stats.vue:5/:110/:116/:121` import+三处显示改带单位；`form.vue:5/:32/:36` title 与 path 标题改带单位，key 仍 `node.itemKey`、载荷不变。
- 验证：基线 build `.task-state/build-baseline-7435.log` 与改后 build `.task-state/build-after-7435.log` 均 `DONE Build complete. EXIT=0`；`npx playwright test -c playwright.monthly-report.config.ts` → `.task-state/e2e-7435.log` 6 passed / 1 failed（49.2s），唯一失败「入口跳转：住房服务 → 月报列表」(spec.ts:88) 与单位格式化无关。

## 待办、约束与下一步
- P0验证门：按 `cd C:/Users/Administrator/.dsh/skills/captcha-recognizer && node scripts/captcha-login.mjs` 使用账号口令环境变量登录，再用 `agent-browser --session bug7435-4382d7d38d88` 打开 `http://localhost:8150/` 进详情/统计详情/填报，确认标题带单位且数值与请求 payload 不变；截图含 unit 标题、带时间戳落 `TEMP/zentao-7435/`，`analyze_image` 自检后同一条正文 `present` + `![验证证据](<C:/.../Temp/...png>)` 内嵌，弹 `ask_user_question` 待用户确认。
- 用户确认后：提交并推送代码（当前分支 dev，仓库 `D:/repository/苏住房防汛C端`）；回写禅道 7435 comment 内嵌验证图，走新禅道 DBX 连接 `4027e274-...`、老禅道禁写，先上传图拿 fileID 再写 comment + files，参考 `zentao-analyzer/references/attach.md`，禁止 comment 不带验证图。
- 收尾：清理 `D:/repository/苏住房防汛C端/.task-state/` 中本次过程日志、`.tmp-*`、`test-results/`，停掉无关后台 job（本会话 build/e2e job 均已 completed）；可选为 helper 补边界单测（unitName 空/空格/旧 mock 无 unitName），plan_review P1 建议、非阻断。
- 已知坑：禁止重跑 plan_review（已 pass，sha 绑定）；禁止重新下载禅道截图（本地缓存命中，直接复用 `D:/禅道附件/bug/7435/`）；禁止全 src grep（`ref-assets.ts` 巨型 HTML 字符串会打爆输出，定位只在 `src/pages/monthly-report/`）；禁止在登录页手工试验证码，直接走 `captcha-login.mjs` 或识别后 `type` 键入（uni-app v-model 不响应 `fill`）；入口跳转 e2e 既有失败不要回滚单位格式化改动。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "tech_doc",
  "name": "zentao7435_monthly_unit_handoff_hop1",
  "source_extraction_id": "7151efd1d692460fbfd058033637bc72",
  "version": 1,
  "memory_type": "entities"
}
-->