# deploy-env（实体记录）
deploy-env 是用于多环境 dist 端口切换、注册表查询和后台自动登录的技能。

## 核心机制
- 一份 dist 按访问端口切换接口目标，同源且前端零环境感知；项目×环境二维，每项目独占端口段；切换环境等于换端口，零代码改动且零 nginx 重启。
- 端口规则是 `port = port_base + env_index`，local/dev/test/uat/prod 的索引依次为 0/1/2/3/4。
- 复现 bug 或接前端部署任务时第一步必须查 `query_env.py <project> <env>` 或看板 `/api/state`，取 `frontend_url`/`backend_gateway`/`login_user`/`login_selector`/`secret_ref_path`，禁止猜地址、账号、密码、端口或网关。

## 注册表与文件
- `registry.sqlite` 的 `projects` 表字段为 key/display_name/aliases/status，是项目身份唯一来源；看板分组和标题只读 display_name。
- `env_registry` 表字段包括 project_key/display_name/project/env/port/port_base/dist_root/backend_gateway/frontend_url/login_user/login_selector/secret_ref/status/updated_at，并以 `UNIQUE(project_key,env)` 和端口唯一索引约束。
- `env_accounts` 表字段包括 project_key/env/role/role_label/username/secret_ref/login_selector/sort_order，并以 `UNIQUE(project_key,env,role)` 支持一环境多角色。
- nginx 片段由 `gen_nginx_sites.ps1` 从注册表生成到 `D:\nginx\conf\env-sites\`，顶层 include 写入 `D:\nginx\conf\nginx.conf`，归档在 `D:\nginx\conf\sites-archive\`。

## 凭据与回写
- `secret_ref` 只存占位符，密码绝不入库；真实密码经 ov_privacy 解析后通过 `POST /api/secrets/inject` 注入看板进程内存，不落盘；未注入时 `/api/account/reveal` 返回 `need_reload`。
- `upsert_env.py` 幂等、无明文密码参数，可用 `--db` 或 `DEPLOY_ENV_DB` 指向临时副本；非密字段也可经看板 `POST /api/registry/upsert` 回写，env 仅限 local/dev/test/uat/prod，端口全局唯一。
- 用户在会话中指出部署信息有误（端口/网关/账号/环境/项目名）须当即回写；登录时用 `agent-browser` 打开 frontend_url，按 login_selector 填写 login_user 与解析出的密码并提交，切换环境只换 frontend_url 端口。
- Windows 下调 Python 子进程读中文前必须设 `PYTHONIOENCODING='utf-8'`；无 sqlite3 CLI，需用 `C:\Program Files\Python310\python.exe` 内置 sqlite3。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "技能/工具",
  "name": "deploy_env",
  "source_extraction_id": "ca06abf4b09e47a39fe5841cef3d10dd",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "技能/工具",
  "name": "deploy_env",
  "source_extraction_id": "ca06abf4b09e47a39fe5841cef3d10dd",
  "version": 1,
  "memory_type": "entities"
}
-->