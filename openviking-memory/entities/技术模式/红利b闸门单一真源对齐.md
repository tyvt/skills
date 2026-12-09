# 红利 B 闸门 HTML 面板单一真源对齐
红利分红策略的 B 闸门条件由 config/dividend.py 的 describe_dividend_b_gate 单一真源派生，生产判定与 HTML 面板严格对齐并展示加码阶梯。

## 实现模式
- config/dividend.py 新增 describe_dividend_b_gate 共享函数作为 B 闸门阈值与文案的单一真源
- dividend_data.py 生产判定改调该共享函数派生阈值，不再两处写死，并移除已无引用的 DIVIDEND_B_GATE_INDEX_CODES import
- core.py 在 veto 逻辑前插入 B 模式早期返回分支，产出三条 B 口径 criteria（利差分位≥20 / PE≤90 / 回撤加码阶梯）
- tests/test_dividend_b_gate.py 新增对齐断言：文案与单一真源、pass↔is_buy、NaN 不适用、veto/非白名单不串味

## B 闸门口径
- 三指数面板显示 B 口径：利差分位需≥20%、PE 分位需≤90%、回撤加码阶梯，无「近10年」C 规则条目
- 加码阶梯：H30269/000922 为 >10%→2倍 />20%→3倍，930955 为 >8%→2倍
- ladder_text 进入 criteria 解析链不破坏 JSON/卡片渲染：detail 走 partition(":", 1)，文案无冒号故安全

## 验证与交付
- pytest 定向 40 passed、全量 88 passed（排除 5 个预存收集错误：缺 data.parquet_loader/nbformat，与本次无关）
- python push.py 刷新面板，agent-browser 实机核对三指数文案并截图经用户确认通过
- 2026-12-06 提交 ff849f5 并推送，本地=远端、ahead/behind=0；面板 HTML 为 output/ 下 gitignore 生成物不入库
- 交接文档 HEAD=1e65be2 已过时，实际开工 HEAD=d029ff9（另一任务「双创止盈」提交），以实际仓库为准；_review.json、docs/backtest_validation.md 未动


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "红利B闸门单一真源对齐",
  "source_extraction_id": "869e208e2df54a92b8cd7686c2a75f98",
  "version": 1,
  "memory_type": "entities"
}
-->