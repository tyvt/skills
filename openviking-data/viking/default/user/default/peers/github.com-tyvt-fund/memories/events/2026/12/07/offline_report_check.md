# Summary
On 2026-12-07, report.py ran offline with REPORT_RC=0 and generated the full signal table, including index signals and scoring notes.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...=== report.py offline ===
| 代码 | 名称 | 信号 | 强度 | 分级 | 硬门槛 | 估值 | 年区间 | 达标 |
| --- | --- | --- | ---: | --- | --- | --- | ---: | ---: |
| 399006 | 创业板指 | 买入 | 85 | 强 | ✅ | PE 13.7% | 7.8% | 3/3 |
| 000688 | 科创50 | 观望 | 71 | 强 | ❌ | PE 63.7% | 19.9% | 4/5 |
| 000922 | 中证红利 | 观望 | 32 | 弱 | ❌ | PE 98.7% | 42.99% | 1/3 |
| 930955 | 红利低波100 | 观望 | 30 | 弱 | ❌ | PE 96.3% | 67.9% | 1/3 |
| H30269 | 中证红利低波动 | 观望 | 26 | 弱 | ❌ | PE 98.8% | 82.9% | 1/3 |
| NDX | 纳斯达克100 | 买入 | — | — | ✅ | FPE 31.8% | 47.7% | 1/1 |
| SPX | 标普500 | 买入 | — | — | ✅ | FPE 48.7% | 64.6% | 1/1 |

说明：强度=估值(40)+价格位置(30)+趋势(20)+就绪度(10)；≥60 强买入、40-59 可买、<40 观望；硬门槛=各模块买入条件是否全部达标（✅/❌），强度分高但未达标仍为观望；年区间为近1年价格位置百分比。详见 README「信号强度评分方法论」。
----------------
REPORT_RC=0

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "offline_report_check",
  "goal": "Verify offline report",
  "summary": "On 2026-12-07, report.py ran offline with REPORT_RC=0 and generated the full signal table, including index signals and scoring notes.",
  "ranges": "53-58",
  "source_extraction_id": "188d84ffbd5a4e54ab4b19ac6841841a",
  "version": 1,
  "memory_type": "events"
}
-->