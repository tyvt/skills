# deploy-env 看板
deploy-env 看板是本机部署状态查询、注册表治理和凭据注入的本地服务。

## 启动与状态
- 看板由计划任务 `deploy-env-dashboard` 开机静默自启；手动兜底为 `python dashboard/api.py`，绑定 127.0.0.1:18098，占用退 18099，均占中止。
- 页面为 `http://127.0.0.1:18098/`，状态 JSON 为 `/api/state`；看板显示 nginx 命中/空 conf/缺 conf、前后端探活和最近事件，最近事件来自 `deploy_events` 表。
- 五环境固定槽位为本地/公司开发/公司测试/客户测试/生产，未部署置灰；nginx UI 已下线，站点 conf 由本仓脚本维护。

## 路径与排障
- 多环境 conf 真路径为 `D:\nginx\conf\env-sites\{项目显示名}-{env}.conf`，legacy 单文件仍在 `sites-enabled\{项目}.conf`；`conf_path_for` 先查 env-sites，再按 display_name/project/project_key 与 listen 端口回退。
- 大面积“缺 conf”先确认 env-sites 对应 conf 存在且非 0 字节，再运行 `selftest_dashboard.py`；仍异常查 `nginx_conf` 字段与端口，禁止手改 `sites-enabled` 冒充多环境。
- 本地 nginx 代理应以 local（含 `local-*`）环境的 `backend_gateway` 为准；无 local 登记的项目，面板不应保留 dev/test/uat/prod 远程公司网关行。

## 治理与测试
- `prune_mismatched_gw_envs.py` 默认 dry-run：无 local 则删该项目全部非 local 环境，有 local 则删 `backend_gateway` 归一化后不一致的非 local；`--apply` 自动备份 `registry.sqlite.bak-prune-gw-*`。
- 删行后运行 `pwsh -File gen_nginx_sites.ps1` 或 `sync.ps1`；`sync.ps1` 流程为备份、生成片段、冲突感知归档、`nginx -t` 门禁、reload、退化探活回滚，端口冲突只记 events 待人工。
- `selftest.py` 与 `selftest_dashboard.py` 分别校验查询与看板；看板本地鉴权 token 落在 `dashboard/.token`（gitignore）。
- Windows nginx 不在 PATH，`nginx -t` 正确测法是把 conf 复制到 TEMP 纯 ASCII 路径并外包 `http{}` 骨架，再用 `nginx -p D:\nginx -c <wrap> -t`；nginx 位于 `D:\nginx\nginx.exe`（v1.27.0），两项目 `deploy/nginx.conf` 已实测 `test is successful`。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "技能组件",
  "name": "deploy_env_dashboard",
  "source_extraction_id": "ca06abf4b09e47a39fe5841cef3d10dd",
  "version": 1,
  "memory_type": "entities"
}
-->