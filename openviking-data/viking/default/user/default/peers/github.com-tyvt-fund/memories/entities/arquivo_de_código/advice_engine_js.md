# advice engine.js（实体记录）
这是一个 JavaScript 脚本，用于分析 Tencent 实时行情并渲染建议卡片，由 backtest_html.py 嵌入到生成的回测 HTML 中。

## 描述
- 位于 D:\repository\fund\web\advice_engine.js，由 backtest_html.py 读取并嵌入生成 HTML 的第一个 <script> 块。
- 负责分析 Tencent 实时行情并更新 advice-live-line（实时行）和建议卡片。

## 主要函数
- parseTencentLine（第 46-55 行）解析 v_... 行情字符串，按 ~ 分割，并提取 f[3] 价格、f[4] 前收盘价和 f[30] 时间。
- setLiveLine（约第 187 行）将价格、涨跌幅和时间写入 advice-live-line。

## 关系
- backtest_html.py:406 读取该文件并将其嵌入生成 HTML 的第一个 <script> 块；修改后需要重新生成 HTML 才会生效。
- backtest_html.py（约第 1034-1037 行）包含另一个同名函数 parseTencentLine，采用 14 位时间格式（YYYY-MM-DD HH:MM:SS），由建议卡片重算引擎使用——调用链与此处不同。
- 2026-12-07，调试确认 advice-live-line 使用该文件中的 parseTencentLine，它直接返回 f[30]，对于 A-share 930955 指数显示未格式化的 14 位字符串；建议修正点：第 46-55 行。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->