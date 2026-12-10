# Stock Dashboard Project（记录）
The stock dashboard workspace contains two independent stock pages backed by static JSON data and verified chart/report features.

## Pages And Data
- The merged page was split into 600900.html (Changjiang Power, 长江电力) and 003816.html (China General Nuclear, 中国广核); the original index.html was deleted by user choice.
- The copy-paste error in the data-loading call at the end of 003816.html was fixed; static data was refreshed to data/600900.json and data/003816.json, loaded separately by the two pages.
- Current validation passes use script src data/*.js with global window.STOCK_DATA, so file:// opens work without a server; ECharts is loaded from CDN.
- The project directory is not a Git repository, so no commit or push was made; no ZenTao link existed, so no writeback was made.

## Chart And Table Presentation
- User-requested cleanup removed texts "历史数据看板" and "（上市以来日线）", made charts full screen width, and moved financial/dividend tables below charts.
- Axis labels use font size 13, bold and darker color; K-line, volume, transaction amount, and turnover rate panels use Chinese axis names.
- Tooltips show Chinese fields: open, close, high, low, change amount, change percentage, volume, transaction amount, and turnover rate; legend is K-line/MA5/MA10/MA20.
- Daily transaction amount, turnover rate, and MA5/MA10/MA20 were added; bottom dataZoom supports wheel zoom and defaults to the last year.
- Dividend table headers include units (dividend per 10 shares in yuan, bonus shares per 10 shares, capitalization shares per 10 shares), and nan values were normalized to 0.

## Verified Report Features
- Financial summary and original-report content are merged in one card, with annual rows expandable into quarterly rows and clickable dated PDF links.
- Years with only quarterly reports are supported with the "年报未披露" label.
- Fold-table logic is present in both 003816.html and 600900.html, and 600900.html uses CRLF with no old 中国广核 or 003816 tokens.
- The final fold-table chain completed verification and left no scheduled next hop.

## 资产分布地图
- 2026-11-30 两面板各新增「🗺️ 资产分布地图」中国地图卡片，标记本公司资产（含在建/规划）；实心圆=在运、空心菱形=在建/规划，按类型着色（水电/核电/抽蓄/新能源），支持缩放拖拽与 tooltip，resize 联动。
- data/china.js：本地中国地图 GeoJSON（DataV，35 个省级行政区，582KB），包装为 JS 避免 file:// fetch 的 CORS，沿用 window.STOCK_DATA 模式；data/assets.js：资产数据含类型/状态/坐标/装机/备注枚举，便于校正。
- 600900.html 共 9 处资产：六库联调（三峡/葛洲坝/溪洛渡/向家坝/乌东德/白鹤滩）+ 长龙山/天台抽蓄 + 酒泉风光基地；003816.html 共 11 处：7 座在运核电站 + 惠州/苍南/陆丰在建 + 白龙规划。
- 资产清单按公开资料整理（用户接受，允许校正）；网络仅可达 DataV GeoJSON 端点，ECharts CDN 可达。
- 验证：node --check 与资产字段/坐标校验（9+11 条）通过，本地 HTTP 下 agent-browser 实机渲染并用户截图确认；临时截图与本地服务已清理。

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "stock_dashboard_project",
  "source_extraction_id": "e103ca3e6cd54fedbdac8688a975d44d",
  "version": 6,
  "memory_type": "entities"
}
-->