# 摘要
On 2026-12-10, the market-monitor trend dashboard E2E visual similarity test failed at 81.68% similarity (diff 290855/1587600 pixels), below the required 98% threshold, when compared against the ZenTao task 3239 baseline image trend-1920.png; the structure test in the same run passed.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: ...(Use `node --trace-warnings ...` to show where the warning was created)
  ok 1 [chromium] › tests\e2e\market-monitor-trend-similarity.spec.ts:44:1 › 趋势大屏结构：三列 × 三行图表 + 切换双向生效 + 零报错 (6.2s)
[mm-trend-similarity] 81.68% (diff=290855/1587600)
  x  2 [chromium] › tests\e2e\market-monitor-trend-similarity.spec.ts:69:1 › 趋势大屏视觉相似度 >= 98%（对比禅道基准 preivew-after-1920） (6.3s)

  1) [chromium] › tests\e2e\market-monitor-trend-similarity.spec.ts:69:1 › 趋势大屏视觉相似度 >= 98%（对比禅道基准 preivew-after-1920）

    Error: 趋势大屏相似度 81.68% < 98%

    expect(received).toBeGreaterThanOrEqual(expected)

    Expected: >= 98
    Received:    81.67957923910305

      83 |   console.log(`[mm-trend-similarity] ${similarity.toFixed(2)}% (diff=${different}/${pixels})`)
      84 |   testInfo.attach('trend-diff', { body: PNG.sync.write(diff), contentType: 'image/png' })
    > 85 |   expect(similarity, `趋势大屏相似度 ${similarity.toFixed(2)}% < 98%`).toBeGreaterThanOrEqual(98)
         |                                                                 ^
      86 | })
      87 |
        at D:\repository\门户\zhi2-web-admin\tests\e2e\market-monitor-trend-similarity.spec.ts:85:65

  1 failed
    [chromium] › tests\e2e\market-monitor-trend-similarity.spec.ts:69:1 › 趋势大屏视觉相似度 >= 98%（对比禅道基准 preivew-after-1920）
  1 passed (13.4s)
[status: completed, exit code: 1]


<!-- MEMORY_FIELDS
{
  "event_name": "trend_similarity_failed",
  "goal": "Trend dashboard similarity failure",
  "summary": "On 2026-12-10, the market-monitor trend dashboard E2E visual similarity test failed at 81.68% similarity (diff 290855/1587600 pixels), below the required 98% threshold, when compared against the ZenTao task 3239 baseline image trend-1920.png; the structure test in the same run passed.",
  "ranges": "125-135",
  "source_extraction_id": "73e37e93b912405e9f57eb4f5035b42e",
  "version": 1,
  "memory_type": "events"
}
-->