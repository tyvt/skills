# Summary
In config/cyb.py of the fund repository, the CYB_BUY_PEG_HIST_MAX default was changed from 2.2 to 2.0 to tighten ChiNext Index buying, because the index had a low Sharpe ratio (0.41) and large drawdown over 2016-2025.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...# 创业板指：2016-2025 夏普偏低(0.41)且回撤大，收紧买入
-CYB_BUY_PEG_HIST_MAX = _env_float("CYB_BUY_PEG_HIST_MAX", 2.2)
+CYB_BUY_PEG_HIST_MAX = _env_float("CYB_BUY_PEG_HIST_MAX", 2.0)
 # 大盘绝对估值闸门：全市场(000906 中证全指)PE 分位上限，<=0 表示关闭闸门...

<!-- MEMORY_FIELDS
{
  "event_name": "buy_threshold_tightened",
  "goal": "tighten ChiNext buy threshold",
  "summary": "In config/cyb.py of the fund repository, the CYB_BUY_PEG_HIST_MAX default was changed from 2.2 to 2.0 to tighten ChiNext Index buying, because the index had a low Sharpe ratio (0.41) and large drawdown over 2016-2025.",
  "ranges": "6-7",
  "source_extraction_id": "6ed9526a8b53438eb0d0ed00e6c6cbdc",
  "version": 1,
  "memory_type": "events"
}
-->