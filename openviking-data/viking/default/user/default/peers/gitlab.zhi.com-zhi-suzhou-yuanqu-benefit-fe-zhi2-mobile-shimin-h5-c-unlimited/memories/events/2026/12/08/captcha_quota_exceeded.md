# Summary
On 2026-12-08, the solve-captcha gateway returned HTTP 429 insufficient_quota because WorkBuddy AI usage exceeded the frequency limit; the quota was due to reset at 2026-12-09 11:26:04 UTC+8, the error advised not asking again before 2026-12-09 11:26 UTC+8 and suggested switching models as an alternative.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
[solve-captcha] gateway HTTP 429: {"error":{"code":"insufficient_quota","message":"WorkBuddy AI: usage exceeds frequency limit, but don't worry, your usage will reset at 2026-12-09 11:26:04 UTC+8, alternatively, you can switch to the other models to continue using it. (out of its allowance: not asked again before Dec 9 11:26 UTC+8)"

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "captcha_quota_exceeded",
  "goal": "Record captcha gateway rate limit",
  "summary": "On 2026-12-08, the solve-captcha gateway returned HTTP 429 insufficient_quota because WorkBuddy AI usage exceeded the frequency limit; the quota was due to reset at 2026-12-09 11:26:04 UTC+8, the error advised not asking again before 2026-12-09 11:26 UTC+8 and suggested switching models as an alternative.",
  "ranges": "5",
  "source_extraction_id": "5f02b908959748cc999649fd4409fe54",
  "version": 1,
  "memory_type": "events"
}
-->