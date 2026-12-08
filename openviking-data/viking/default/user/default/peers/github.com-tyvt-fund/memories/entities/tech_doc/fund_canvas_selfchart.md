# fund Canvas 自绘图表交接链
记录 fund 仓库 ECharts→Canvas 自绘迁移 hop1 的目标、实现、浏览器验证与提交待办。

## 链路与目标
- chain_id=fund-canvas-selfchart，hop=1/maxHops=10；完成项未清且等效成本 1.01M 越过 1.00M 档位（mid，10 跳上限），强制 P0 交接。
- 交接文档 `D:/plan/fund/HANDOFF-CHAIN-fund-canvas-selfchart-hop1-20261207-1205.md` 共9节：链路元数据、文件锚点、验证状态、已知坑、下会话步骤。
- 原目标「自绘吧，滑块不需要，我可以在上面用日期筛选，其余功能保留」：替换 ECharts 为 Canvas、去滑块，保留十字提示/滚轮缩放/拖拽平移/买卖点/窗口缩放适配/指数切换/日期筛选。
- 计划 `D:/plan/fund/20261207-1158-canvas-selfchart.md` 审核 pass(88)、approved、sha256=`859ea97d5f8712c31ee6066cd78105eea26c36e6891f8e211d487d5bd3f08a29`，用户已确认；勿重跑 plan_review。
- 既有提交 `7688e99` 已内联 advice_engine.js，保持其内联逻辑不动。

## 实现
- C1 新建 `web/chart_canvas.js`（约250行）：`window.SelfChart.init(el)`→`{setOption, resize}`；Canvas+DPR、标题/网格/y轴 k 格式/倾斜 x 标签、蓝线+面积、绿买点、红卖三角、十字提示、滚轮缩放、拖拽平移；防护空值/NaN/长度不一致/单点/缩放极值；`node --check`=JS_OK。
- C2 `backtest_html.py` 移除 ECharts CDN，`<script>{chart_canvas_js}</script>` 内联 JS，`echarts.init`→`SelfChart.init`，setOption 简化为 title/labels/closes/buyPoints/sellPoints，滑块改滚轮缩放/拖拽平移；`py_compile`、`check_generator_render.py` PASS（50558字节，内联 JS 一次，无 echarts/bootcdn/dataZoom）。
- C3 产物 `output/backtest/trade_inception_present.html` 同步；`verify_canvas_html.js` VERIFY_OK（无 echarts/jsdelivr/bootcdn/dataZoom/slider，内联 JS 字节一致，含 `SelfChart.init(chartEl)`）。
- C4 `DATA_SOURCES.md:175-179` 第9节改为“Canvas self-drawn, no external dependencies”。
- C5 浏览器会话 `canvaschart-e818a43c00ed`：canvas 1216x520，`SelfChart`=object，`echarts`=undefined，提示“2020-09-16 收盘 11,247.6”。

## 验证
- 会话 `canvas-e818a43c00ed` 打开产物（标题 自基日分指数买卖回测）；`open` 转入后台 job `bash-345619da2e8448ea`，浏览器进程附加。
- 控件：`indexSelect`（NDX/SPX/H30269/000922/930955/000688/399006）、`periodSelect`（all/ytd/1y/3y/5y/10y/custom）、`applyBtn`、`resetBtn`、`startDate` 2015-01-02、`endDate` 2026-12-04、`chart`。
- Canvas 像素签名证明滚轮缩放、拖拽平移、指数 NDX→SPX、周期 all→1y、自定义日期 2020~2023、缩放 1216→800→1216 均真实重绘；提示“2022-11-11 收盘 11,817.009”；无 echarts/CDN/slider。
- 截图 `C:/Users/Administrator/AppData/Local/Temp/canvas-verify-20261207-120941.png`（1256x952，99311字节）自检并以 `!验证证据` 展示。
- 未运行 build（无 `package.json`，纯 HTML/JS/Python，无打包流程，本会话未改源码）。

## 待办与坑
- 待办：用户确认；`git commit --only backtest_html.py DATA_SOURCES.md web/chart_canvas.js`（3文件，HTML 产物未跟踪）；清理临时脚本/截图/job；不可裸提交（大量 staged deletions）；用户未要求推送。
- Canvas hover 用 eval 派发 `MouseEvent('mousemove')`（非 `mouse move`）；滚轮/拖拽用 eval `WheelEvent`/`mousedown`+`mousemove`+`mouseup`；`viewport` 非有效 agent-browser 命令，缩放用 eval。
- 产物 ALL_DATA 是一整行（约374行）：勿整读，用 grep/Python。
- 早前验证停滞只因会话触及交接上限，不是功能失败；todo 为4待办/1进行中/1完成。
- 保持 Canvas 自绘实现与既有 advice_engine.js 内联逻辑一致，不重跑已通过的 plan_review、渲染检查和浏览器结构验证。

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "fund_canvas_selfchart",
  "source_extraction_id": "ecfa44a0d0b44538a39779a177c89753",
  "peer_id": "github.com-tyvt-fund",
  "source_extraction_ids": [
    "114156882151439ba86d9eb3b9334182",
    "4d244842f81f4954b2b0c472d87713e5"
  ],
  "version": 6,
  "memory_type": "entities"
}
-->