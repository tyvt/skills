# Summary
On 2026-12-09, after the assistant proposed a focused verification script, the user created D:\repository\fund\_verify_html_vs_backtest.py.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: Cost is elevated, so I'll switch to a single decisive check. The cleanest verification: extract the embedded `ALL_DATA` from the HTML (the data it actually renders), aggregate per index, and compare against the backtest report's canonical trade stats (`买入次/卖出次/总投入`). Let me write one focused script.
**user [peer=github.com-tyvt-fund]**: <path>D:\repository\fund\_verify_html_vs_backtest.py</path>
<type>file</type>
<content>
Created file
</content>

<!-- MEMORY_FIELDS
{
  "event_name": "verification_script_created",
  "goal": "Record script creation",
  "summary": "On 2026-12-09, after the assistant proposed a focused verification script, the user created D:\\repository\\fund\\_verify_html_vs_backtest.py.",
  "ranges": "107-108",
  "source_extraction_id": "b718d6547ba340e4a87f1e0a5d425824",
  "version": 1,
  "memory_type": "events"
}
-->