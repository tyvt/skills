# deploy-env 多环境部署查询与登录
deploy-env 用一份 `dist` 按访问端口切接口目标，实现同源、前端零环境感知和项目×环境二维部署。

## 定位与注册表
- 基目录 `C:\Users\Administrator\.dsh\skills\deploy-env`；相对资源按此解析、按需加载；每项目独占端口段，切换环境＝换端口，零代码改动、零 nginx 重启。
- `registry.sqlite` 的 `projects` 表字段 `key/display_name/aliases/status`；`projects.key` 是项目身份唯一来源，`display_name` 为治理后干净显示名，看板分组/标题只读它、不从 dist 目录名推导。
- `env_registry` 表字段 `project_key/display_name/project/env/port/port_base/dist_root/backend_gateway/frontend_url/login_user/login_selector/secret_ref/status/updated_at`；`UNIQUE(project_key,env)`、port 唯一索引，`project_key→projects.key`。
- `env_accounts` 表字段 `project_key/env/role/role_label/username/secret_ref/login_selector/sort_order`；`UNIQUE(project_key,env,role)`，一环境多角色。
- 去重归并：`fdc-v3`（display=苏州市房地产监测V3）含 6 env，8098 原 `苏州市房地产监测V3/local` 改挂 `fdc-v3/local-8098` 保留站点；`榆林G bug6220`→`榆林G`（key=`yulin-g`）；`migrate_projects.py` 幂等并带备份与审计。

## 端口与站点配置
- `port = port_base + env_index`，`local=0/dev=1/test=2/uat=3/prod=4`；portal base=8090→8090/8091/8092/8093/8094，fdc-v3 base=8100→8100/8101/8102/8103/8104。
- `D:\nginx\conf\env-sites\*.conf` 由 `gen_nginx_sites.ps1` 按注册表生成，每 project×env 一个 `server{}`；顶层 include 写入 `D:\nginx\conf\nginx.conf`，配置不放在本仓项目目录内；归档片段在 `D:\nginx\conf\sites-archive\`。

## 查询流程
- 查询命令：设 `$env:PYTHONIOENCODING='utf-8'` 后运行 `& 'C:\Program Files\Python310\python.exe' 'D:\repository\skills\deploy-env\query_env.py' <project> <env>`；简写 `PYTHONIOENCODING=utf-8 python D:/repository/skills/deploy-env/query_env.py <project> <env>`。
- `query_env.py` 只读注册表，按 `project`+`env` 精确取一行；查不到返回 `{"error": ...}` 且退出码 1；返回 UTF-8 JSON 含 port/frontend_url/backend_gateway/login_user/secret_ref/secret_ref_path/password_resolved/password。
- `resolve_password()` 仅从 `secret_ref` 解析隐私路径 `deploy_env/<project>/<env>/password`；`login_user` 空时返回 `password_resolved=false`、`password=null`，不返回假密码；`secret_ref` 格式非法在 `resolve_note` 报告（2026-12-11 查 suzhou-lease-h5/local 提示"secret_ref 格式非法，未解析"）。

## 密码与复现约束
- 密码绝不入库：`secret_ref` 只存占位符；单环境账号 `{{ov_privacy:deploy_env/<project>/<env>/password}}`，多角色账号 `{{ov_privacy:deploy_env/<project_key>/<env>/<role>/password}}`；隐私凭据引用格式 `{{ov_privacy:default:viking://~/privacy/credential/<target_key>#/values/<field>}}`（如 suzhou-lease-h5-local-cend-login 的 password/username）。
- 真实密码由 agent 经 ov_privacy 解析，经 `POST /api/secrets/inject` 注入看板进程内存（本地+token+白名单鉴权），不落盘。
- 2026-12-11 确认：看板 API 绑定 127.0.0.1，优先端口 18098、回退 18099（8098/8099 被 legacy nginx 占用而避开）；所有 POST 端点要求本机来源 + `X-Auth-Token`（与 dashboard/.token 匹配，token 由 get_token() 以 'x' 模式创建）。
- `POST /api/secrets/inject` 需 project_key/env/role/password 四字段，先校验三元组命中 env_accounts，再更新 password_plain 与 _SECRET_CACHE，成功返回 `{"ok": true, "injected": true}`；`POST /api/account/reveal` 从 DB password_plain 或 _SECRET_CACHE 取明文，未注入返回 `need_reload`；看板默认 `****`，点"显示"经该接口取明文。
- `upsert_env.py` 无 `--password` 参数，`secret_ref` 须匹配 `{{ov_privacy:...}}` 占位符正则；PowerShell 传含花括号的 JSON 须用 here-string，否则 ParserError。
- 凡 bug 复现要地址、账号、密码，第一步必查面板：`query_env.py <project> <env>` 或看板 `/api/state`，取 frontend_url/backend_gateway/login_user/password，禁猜地址、账号、密码。


<!-- MEMORY_FIELDS
{
  "category": "技能",
  "name": "deploy_env",
  "source_extraction_id": "639c666370cb4f7297379a89dda7b6ad",
  "version": 7,
  "memory_type": "entities"
}
-->