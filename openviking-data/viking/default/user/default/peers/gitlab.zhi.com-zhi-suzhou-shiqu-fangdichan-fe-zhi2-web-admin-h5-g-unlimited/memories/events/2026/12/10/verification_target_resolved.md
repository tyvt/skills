# Summary
On 2026-12-10, the frontend verification target for the fresh D:/repository/门户/dist build was resolved to portal prod at http://localhost:8094, not fdc-v3 prod at http://localhost:8104, because port 8104 served stale D:/repository/苏州市房地产监测V3/dist artifacts dated 2026/12/9 while portal-prod.conf served the fresh workspace dist on 8094; HTTP probes returned 200 for both ports.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: {
  "project": "fdc-v3",
  "env": "prod",
  "port": 8104,
  "port_base": 8100,
  "dist_root": "D:/repository/苏州市房地产监测V3/dist",
  "backend_gateway": "http://127.0.0.1:8080",
  "frontend_url": "http://localhost:8104",
  "login_user": "",
  "login_selector": "{}",
  "secret_ref": "",
  "status": "enabled",
  "password_resolved": false,
  "password": [REDACTED],
  "secret_ref_path": null,
  "resolve_note": "secret_ref 格式非法，未解析"
}
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: The deploy panel says `dist_root = D:/repository/苏州市房地产监测V3/dist`, but my build wrote to `D:\repository\门户\dist`. I need to resolve this path mismatch before verifying — let me check whether they're the same location (junction) and what nginx port 8104 actually serves.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: A attrs: Directory
B exists: True
B attrs: Directory
A dist index: 12/10/2026 13:58:29
---nginx 8104---

Path                                     Line
----                                     ----
D:\nginx\conf\env-sites\fdc-v3-prod.conf # project=fdc-v3  env=prod  port=8104  gateway=http://127.0.0.1:8080
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: Two distinct directories. Let me read the nginx conf to see which `root` port 8104 serves, and compare the two dist folders.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: listen 8104;
    server_name _;
    root "D:/repository/苏州市房地产监测V3/dist";
---B dist index---

Date        : 2026/12/9 0:00:00
Day         : 9
DayOfWeek   : Wednesday
DayOfYear   : 343
Hour        : 15
Kind        : Local
Millisecond : 500
Microsecond : 588
Nanosecond  : 600
Minute      : 7
Month       : 12
Second      : 40
Ticks       : 639324256605005886
TimeOfDay   : 15:07:40.5005886
Year        : 2026
DateTime    : 2026年12月9日 15:07:40
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: Mismatch found: port 8104 serves `苏州市房地产监测V3/dist` (stale, 12/9), but my build wrote to `门户/dist` (fresh). Verifying at 8104 would show old code. Let me find the registration that actually serves the `门户` workspace dist.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: {
  "project": "portal",
  "env": "prod",
  "port": 8094,
  "port_base": 8090,
  "dist_root": "D:/repository/门户/dist",
  "backend_gateway": "http://192.168.1.199:8081",
  "frontend_url": "http://localhost:8094",
  "login_user": "",
  "login_selector": "{}",
  "secret_ref": "",
  "status": "enabled",
  "password_resolved": false,
  "password": [REDACTED],
  "secret_ref_path": null,
  "resolve_note": "secret_ref 格式非法，未解析"
}
===custom query===
[stderr]
  File "<string>", line 1
    import sqlite3; c=sqlite3.connect(r'D:\repository\skills\deploy-env\registry.sqlite'); [print(r) for r in c.execute(\
                                                                                                                       ^
SyntaxError: '(' was never closed
[exit code: 1]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: Found the correct registration: `portal prod` = port 8094, serving `D:/repository/门户/dist` — my fresh build. The handoff pointed to `fdc-v3:8104`, but that serves a different, stale dist. Document conflicts with the actual serving path here; I'll use 8094 (the real home of this workspace's build) and note it. Let me confirm nginx 8094's root and load the browser core guide.
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: Path                                     Line
----                                     ----
D:\nginx\conf\env-sites\portal-prod.conf # project=portal  env=prod  port=8094  gateway=http://192.168.1.199:8081
---listening---
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: Neither port shows as listening. Let me check nginx status, the portal-prod conf root, and probe the URLs directly.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: listen 8094;
    root "D:/repository/门户/dist";
---nginx proc---

Id          : 19360
ProcessName : nginx

Id          : 38820
ProcessName : nginx

---probe 8094---
8094 status=200 len=3925
---probe 8104---
8104 status=200 len=5099
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: Confirmed: port 8094 serves `D:/repository/门户/dist` (my fresh build), 8104 serves the stale other project. I'll verify at 8094. Setting up browser session and opening the page at 1920×1080.

<!-- MEMORY_FIELDS
{
  "event_name": "verification_target_resolved",
  "goal": "Resolve frontend verification target",
  "summary": "On 2026-12-10, the frontend verification target for the fresh D:/repository/门户/dist build was resolved to portal prod at http://localhost:8094, not fdc-v3 prod at http://localhost:8104, because port 8104 served stale D:/repository/苏州市房地产监测V3/dist artifacts dated 2026/12/9 while portal-prod.conf served the fresh workspace dist on 8094; HTTP probes returned 200 for both ports.",
  "ranges": "39-41,61-75,97-101",
  "source_extraction_id": "3c816f58d79646ceb6a11c41e0550a4c",
  "version": 1,
  "memory_type": "events"
}
-->