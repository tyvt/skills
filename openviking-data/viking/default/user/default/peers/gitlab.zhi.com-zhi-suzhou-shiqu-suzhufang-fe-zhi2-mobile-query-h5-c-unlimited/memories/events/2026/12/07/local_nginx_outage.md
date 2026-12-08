# Summary
On 2026-12-07, nginx serving the 防汛C端 local site at 127.0.0.1:8150 was down, returning ERR_CONNECTION_REFUSED in the browser; checks showed no nginx processes running and only TIME_WAIT sockets on ports 8150 and 8152, so the site was unavailable until restart.
# 2026-12-07 (Monday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]
✗ Navigation failed: net::ERR_CONNECTION_REFUSED
chrome-error://chromewebdata/
"{\"scripts\":[],\"axes\":[]}"

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: nginx at 8150 is down (`ERR_CONNECTION_REFUSED`). Let me check its status and restart if needed via the deploy-env skill.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]
8150:000
8152:000
=== nginx procs ===
=== listening ports ===
  TCP    127.0.0.1:8150         127.0.0.1:55171        TIME_WAIT       0
  TCP    127.0.0.1:8150         127.0.0.1:55193        TIME_WAIT       0
  TCP    127.0.0.1:8150         127.0.0.1:55200        TIME_WAIT       0
  TCP    127.0.0.1:8150         127.0.0.1:55201        TIME_WAIT       0
  TCP    127.0.0.1:8150         127.0.0.1:55202        TIME_WAIT       0
  TCP    127.0.0.1:8150         127.0.0.1:55203        TIME_WAIT       0
  TCP    127.0.0.1:8150         127.0.0.1:55205        TIME_WAIT       0
  TCP    127.0.0.1:8150         127.0.0.1:55547        TIME_WAIT       0
  TCP    127.0.0.1:8150         127.0.0.1:55939        TIME_WAIT       0
  TCP    127.0.0.1:8152         127.0.0.1:55170        TIME_WAIT       0

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: nginx is down (no process, only TIME_WAIT sockets). Let me load deploy skills to restart it properly.

<!-- MEMORY_FIELDS
{
  "event_name": "local_nginx_outage",
  "goal": "Diagnose local nginx outage",
  "summary": "On 2026-12-07, nginx serving the 防汛C端 local site at 127.0.0.1:8150 was down, returning ERR_CONNECTION_REFUSED in the browser; checks showed no nginx processes running and only TIME_WAIT sockets on ports 8150 and 8152, so the site was unavailable until restart.",
  "ranges": "0-8",
  "source_extraction_id": "dcf684b5a8e648868f0b98a784a5d6af",
  "version": 1,
  "memory_type": "events"
}
-->