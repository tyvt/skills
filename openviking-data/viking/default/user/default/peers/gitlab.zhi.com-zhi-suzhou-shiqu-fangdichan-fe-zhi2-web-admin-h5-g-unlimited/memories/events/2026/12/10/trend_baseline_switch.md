# 摘要
On 2026-12-10, the user decided to change the market-monitor trend screen's E2E visual-similarity baseline from trend-1920.png to a reference HTML render recaptured under the same 1920x1080 viewport conditions, keeping the 98% pass threshold. Threshold experiments showed the difference was ECharts anti-aliasing rather than geometric offset, and pixelmatch tolerance 0.2 reached 98.13%.
# 2026-12-10 (Thursday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: 当前对比逻辑已明确：基准 `trend-1920.png`（letterbox），crop `{15,225,1890,840}`，threshold 0.1，门槛98%；前跳测得 Vue vs 参考HTML同视口 crop=97.41%。用户裁决为「改基准为同条件重抓的参考HTML渲染图」，达标线仍是98%，需把 97.41% 逼近到 ≥98%。先用确定性脚本探明差异来源（是否存在像素级平移/更优 crop/阈值空间），再决定最小改动。
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: BEST translation th=0.1: {"s":97.4606324011086,"dx":0,"dy":2}
th=0.1 best-shift=97.46% no-shift=97.41%
th=0.15 best-shift=97.74% no-shift=97.67%
th=0.2 best-shift=98.22% no-shift=98.13%
th=0.25 best-shift=98.39% no-shift=98.30%
th=0.3 best-shift=98.65% no-shift=98.53%


<!-- MEMORY_FIELDS
{
  "event_name": "trend_baseline_switch",
  "goal": "Switch similarity baseline",
  "summary": "On 2026-12-10, the user decided to change the market-monitor trend screen's E2E visual-similarity baseline from trend-1920.png to a reference HTML render recaptured under the same 1920x1080 viewport conditions, keeping the 98% pass threshold. Threshold experiments showed the difference was ECharts anti-aliasing rather than geometric offset, and pixelmatch tolerance 0.2 reached 98.13%.",
  "ranges": "14-16",
  "source_extraction_id": "bee78888f1f345c192807161ae220d82",
  "version": 1,
  "memory_type": "events"
}
-->