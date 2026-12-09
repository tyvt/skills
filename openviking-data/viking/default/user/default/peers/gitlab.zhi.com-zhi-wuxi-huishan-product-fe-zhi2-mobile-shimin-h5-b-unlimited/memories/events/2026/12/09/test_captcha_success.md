# Summary
On 2026-12-09, the test environment 8182 captcha endpoint returned HTTP 200 with a 4,113-byte JSON response containing a base64 JPEG image and success code 200.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: [cwd: resolvedFrom="D:\\repository\\物业手持B端"; cwdSource="workingDirectory"]
=== test env 8182 captcha ===
HTTP=200 size=4113
{"msg":"操作成功","code":200,"data":"/9j/4AAQSkZJRgABAgAAAQABAAD/2wBDAAgGBgcGBQgHBwcJCQgKDBQNDAsLDBkSEw8UHRofHh0aHBwgJC4nICIsIxwcKDcpLDAxNDQ0Hyc5PTgyPC4zNDL/2wBDAQkJCQwLDBgNDRgyIRwhMjIyMjIyMjIyMjI
=== local gw 8080 ===
HTTP=000
=== flood test 8152 captcha ===
HTTP=401

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "test_captcha_success",
  "goal": "Verify test captcha",
  "summary": "On 2026-12-09, the test environment 8182 captcha endpoint returned HTTP 200 with a 4,113-byte JSON response containing a base64 JPEG image and success code 200.",
  "ranges": "21-22",
  "source_extraction_id": "30c00044c7634214b9a43c8954ce37d9",
  "version": 1,
  "memory_type": "events"
}
-->