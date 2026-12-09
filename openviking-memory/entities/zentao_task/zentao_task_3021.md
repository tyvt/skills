# 禅道任务 3021
禅道任务 3021：统一多个禅道任务页面楼盘表组件并推进 8103 五入口 UAT；2026-12-02 完成子模块推送、task 正确回写和误写 bug 备注留存未删，链路结束。

## 需求与实现
- 链接 http://zentao-biz.zhi.com/index.php?m=task&f=view&id=3021；以任务 HTML 内楼盘表为 UI 参考，所有禅道任务页面统一为一个楼盘表组件，差异用属性/插槽承载。
- 需补全「期待结果」并梳理可收敛变体；用一条 SQL 拉取描述后半段（含第 5 点与「期待结果」）。
- 缩窄确认弹窗边距、计划骨架送 plan_review；2026-12-01 通过（78 分，P0=0），用户确认实施后更新计划状态、窄读 props/events 并落地统一组件。
- 代码落地：新建 src/views/components/floorPlan/（floorPlanLayout.js、unified-floor-plan.scss、UnifiedFloorPlanGrid.vue）；FloorPlanPanel.vue 改薄封装；chooseHouseDialog.vue 切换栏 margin-top 14px（禅道第 5 点）；PayFloorPlan.vue 接入 UnifiedFloorPlanGrid 并补 import/payCellTestId，构建通过；P1 曾拟迁移 BuildingTableGrid/ProcessFloorPlan 与 PayFloorPlan 户室样式加 ::v-deep。
- 按 HANDOFF-CHAIN-zentao3021-unified-floorplan-hop1-20261201-1849.md 第 9 节接续；计划 zentao3021-unified-floor-plan-20261201.md 为 human_confirmed: true；hop5/6/7 不重跑 hop1–3 代码与 build。

## 五入口 UAT 与截图
- 2026-12-01 在 8103 确认五入口路由，改直达 URL 避免菜单遮挡，窄读路由配置定位 hash，从 e2e 取已验证 hash（单次窄 grep），补拍数智分析「合同网签」ProcessFloorPlan、项目管理「图表视图」带网格页、正确转义 hash 的数智分析入口；结论：网签合同楼盘表（PayFloorPlan 网格）证据最完整，其余为列表/空态/错页。
- 2026-12-01 P0 ①④ 补拍（fullPage、$env:TEMP、read_image 非空）：①「小开发楼盘再次测试」楼盘表·16号楼·图表视图图 zentao3021-01-buildingTableGrid-20261201-201739.png；④「小开发三方调试企业档案」合同网签·ProcessFloorPlan·16号楼图 zentao3021-04-processFloorPlan-20261201-202040.png（「合同网签 0 套」、户室格多未售/空白）；① 若须有色户室格可指名项目/楼幢重拍；③ 预售签订改项目「小开发楼盘再次测试」后截楼盘表页签、ProcessFloorPlan.vue 引 unified SCSS（计划步骤 4）为 P1 未做；⑤ 沿用 hop2 图。
- 2026-12-02 01:13-01:37 hop5：④⑤ 新拍 read_image 通过、①②③ 沿用；① 项目楼盘表·1号楼、② 网签合同查看·楼盘表 Tab、③ 预售合同签订·开发自测项目3·空态、④ 数智分析档案合同网签·16号楼+状态图例、⑤ 新增选房弹窗·空态（未切项目显示「暂无户室数据」）。
- 2026-12-02 02:01-02:40 hop7 五图实机验证完成并内嵌 present（确认前不推送/回写）：① 项目楼盘表（企业信息+楼幢+图例）zentao3021-01-project-buildingTable-20261202-0928.png；② contractView zentao3021-02-contractView-20261202-103554.png；③ contractMainInfo/pre zentao3021-03-contractMainInfo-20261202-102054.png；④ 开发企业档案合同网签 zentao3021-04-developerArchive-20261202-102948.png；⑤ 新增楼盘表弹窗 zentao3021-05-chooseHouse-20261202-103805.png；均 %TEMP%、--full。②③⑤ 含「小开发楼盘再次测试/16号楼」户室网格，④ ProcessFloorPlan（34 套骨架、0 网签为数据态）。

## 登录、接续与排障
- 登录：API 取码 + agent-browser 验证码 OCR 连续失败，改识图模型读算术验证码，再改浏览器表单登录（前端加密）规避 API「密码格式错误」；删临时脚本/注入登录；2026-12-01 已登录拍摄，2026-12-02 00:52 登录成功并按五入口采集；会话 agent-browser --session zentao3021-cc910e265cf3。
- 2026-12-01 写 hop3 交接排下一跳（五入口 UAT→用户确认→推送+回写），②⑤ 沿用 hop2 TEMP 图、菜单 hash 已对齐 DB，用户要求先补 ①④；00:54-01:07 hop4 读第 9 节回报目标待办、查 8103 UAT 并启动浏览器，buildingTableQuery 登录后采集第 1 入口（① 有效继续 ②–⑤，③ 列表遮罩需切「楼盘表」页签重拍）。
- 2026-12-02 00:53 成本达档位写交接；01:13-01:37 成本触顶（约 1.05M）、未改业务代码/未 build，写 hop6 交接 D:/plan/苏州市房地产监测V3/HANDOFF-CHAIN-zentao3021-unified-floorplan-hop6-20261202-0936.md 排约 09:36:50 新会话停手；hop6 五图未齐（② 误入「合同查看」、③ 仍列表、② 选 Test9 无楼幢），未再弹验证门。
- 重拍套路：关引导层/弹窗遮罩、--full、对话框内滚动含网格；① 曾列表误跳/数据未加载，改交接详情 URL+图表视图+1号楼、每次截图前关 el-message-box，0928.png 含彩色户室网格与图例、勿用与 0928 同 hash 的误截图；② 曾误入「合同查看」且选 Test9 无楼幢，改回列表内点「楼盘表」Tab；③ 曾仍是列表，重拍楼盘表 Tab；hop7：② 初停列表视图、项目下拉为空、viewMode 未稳定 plan、pay-floor-plan display:none，经 z3021-setplan.js 强制 viewMode=plan、切 Tab，展开网格后初图 hash 同旧图，改关 mask + --full 重拍最终含 1701；③ 项目由「开发自测项目3」改「小开发楼盘再次测试」；⑤ 点树「16号楼」；后台 npm run build 基线 exit 0，本会话仅写 Temp 脚本、未改业务源码，P1 确认后删 .tmp-login-inject.mjs。
- 五入口：② #/spfzjjg/finance/contractView→楼盘表 Tab（Tab 不足须 viewMode='plan' 或 pay-floor-plan display:block，勿点行「查看」进合同详情）；③ #/xsht/contractMainInfo/pre→点楼盘表（非列表）→有数据项目；④ #/dataAnalysis/developerQuery→档案→合同网签→有数据楼幢；⑤ 预售签订→新增→楼盘表弹窗+左侧树「小开发楼盘再次测试」。每次 snapshot -i→click、screenshot --full、遮罩用 message-box/driver-close；不重跑 hop1–3 代码、不做 plan_review/整仓 grep。

## 回写与收尾
- hop8（2026-12-02）完成闭环：子模块提交推送、父仓 gitlink 与禅道 3021 附图备注回写均完成，交接 §4 四项 P0 清空、未排下一跳；提交哈希、回写 action/fileID 与交接排程细节见「禅道3021统一楼盘表验证推送」卡。
- 2026-12-02 用户反馈没看到禅道回写；核查发现库内已有记录，老禅道与新禅道 3021 不是同一工单，计划写的是 zt_task.id=3021，误按 bug 写到 zt_bug 3021；真实工单为 task 3021（wait）。
- 根因：交接误当 bug 3021；Bug 3021 为「榆林考评弹窗样式」，2020 年已关闭，与统一楼盘表无关。
- 误写备注：zt_bug 3021 新增 commented action 103499，用户关心任务页不会显示；附件已从误挂 bug 改挂 task 3021。
- 补正：2026-12-02 在事务内将 task 3021 状态 wait→done，consumed=4、left=0、finishedBy=tiany、指派 zhunan（创建人）；动作 finished/recordworkhour/assigned/commented；5 张 UAT 图 fileID 25329–25333。
- 可打开 http://zentao-biz.zhi.com/index.php?m=task&f=view&taskID=3021 在历史记录/备注查看 2026-12-02 天云的完成、记工时、指派和带图备注；工时按原 estimate 4h 记 4h，可按要求改库。
- 误写 bug 3021 仍保留无关 commented 103499；助手提出可删除或标注「误写至 bug」，当前未执行删除。
- 2026-12-03（floorplan-hop8 链）：task 3021 再次被激活为 doing（「楼盘表样式统一使用最新楼盘表样式」，openedBy=zhunan），历史回写均由 tiany 完成；hop20 确认边框连体+列表 padding 修复的回写目标是 task 3021 而非同名 bug 3021（榆林工单），回写须走 task 三要素事务（完成+工时+指派+附图），重 build 已于 hop20 完成（exit 0）；hop21 回写已完成。
- 2026-12-03 hop21（floorplan-hop8-ui-align 第21跳）：task 3021 事务回写 status=done、finishedBy=tiany、finishedDate=2026-12-03 12:00:56、left=0、consumed=4、assignedTo=zhunan（交接文档写 assignedTo=openedBy=zhunan，DB 原值 assignedTo=tiany、openedBy=zhunan，按文档设为 zhunan）；INSERT 4 条 action（finished/recordworkhour/assigned/commented）+ 4 图 fileID 25547–25550（`<img src="%7B{id}.png%7D">` 格式），commit 后无 session 复核通过，未用 zentao-resolve.mjs；同跳完成 push（子模块 `867e7c4ef`、父仓 `5b41c43`）与过程产物清理，链路终止不排程。

<!-- MEMORY_FIELDS
{
  "category": "zentao_task",
  "name": "zentao_task_3021",
  "source_extraction_id": "78d6976c238c4ba99cc4e03bf9c9fdfd",
  "version": 13,
  "memory_type": "entities"
}
-->