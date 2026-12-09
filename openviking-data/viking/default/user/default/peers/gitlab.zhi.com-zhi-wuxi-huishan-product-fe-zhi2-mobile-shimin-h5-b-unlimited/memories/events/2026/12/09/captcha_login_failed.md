# Summary
On 2026-12-09, the HTTP captcha-login run completed one round with five failed attempts: attempts 1, 4, and 5 got code 404 service not found, and attempts 2 and 3 got code 500 captcha error.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: [cwd: resolvedFrom="D:\\repository\\物业手持B端"; cwdSource="workingDirectory"]
{"total":1,"ok":0,"rate":0,"rounds":[{"round":1,"login":{"ok":false,"attempts":5,"errs":["attempt1: no token ({\"code\":404,\"msg\":\"服务未找到\"})","attempt2: no token ({\"code\":500,\"msg\":\"验证码错误\"})","attempt3: no token ({\"code\":500,\"msg\":\"验证码错误\"})","attempt4: no token ({\"code\":404,\"msg\":\"服务未找到\"})","attempt5: no token ({\"code\":404,\"msg\":\"服务未找到\"})"]},"ms":19634}]}

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "captcha_login_failed",
  "goal": "Test captcha login",
  "summary": "On 2026-12-09, the HTTP captcha-login run completed one round with five failed attempts: attempts 1, 4, and 5 got code 404 service not found, and attempts 2 and 3 got code 500 captcha error.",
  "ranges": "63",
  "source_extraction_id": "30c00044c7634214b9a43c8954ce37d9",
  "version": 1,
  "memory_type": "events"
}
-->