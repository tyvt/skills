# Deploy Env 技能
deploy-env 是多环境部署查询与登录技能，用一份 dist 按访问端口切换接口目标，实现同源和前端零环境感知。

## 架构与数据
- 项目与环境构成二维体系，每个项目独占端口段；切换环境只需换端口，做到零代码改动、零 nginx 重启。
- `registry.sqlite` 的 `projects` 表字段为 `key/display_name/aliases/status`，是项目身份唯一来源；`display_name` 是治理后的干净显示名，看板分组和标题只读它，不再从 dist 目录名推导。
- `env_registry` 表字段为 `project_key/display_name/project/env/port/port_base/dist_root/backend_gateway/frontend_url/login_user/login_selector/secret_ref/status/updated_at`，具有 `UNIQUE(project_key,env)` 和 port 唯一索引，`project_key` 指向 `projects.key`。
- `env_accounts` 表字段为 `project_key/env/role/role_label/username/secret_ref/login_selector/sort_order`，具有 `UNIQUE(project_key,env,role)`，一个环境可有多个角色。
- 去重归并规则：`fdc-v3`（display=苏州市房地产监测V3）含 6 env，8098 原 `苏州市房地产监测V3/local` 改挂 `fdc-v3/local-8098` 保留站点；`榆林G bug6220` 归并为 `榆林G`（key=`yulin-g`）。

## 端口与配置
- 端口规则为 `port = port_base + env_index`，其中 `local=0`、`dev=1`、`test=2`、`uat=3`、`prod=4`。
- `portal` 的 `port_base=8090`，端口为 8090、8091、8092、8093、8094；`fdc-v3` 的 `port_base=8100`，端口为 8100、8101、8102、8103、8104。
- `D:\nginx\conf\env-sites\*.conf` 是 `gen_nginx_sites.ps1` 从注册表生成的 nginx 片段，每个 project×env 对应一个 `server{}`；顶层 include 写入 `D:\nginx\conf\nginx.conf`，不把配置放在本仓项目目录内，归档片段在 `D:\nginx\conf\sites-archive\`。
- 密码绝不入库：`secret_ref` 只存占位符；单环境账号使用 `{{ov_privacy:deploy_env/<project>/<env>/password}}`，多角色账号使用 `{{ov_privacy:deploy_env/<project_key>/<env>/<role>/password}}`。
- 真实密码由 agent 经 `ov_privacy` 解析后通过 `POST /api/secrets/inject` 注入看板进程内存（本地+token+白名单鉴权），不落盘；看板默认显示 `****`，点“显示”经 `POST /api/account/reveal` 取明文，未注入返回 `need_reload`。`migrate_projects.py` 幂等并带备份和审计。

## 查询流程
- 查询后端返回 UTF-8 JSON，字段包括 `port/frontend_url/backend_gateway/login_user/secret_ref/secret_ref_path/password_resolved/password`。
- 查询命令为设置 `$env:PYTHONIOENCODING='utf-8'` 后运行 `& 'C:\Program Files\Python310\python.exe' 'D:\repository\skills\deploy-env\query_env.py' <project> <env>`。
- `query_env.py` 只读注册表并按 `project`+`env` 精确取一行；查不到时返回 `{"error": ...}` 且退出码 1。
- `resolve_password()` 仅从 `secret_ref` 解析隐私路径 `deploy_env/<project>/<env>/password`；本轮 `login_user` 为空时返回 `password_resolved=false`、`password=null`，不返回假密码。

## 复现流程
- 凡 bug 复现需要地址、账号、密码，第一步必须查部署面板：`query_env.py <project> <env>` 或看板 `/api/state`，取 `frontend_url`/`backend_gateway`/`login_user` 等连接信息，禁止猜地址、账号、密码。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "技能",
  "name": "deploy_env_skill",
  "source_extraction_id": "f901a14a5c5f4b4c91d11db6b599c32d",
  "version": 1,
  "memory_type": "entities"
}
-->