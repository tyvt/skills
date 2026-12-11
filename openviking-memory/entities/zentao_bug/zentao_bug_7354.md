# 禅道缺陷 7354 苏住房物业管理信息月报统计与样式问题
截至 2026-12-11，禅道 bug 7354（苏住房管理端 APP Page 类缺陷）统计页展开收起问题已修复、验证通过并提交推送，验证截图已上传新禅道待回写。

## 基本信息
- 链接：`http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7354`；标题：【苏住房】管理端APP：物业管理信息月报和统计和样式问题。
- status=active，severity=4，type=Page，openedBuild=7，openedBy=lichandan，assignedTo=tiany；product=50，project=141，execution=142（2026-12-11 查询，禅道状态尚未回写）。
- 查询按 zentao-analyzer 技能加载 Skill、查找 DBX 工具并读取 `references/dbx.md`；曾报 `dbx: tool not found`，改为按 `tool`/`arguments` 调用后从 `zt_bug` 查到 1 行元数据。

## 缺陷定位与修复
- 问题：物业管理信息月报统计页首屏看不到一级行「基础信息」的展开/收起按钮，需横向滑动才可见（禅道附图对比为修复点）。
- 相关代码：`src/pages/monthly-report/stats.vue` 修改（+27/-3），`detail.vue` 无展开/收起逻辑未改，`src/api/monthlyReport.ts` 未改。
- API：`POST property/monthlyReportStat/page`（列表）、`POST property/monthlyReportStat/detail`（详情，id 转 String）。
- 统计详情：itemCount=15、first="基础信息"、firstChildren=6、cols=10；月份列表 2026年12月(id=2127616192867393537)、11月(2116560838901526530)、10月(2105326805186043905)、9月(2100615762799017986)。
- 修复提交：`fix(月报): 统计详情一级展开收起固定在首列可见`，一级展开收起固定首列可见。

## 验证与回写
- 2026-12-11 登录后验证：首屏「基础信息」左侧显示「收起」，无需横滑即可点击；用户确认通过并选择「通过，提交并回写禅道（推荐）」。
- 验证截图 `bug7354-stats-verify-20261211-090420.png` 已上传新禅道，返回 fileID=26749（png）。
- 本地提交 ca1a2ee；首次 push 被拒（fetch first），rebase（bbed4ab..959c66d）后成功推送 09b4020 到 dev。


<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7354",
  "source_extraction_id": "6c6f34a4b018407c89faceaa7290c384",
  "version": 2,
  "memory_type": "entities"
}
-->