
- 生成的多环境片段位于 D:\nginx\conf\env-sites\{project display name}-{env}.conf（由 gen_nginx_sites.ps1 生成）；旧的单文件 conf 仍在 sites-enabled\{project}.conf 下。
- dashboard/api.py 中的看板 nginx 三态解析（conf_path_for）先查 env-sites，再依次按 display_name、project、project_key 和监听端口回退；当 project_key 与中文文件名不同时，不能仅凭 project_key + .conf 就判定 conf 缺失。
- 出现大面积「缺少 conf」时，先确认磁盘上匹配的、非零的 env-sites conf，再运行含 conf-path-env-sites 的 selftest_dashboard.py；若仍异常，检查注册表中的 nginx_conf 字段与端口。
- 不要手改 sites-enabled 来伪造多环境 conf。
- 本地 nginx 代理网关应遵循 local 环境的 backend_gateway，包括 local-*；若某项目没有 local 注册，看板不应保留 dev/test/uat/prod 的远程公司网关行。
- 清理不匹配的网关时先 dry run：先 $env:PYTHONIOENCODING='utf-8'，再 & 'C:\Program Files\Python310\python.exe' 'D:\repository\skills\deploy-env\prune_mismatched_gw_envs.py'；默认打印待删行（无 local 时：所有非 local 行；有 local 时：规范化 backend_gateway 不同的非 local 行）。
- 确认后才加 --apply（自动备份 registry.sqlite.bak-prune-gw-*）；删行后运行 pwsh -File gen_nginx_sites.ps1 或 sync.ps1，并刷新 /api/state。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "user": "Owner",
  "topic": "dashboard_troubleshooting",
  "source_extraction_id": "4d8aa8ee0e8343f7b01c92abb7a2732b",
  "version": 1,
  "memory_type": "preferences"
}
-->