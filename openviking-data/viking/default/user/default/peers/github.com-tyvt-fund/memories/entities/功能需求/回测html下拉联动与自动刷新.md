# 回测html下拉联动与自动刷新
用户要求 2026-12-02 回测 HTML 页面下拉选哪只指数就只显示该只指数，并支持页面内自动刷新；相关改动落在 backtest_html.py。

## 功能要求
- 下拉选中某只指数后，页面仅显示该只指数数据（下拉联动筛选）
- 页面内自动刷新，无需手动整页刷新

## 实现方案
- 建议区改为与 `indexSelect` 联动，并将建议区 JS 内嵌到 `DAILY_ADVICE` 区块，确保仅运行 `push.py` 刷新时旧页面也能联动
- 腾讯行情通过动态 `<script>` 注入拉价以绕过 CORS
- 同源 sidecar JSON 轮询用于页面内自动刷新，另评估过定时整页刷新方案
- 分块落地：先加 Python 辅助函数并重写建议区块，再在图表脚本里接入联动与轮询

## 落地与验证
- 2026-12-02 先跑 pytest 基线再改 `backtest_html.py`，仅做窄读核对编辑锚点
- 编排器一次性落地未实际改仓库（grep 无新符号），改为分步用 `edit` 实现


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "功能需求",
  "name": "回测html下拉联动与自动刷新",
  "source_extraction_id": "c83c3a54187b4d568361239f77ef823a",
  "version": 1,
  "memory_type": "entities"
}
-->