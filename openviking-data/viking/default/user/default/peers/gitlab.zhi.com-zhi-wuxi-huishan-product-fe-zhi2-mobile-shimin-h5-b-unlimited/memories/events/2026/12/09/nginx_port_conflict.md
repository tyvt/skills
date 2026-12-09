# Summary
On 2026-12-09, the root cause of the 防汛C端 test page at http://localhost:8152 being stuck on '正在加载系统资源，请耐心等待' was identified as a port 8152 conflict: D:\nginx\conf\sites-enabled\泰兴G-test.conf loads before D:\nginx\conf\env-sites\防汛C端-test.conf because nginx.conf includes sites-enabled first, so nginx served the old 泰兴G build (index-sH1s42eK.js, build-time 2026/11/30) instead of 防汛C端's current build (index-CEBQBT0e.js). Per deploy-env troubleshooting rules, port-conflict configs are not archived or regenerated and require manual handling.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: [cwd: resolvedFrom="D:\\repository\\物业手持B端"; cwdSource="workingDirectory"]
=== all 8152 listeners in conf ===
D:/nginx/conf/sites-enabled/泰兴G-test.conf:5:    listen 8152;
D:/nginx/conf/sites-archive/泰兴G-test.conf:4:    listen 8152;
D:/nginx/conf/sites-archive/防汛C端-test.conf:4:    listen 8152;
D:/nginx/conf/env-sites/防汛C端-test.conf:4:    listen 8152;
D:/nginx/conf/backup/20261204_141443/泰兴G-test.conf:5:    listen 8152;
D:/nginx/conf/backup/20261202_145314/泰兴G-test.conf:5:    listen 8152;
D:/nginx/conf/backup/20261202_145159/泰兴G-test.conf:5:    listen 8152;
D:/nginx/conf/backup/20261202_142820/泰兴G-test.conf:5:    listen 8152;
D:/nginx/conf/backup/20261202_133751/泰兴G-test.conf:5:    listen 8152;
D:/nginx/conf/backup/20261202_115935/泰兴G-test.conf:5:    listen 8152;
D:/nginx/conf/backup/20261127_175246/泰兴G-test.conf:5:    listen 8152;
D:/nginx/conf/backup/20261127_175031/泰兴G-test.conf:5:    listen 8152;
D:/nginx/conf/backup/20261127_173243/泰兴G-test.conf:5:    listen 8152;
D:/nginx/conf/backup/20261127_172601/泰兴G-test.conf:5:    listen 8152;
D:/nginx/conf/backup/20261127_172501/泰兴G-test.conf:5:    listen 8152;
D:/nginx/conf/backup/20261127_162246/泰兴G-test.conf:5:    listen 8152;
D:/nginx/conf/backup/20261127_162147/泰兴G-test.conf:5:    listen 8152;
D:/nginx/conf/backup/20261127_162125/泰兴G-test.conf:5:    listen 8152;
D:/nginx/conf/backup/20261127_115227/泰兴G-test.conf:5:    listen 8152;
D:/nginx/conf/backup/20261124_174710/泰兴G-test.conf:5:    listen 8152;
D:/nginx/conf/backup/20261124_173825/泰兴G-test.conf:5:    listen 8152;
D:/nginx/conf/backup/20261124_172822/泰兴G-test.conf:5:    listen 8152;
=== nginx.conf includes ===
11:    include mime.types;
49:    include sites-enabled/*.conf;
50:    include D:/nginx/conf/env-sites/*.conf;
51:    include conf.d/*.conf;
55:	include streams-enabled/*.conf;
=== who listens 8152 ===
  TCP    0.0.0.0:8152           0.0.0.0:0              LISTENING       34628
  TCP    127.0.0.1:8152         127.0.0.1:52773        FIN_WAIT_2      29436
  TCP    127.0.0.1:8152         127.0.0.1:52775        FIN_WAIT_2      29436
  TCP    127.0.0.1:8152         127.0.0.1:52777        FIN_WAIT_2      29436
  TCP    127.0.0.1:8152         127.0.0.1:52779        FIN_WAIT_2      29436
  TCP    127.0.0.1:8152         127.0.0.1:52782        FIN_WAIT_2      29436
  TCP    127.0.0.1:8152         127.0.0.1:52783        FIN_WAIT_2      29436
  TCP    127.0.0.1:8152         127.0.0.1:53195        TIME_WAIT       0
  TCP    127.0.0.1:8152         127.0.0.1:53781        TIME_WAIT       0
  TCP    127.0.0.1:8152         127.0.0.1:54200        TIME_WAIT       0

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: Root cause found: two configs bind 8152 — `sites-enabled/泰兴G-test.conf` (loaded first, line 49) and `env-sites/防汛C端-test.conf` (line 50). nginx uses the first `server{}` for the port — 泰兴G serves the old build. This is exactly the "看板异常必加载 deploy-env 排障节" case. Let me load that section.
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: [cwd: resolvedFrom="D:\\repository\\物业手持B端"; cwdSource="workingDirectory"]
12:  - `projects` 表：`key/display_name/aliases/status` —— 项目身份唯一来源，`display_name` 为治理后的干净显示名（看板分组/标题只读它，不再从 dist 目录名推导）。
52:- **agent 接前端部署任务时，第一步查注册表**（`query_env.py <project> <env>` 或看板 `/api/state`），直接用返回的 `frontend_url`/`backend_gateway`；禁止猜端口、禁止手改 `D:\nginx\conf\sites-enabled\*.conf`。
54:- 收敛：`pwsh -File sync.ps1`（备份→生成片段→冲突感知归档→`nginx -t` 门禁→reload→退化探活回滚）；负向测试加 `-SimulateBadFragment`。
55:- 端口冲突 conf 一律不归档、不重生成，只在 events 记待人工；密码仍不入库，token 落 `dashboard/.token`（gitignore）。
57:## 看板排障与注册表治理（P0，避免假「缺 conf」与异网关注册）
58:- **多环境 conf 真路径**：注册表生成的片段在 `D:\nginx\conf\env-sites\{项目显示名}-{env}.conf`（`gen_nginx_sites.ps1`）；legacy 单文件仍在 `sites-enabled\{项目}.conf`。看板 nginx 三态由 `dashboard/api.py` 的 `conf_path_for` 解析：先 `env-sites`，再按 `display_name` / `project` / `project_key` 与 **listen 端口** 回退；`project_key`（如 `suzhufang-g`）与中文文件名不一致时，不得只靠 `project_key+.conf` 判缺。

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "nginx_port_conflict",
  "goal": "Diagnose test environment loading failure",
  "summary": "On 2026-12-09, the root cause of the 防汛C端 test page at http://localhost:8152 being stuck on '正在加载系统资源，请耐心等待' was identified as a port 8152 conflict: D:\\nginx\\conf\\sites-enabled\\泰兴G-test.conf loads before D:\\nginx\\conf\\env-sites\\防汛C端-test.conf because nginx.conf includes sites-enabled first, so nginx served the old 泰兴G build (index-sH1s42eK.js, build-time 2026/11/30) instead of 防汛C端's current build (index-CEBQBT0e.js). Per deploy-env troubleshooting rules, port-conflict configs are not archived or regenerated and require manual handling.",
  "ranges": "104-129",
  "source_extraction_id": "97699780dbd6419ca0f084ea0aeaa943",
  "version": 1,
  "memory_type": "events"
}
-->