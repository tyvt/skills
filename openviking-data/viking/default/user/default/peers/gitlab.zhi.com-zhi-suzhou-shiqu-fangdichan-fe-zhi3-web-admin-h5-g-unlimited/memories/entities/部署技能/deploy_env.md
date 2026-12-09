# deploy-env 多环境部署查询与登录技能
deploy-env 通过一份 dist 按访问端口切接口目标，以同源方式让前端零环境感知，并用项目×环境二维端口段支持换端口切换环境。

## 架构与端口
- 一份 dist 按访问端口切接口目标（同源、前端零环境感知）。
- 项目×环境二维，每项目独占端口段；切换环境＝换端口，零代码改动、零 nginx 重启。
- 端口规则：`port = port_base + env_index`，`local=0/dev=1/test=2/uat=3/prod=4`。
- portal：base=8090，对应 8090/8091/8092/8093/8094。
- fdc-v3：base=8100，对应 8100/8101/8102/8103/8104。

## 注册表与归并
- `registry.sqlite` 的 `projects` 表字段为 `key/display_name/aliases/status`，是项目身份唯一来源；`display_name` 为治理后的干净显示名，看板分组/标题只读它，不从 dist 目录名推导。
- `env_registry` 表字段为 `project_key/display_name/project/env/port/port_base/dist_root/backend_gateway/frontend_url/login_user/login_selector/secret_ref/status/updated_at`，有 `UNIQUE(project_key,env)` 与 port 唯一索引，`project_key→projects.key`。
- `env_accounts` 表字段为 `project_key/env/role/role_label/username/secret_ref/login_selector/sort_order`，有 `UNIQUE(project_key,env,role)`，支持一环境多角色。
- `fdc-v3`（display=苏州市房地产监测V3）含 6 个 env；其中 8098 原 `苏州市房地产监测V3/local` 改挂 `fdc-v3/local-8098` 以保留站点。
- `榆林G bug6220` 归并为 `榆林G`（key=`yulin-g`）；`migrate_projects.py` 具备幂等、备份、审计能力。

## 配置与账号安全
- `D:\nginx\conf\env-sites\*.conf` 由 `gen_nginx_sites.ps1` 从注册表生成，每个 project×env 一个 `server{}`；顶层 include 写入 `D:\nginx\conf\nginx.conf`，配置不放在本仓项目目录内。
- 归档片段在 `D:\nginx\conf\sites-archive\`。
- 密码绝不入库：`secret_ref` 只存占位符；单环境账号用 `{{ov_privacy:deploy_env/<project>/<env>/password}}`，多角色账号用 `{{ov_privacy:deploy_env/<project_key>/<env>/<role>/password}}`。
- 真实密码由 agent 经 `ov_privacy` 解析后，通过 `POST /api/secrets/inject` 注入看板进程内存，采用本地+token+白名单鉴权且不落盘。
- 看板默认显示 `****`，点击“显示”经 `POST /api/account/reveal` 取明文；未注入时返回 `need_reload`。

## 查询与复现
- 技能资源基目录为 `C:\Users\Administrator\.dsh\skills\deploy-env`；相对路径按该目录解析，引用资源只按需加载；查询先设置 `$env:PYTHONIOENCODING='utf-8'`，再执行 `& 'C:\Program Files\Python310\python.exe' 'D:\repository\skills\deploy-env\query_env.py' <project> <env>`。
- 查询结果返回 UTF-8 JSON，包含 `port/frontend_url/backend_gateway/login_user/secret_ref/secret_ref_path/password_resolved/password`。
- `query_env.py` 只读注册表，按 `project`+`env` 精确取一行；查不到返回 `{"error": ...}` 且退出码 1。
- `resolve_password()` 只从 `secret_ref` 解析隐私路径 `deploy_env/<project>/<env>/password`；本轮 `login_user` 为空时 `password_resolved=false`、`password=null`，不返回假密码。
- 凡 bug 复现需要地址、账号、密码，第一步必须查面板：`query_env.py <project> <env>` 或看板 `/api/state`，获取 `frontend_url`、`backend_gateway`、`login_user` 等连接信息，禁止猜测地址、账号、密码。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "部署技能",
  "name": "deploy_env",
  "source_extraction_id": "7038e937489440998cbf41dec0000c50",
  "version": 1,
  "memory_type": "entities"
}
-->