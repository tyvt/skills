# 苏住房防汛C端物业管理信息月报（记录）
本卡记录苏住房防汛C端物业管理信息月报表单、详情与统计的前端/后端行为。

## 前端接口与草稿
- 首页数据来自 `src/utils/portalData.ts`（约 121 行），由 `src/pages/home/index.vue`（约 26 行）加载；`src/pages/project-check/form/index.vue` 支持 `local=1` 草稿，由发起检查写入 localStorage 后才能读取。
- `src/api/monthlyReport.ts` 声明接口：`MonthlyReportPageParams`（pageNum/pageSize/reportName/reportYear/reportMonth/regionCode/submitted/bizState）、`MonthlyReportValuePayload`（itemKey，monthValue/historyValue 为 string|number|null，remark）、`MonthlyReportSavePayload`（id、saveType?、values[]）。
- 月报接口：`pageMonthlyReport`→`property/monthlyReport/page`，`getMonthlyReportDetail`→`.../detail`（data `{id:String(id)}`），`saveMonthlyReport`→`.../save`，`saveDraftMonthlyReport`→`.../saveDraft`，`submitMonthlyReport`→`.../submit`（data `{id,busCode}`），`pageMonthlyReportStat`→`property/monthlyReportStat/page`，`getMonthlyReportStatDetail`→`.../detail`。
- 接口注释要点：保存为 G 端同接口，`saveType='1'` 普通保存会自动重算历史累计；暂存为后端 task 2294 已提供 `saveDraft`（跳过必填校验、与正式保存同一张值表），详情接口同源回填；提交须带业务编码，否则后端工作流校验报「业务编码不能为空」。
- 暂存状态变化：历史上 `saveDraft` 未声明，移动端暂存走本地草稿（键 `monthly-report-draft-${id}`，提示 暂存成功/暂存失败）；当前 `saveDraftMonthlyReport` 已在 `src/api/monthlyReport.ts` 声明并 POST 到 `property/monthlyReport/saveDraft`，`form.vue` 已 import 使用。
- `MONTHLY_REPORT_BUS_CODE='monthlyReport'` 对应 SYS_MENU「物业管理信息月报表详情」（MENU_ID=2094951571484495903），与苏住房 G 端 `route.meta.busCode` 一致。
- `src/pages/monthly-report/index.vue`：「统计」按钮默认隐藏（`canStats=false`），`loadPermission()` 调 `/v2.0/system/user/getInfo`（兼容加密响应）取 permissions，含 `*:*:*` 或 `property:monthlyReportStat:list` 才显示，失败/缺失保持隐藏；列表用 `pageMonthlyReport({pageNum:1,pageSize:100,reportName})`，再按 reportName/reportYear/reportMonth/regionName/submitted 本地过滤。

## 后端草稿语义
- 2026-12-10：`saveDraft` 返回 `doSave(saveDto, true)`；task #2294 规定草稿模式仅跳过叶子缺失项与必填列为空的必填完整性检查。
- 草稿模式下，单据存在性与待提交状态、重复报表项、"3"未填列置空、历史累计重算、单位属性精度、非负检查均与正式保存一致，使用同一张值表。
- 必填完整性最终由提交接口检查。
- `doSave` 按 id 加载报表，缺失抛 `单据不存在`，非 `FlowableConstants.BizState.PENDING_SUBMIT` 抛 `单据已提交，无法编辑`。
- `listTreeByStatId(report.getStatId())` 用 `LinkedHashMap` 的 leafMap/leafPathMap 让缺失项按模板 DFS 顺序排列、消息稳定；leafPathMap 将叶子映射到完整名称路径，因为叶子名可能重复。

## 渲染与结构
- 2026-12-08：`form.vue` 与 `monthly-report.scss` 更新为按叶子路径 diff 计算祖先标题并渲染 `.mr-group-title`，E2E spec 同步更新。
- `form.vue` 的 `sections` 计算把 items 三级树摊平为叶子，路径 diff（`title !== prevPath[idx]`）生成 headings 并按 leaf key 分组；`progress`/`progressPercent` 按各 section 叶子 monthValue 非空统计；`initValues` 把叶子 monthValue/historyValue 转字符串。
- `detail.vue` 模板（86-104 行）按 `row.type` 渲染：`group` 仅名称单元格（`mr-grid-group`），`sub` 为名称+本月新增+历史累计（`mr-grid-sub`），叶子为 `mr-grid-leaf-name` + 本月新增 + 历史累计；名称经 `formatItemNameWithUnit(node.itemName, node.unitName)`，数值经 `val()`。
- 2026-12-10：`monthly-report.scss:160-193` 的 `.mr-grid-row` 为 flex/stretch/下边框且末行无边框，注释说明网格替代了此前单行 border-top 平铺。
- `.mr-grid-cell` 为 flex/居中/padding 10px 12px/字号 13px/颜色 #0f172a/右边框/box-sizing 且末列无边框；`.mr-grid-name` 为 flex/min-width 0；`.mr-grid-val` 宽 72px 居中。
- 表头/分组及其单元格用 #f1f5f9/加粗，子级用 #f8fafc/#475569，叶子 padding-left 24px；`.mr-stat-btn` 为 inline-flex/居中/gap 4px，`.mr-stat-icon` 为 16px flex:none，用柱状 SVG 替换 `▧` 文本。
- `src/pages/monthly-report/stats.vue:109` 分组行渲染为一个 view，背景 #f1f5f9、padding 10px 8px、font-weight 700、下边框 #e2e8f0、`@click="toggle(row)"`；统计表列为工作内容、合计与各区域，单元格宽 72px。


<!-- MEMORY_FIELDS
{
  "category": "feature",
  "name": "monthly_report_form",
  "source_extraction_id": "585874ee3dea4e81a203e6ef64c940e5",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->