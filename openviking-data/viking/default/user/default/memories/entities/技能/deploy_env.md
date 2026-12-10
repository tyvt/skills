# deploy-env 多环境部署查询技能
用于按项目×环境二维注册表查询部署连接信息；一份 dist 按访问端口切换接口目标，切环境即换端口。

## 注册表与端口
- `registry.sqlite`：`projects`（key/display_name/aliases/status）为项目身份唯一来源；`env_registry`（project_key/env/port/dist_root/backend_gateway/frontend_url/login_user/secret_ref/status）；`env_accounts`（一环境多角色账号）。
- `fdc-v3`（显示名「苏州市房地产监测V3」）含 6 个环境，8098 改挂 `fdc-v3/local-8098`；`榆林G bug6220` 归并到 `榆林G`（key=`yulin-g`）。
- 端口规则 `port = port_base + env_index`，local=0/dev=1/test=2/uat=3/prod=4；portal base=8090，fdc-v3 base=8100。
- nginx 片段在 `D:\nginx\conf\env-sites\*.conf`，由 `gen_nginx_sites.ps1` 从注册表生成，顶层 include 写进 `nginx.conf`。
- 密码不入库：`secret_ref` 只存占位符，经 ov_privacy 解析后由 `POST /api/secrets/inject` 注入看板进程内存，不落盘；显示走 `POST /api/account/reveal`，未注入返回 `need_reload`。

## 查询流程
- 设 `PYTHONIOENCODING=utf-8` 后运行 `& 'C:\Program Files\Python310\python.exe' 'D:\repository\skills\deploy-env\query_env.py' <project> <env>`，返回 UTF-8 JSON。
- `query_env.py` 只读注册表、按 project+env 精确取一行；查不到返回 error 且退出码 1；`login_user` 为空时 `password_resolved=false`、`password=null`，不返回假密码。
- bug 复现要地址/账号/密码时，第一步必查该面板（`query_env.py` 或看板 `/api/state`），取 `frontend_url`/`backend_gateway`/登录信息，不猜地址或键名。

<!-- MEMORY_FIELDS
{
  "category": "技能",
  "name": "deploy_env",
  "source_extraction_id": "caf71e933cf14baeab2038eb2f9d4e67",
  "version": 1,
  "memory_type": "entities"
}
-->