# 引入980092自由现金流指数并纳入回测面板
投资推送项目 2026-12-05 启动引入 980092 自由现金流指数（拉数据、指标参考红利类、重跑回测面板）；探明为国证体系后按价格类方案实施，实现与回测验证完成后用户当日反转指令要求彻底移除，项目已取消、链路终止。

## 需求与技术发现
- 用户 2026-12-05 要求引入 980092 自由现金流指数，拉取数据，指标参考红利类，重跑回测面板
- 关键发现：980092 是国证（CNI）指数，中证 perf API/indicator 均无数据，无法按 000922 红利模式接入
- 用户澄清决策：按价格类指数（类似创业板指/科创50）处理，用全收益收盘价 + 近90日低点 + 近252日高点，不用 PE 分位/股息率/股债利差，不走中证 perf API，接受 fqt=1 近似
- 数据：Eastmoney 0.980092 fqt=1（557 行，起 2024-08-16）；国证官网 hq.cnindex.com.cn 不可达；cn_broad_panel 依赖 CSI PE/股息率，需独立价格专用路径

## 计划与实现
- 计划两轮审核通过（88/100，无 P0 阻塞，3 个 P1 灰度点）；人工确认实施方案、接受 fqt=1 近似、仅浏览器验证后本地提交
- 基线 py_compile 通过；90/252 日预热使首个买入信号约 2024-12 起出现，九项指标按 ALL_DATA 现算
- 已完成：新建 cni_data.py；改 config/indices.py、index_meta.py、sync_data_cache.py、config/buy_amount.py、buy_amount_config.py、backtest_buy_signals.py、backtest_trade_signals.py；拉数据、回测重跑、九项指标核验完成
- hop2 浏览器验证截图显示 980092：全量 2024/08/01–2026/12/04，九项指标 568日/买入67次/XIRR -4.7%/折价率+1.4%/加码边际-9.3%/+4.7%/最大回撤-10.7%/回撤47日/后续差-1.6%

## 交接与终态
- P0 成本交接：hop1 等效成本 1.00M 触顶，hop1/10；9 节交接文档 D:/plan/fund/HANDOFF-CHAIN-引入980092自由现金流指数并纳入回测面板-hop1-20261205-134218.md；hop1 下一跳 session-c41e9d87-32c3-485d-92b9-de9ca432f218
- 工作区原有 config/cyb.py、docs/backtest_validation.md 改动非本任务，勿纳入提交；无可用工具核验新会话在列表顶部
- 2026-12-05 用户反转任务，要求移除该指数所有数据和代码；代码、数据缓存、回测面板引用全部清除，无遗留可提交内容，故不 commit；链路终止于 hop2，不排 hop3（详细执行见 980092 移除事件）


<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "introduce_980092_index",
  "source_extraction_id": "7566a905e2dc4d7abae5eda6f0208e29",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->