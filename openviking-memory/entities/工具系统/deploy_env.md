# deploy-env（多环境部署查询与登录）
deploy-env 通过一份 dist 按访问端口切换接口目标，实现前端零环境感知；切换环境即换端口，零代码改动、零 nginx 重启。

## 注册表与端口
- `registry.sqlite` 的 `projects` 表（`key/display_name/aliases/status`）是项目身份唯一来源，`display_name` 为治理后的干净显示名（看板分组/标题只读它）。
- `env_registry` 表含 `project_key/display_name/project/env/port/port_base/dist_root/backend_gateway/frontend_url/login_user/login_selector/secret_ref/status/updated_at`，`UNIQUE(project_key,env)` 且 port 唯一索引，`project_key→projects.key`。
- `env_accounts` 表含 `project_key/env/role/role_label/username/secret_ref/login_selector/sort_order`，`UNIQUE(project_key,env,role)`，一环境多角色。
- 去重归并：`fdc-v3`（display=苏州市房地产监测V3）含 6 env，8098 原 `苏州市房地产监测V3/local` 改挂 `fdc-v3/local-8098` 保留站点；`榆林G bug6220` 改挂 `榆林G`（key=`yulin-g`）。
- `port = port_base + env_index`，local=0/dev=1/test=2/uat=3/prod=4；portal base=8090→8090/8091/8092/8093/8094，fdc-v3 base=8100→8100/8101/8102/8103/8104。

## 配置与密码
- `D:\nginx\conf\env-sites\*.conf` 由 `gen_nginx_sites.ps1` 从注册表生成，每 project×env 一个 `server{}`，顶层 include 进 `D:\nginx\conf\nginx.conf`（不放项目目录内），归档在 `D:\nginx\conf\sites-archive\`。
- 密码绝不入库：`secret_ref` 只存占位符，单环境 `{{ov_privacy:deploy_env/<project>/<env>/password}}`，多角色 `{{ov_privacy:deploy_env/<project_key>/<env>/<role>/password}}`；真实密码经 ov_privacy 解析后 `POST /api/secrets/inject` 注入看板内存不落盘，默认 `****`，点显示经 `POST /api/account/reveal` 取明文，未注入返回 `need_reload`。
- 迁移脚本 `migrate_projects.py`（幂等+备份+审计）。

## 查询与复现
- 查询返回 UTF-8 JSON（port/frontend_url/backend_gateway/login_user/secret_ref/secret_ref_path/password_resolved/password）：设 `PYTHONIOENCODING='utf-8'` 后用 `C:\Program Files\Python310\python.exe` 执行 `D:\repository\skills\deploy-env\query_env.py <project> <env>`。
- `query_env.py` 只读注册表按 project+env 精确取一行，查不到返回 `{"error":...}` 且退出码 1；`resolve_password()` 仅从 secret_ref 解析隐私路径 `deploy_env/<project>/<env>/password`，`login_user` 空则 `password_resolved=false`、`password=null`，不返回假密码。
- bug 复现需地址/账号/密码时第一步必查面板：`query_env.py <project> <env>` 或看板 `/api/state`，取 frontend_url/backend_gateway/登录信息，禁猜。


<!-- MEMORY_FIELDS
{
  "category": "工具系统",
  "name": "deploy_env",
  "source_extraction_id": "9f42b64ff4674efd81f37134bde60c21",
  "version": 1,
  "memory_type": "entities"
}
-->