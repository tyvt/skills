# Suzhou Flood-Prevention C-End Dev Environment and Org Login
The zhi2-mobile-query-h5-c C-end app is served locally by nginx on 8150 with service-expand on 9610; the org account logs in through the org-login tab.

## Services and Ports
- The C-end site is served by nginx on 8150; nginx fragments are regenerated from the registry so the gateway points to the company dev gateway with a Host header
- service-expand is a Spring Boot jar on 9610 started with Java 8, registering with dev-nacos at 192.168.1.129:9610
- An environment reset kills local service-expand and its nacos heartbeat, making the company dev gateway return "service not found"; restart the jar with the fixed hop1 command

## nginx Reload on Windows
- On Windows, "nginx -s reload" fails with OpenEvent ngx_reload_<PID> failed (signal event not found)
- Use a clean stop-and-start, launching nginx as an independent process via PowerShell Start-Process rather than a foreground job plus job_kill; keep launch scripts in a temp directory
- Under PowerShell 5.1, pass Chinese paths via environment variables to avoid UTF-8 being read as GBK

## Org Login and Captcha
- The C-end login page has user-login and org-login tabs; the org account Huadan uses the org-login tab
- The three inputs are [0] username, [1] password, [2] captcha; the captcha image is the data URL at img[5]
- The captcha is single-use per uuid: after a failed submit, refresh and re-read, since reusing an old code returns "captcha error"
- Use type rather than fill for the uni-app captcha field; when the recognizer gateway is down, read the image directly or via vision
- Successful login redirects to #/pages/home/index

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "technical_pattern",
  "name": "query_h5_env",
  "source_extraction_id": "c21933c380524449915cab577a803374",
  "version": 1,
  "memory_type": "entities"
}
-->