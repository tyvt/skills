# 引入红利低波100（930955）并暂缓国证价值100
投资推送项目 2026-12-05 用户要求补充红利低波100与国证价值100两个指数、拉数据并用红利类指标策略回测；探明两者数据源差异后用户确认本轮只做930955并完整接入配置、拉数据、回测与HTML，提交但不推送，工作因P0成本交接尚未完成源码改动。

## 需求与数据源发现
- 用户 2026-12-05 要求补充红利低波100和国证价值100两个指数，拉数据，用红利类指标策略回测
- 红利低波100：价格码 930955 / 全收益码 H20955，中证 CSI perf 与 indicator 实时可用且 indicator 含 PE 与股息率；基日 20051230（基点1000），腾讯实时码 cs930955
- 国证价值100：价格码 980081 / 全收益码 480081，属国证 CNIndex 而非中证，仅价格历史可拉，仓库现有源（CSI indicator、DuckDB、funddb、akshare）均无其股息率/PE 历史
- 红利策略依赖股息率与 PE 分位做利差和百分位条件，国证价值100因缺该数据在现有源下暂缓
- 纠错：931446 是东证红利低波而非国证价值100；980032/980033 也不是国证价值100

## 决策与注册模板
- 用户确认本轮范围：只做红利低波100（930955/H20955），完整接入配置+回测+HTML，git commit 但不推送
- 注册沿用 000922 模板（提交 3ee6510）：在 config.INDICES 注册代码 + 红利信号配置，再跑 python backtest.py --mode trade --start 2015-01-01；HTML 为生成产物
- 预计改约 7 处源码点（config/indices.py、index_meta.py、sync_data_cache.py 等）；基线 import 与 check-local 通过，纯脚本无 npm/Python build

## 交接与未完成
- P0 成本交接：等效成本 1.01M 越过 1.00M 档位（mid，上限10跳）；9 节交接文档 D:/plan/fund/HANDOFF-CHAIN-注册红利低波100-930955-hop1-20261205-1707.md
- 下一跳：新会话 session-0d44e916-7876-4534-8792-532cb0b6fe6a，定时 2026-12-05 17:08:30 投递（hop1/10，target=new_once）
- 未完成：计划文件落盘（首次被 gate 拒绝已补 todo_write）→ plan_review → 人工确认 → 改源码 → 拉数据 → 回测 HTML → commit；本会话按硬指令停手

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "项目",
  "name": "introduce_930955_index",
  "source_extraction_id": "35e2951d2eb14134b8153fb828605bba",
  "version": 1,
  "memory_type": "entities"
}
-->