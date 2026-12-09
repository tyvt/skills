# 股票看板 K 线重设计（hop2）
本记忆记录 2026-12-01 hop2 重设计，在两页股票看板上完成「股票看板K线三副图合并折线」链路。

## 新设计
- 用户要求以极简设计非增量重做 `600900.html` 和 `003816.html`，去掉 MACD/KDJ/RSI 以及 MA5/10/20。
- 四个 grid 取代旧布局：主图 qfq K 线含 MA250、可选 MA500 和除权除息标记；成交量柱按换手率分位着色；PE/PB 曲线含 10/50/90 分位线；可选 ROE 阶梯。
- 控件包括三态 qfq/raw/hfq 切换、MA500 开关、PE/PB 开关、增强 tooltip、区间收益和事件标记；`#kline` 高度从 920px 提升到 1000px。
- 保留了 003816 早前修复以及估值/ROE 数据。

## 数据变更
- 用户授权扩展 `fetch.py`，在 qfq 之外抓取 raw 与 hfq 序列。
- `fetch_kline` 参数化为 `fetch_kline(code, adjust)`；`kline_raw` 与 `kline_hfq` 写入 `data/600900.json`、`data/003816.json` 及对应 `.js` 文件，三条序列按日期严格对齐。
- 终值为 600900 的 qfq/raw 31.03、hfq 121.91，003816 的 qfq/raw 4.65、hfq 5.56；只抓取并合并两条新序列，估值/ROE 未改动。

## 验证
- 计划审核 84/100 通过且 0 个 P0；关于复权切换日期对齐、分位/收益率公式和 JS 提取检查的 P1 意见均已处理，用户确认计划。
- `py_compile` 通过，两页 `node --check` 通过；静态 HTML 项目没有构建系统，因此未运行构建。
- 两页浏览器检查确认 4 个 grid、4 条 x 轴、5 条 y 轴和 8 条序列；复权切换、MA500 开关、PE/PB 开关均可用，并存在三条估值分位线。
- 600900 显示 23 个除权除息标记和 +14.00% 区间收益；003816 显示 7 个标记和 +21.73% 区间收益。
- 整页截图 `stock-600900-kline-newdesign-20261201-095500.png` 与 `stock-003816-kline-newdesign-20261201-095600.png` 以尖括号包裹的临时路径内嵌，通过 `read_image` 自检，用户确认验证通过。

## 收尾
- 截图、TEMP 探针和 `.js` 检查文件已删除，后台服务与浏览器作业已停止。
- 第 4 节待办清零、链路终止且无下一跳；项目无 git 且无禅道，因此没有提交或回写。

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "kline_redesign_hop2",
  "source_extraction_id": "d37073dbb9dd41eb90fb337b88805c30",
  "version": 1,
  "memory_type": "entities"
}
-->