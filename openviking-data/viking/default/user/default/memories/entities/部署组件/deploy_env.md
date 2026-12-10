# deploy-env（实体记录）

---
audit_status: valid
last_checked: 2026-11-29T15:22:17+08:00
verdict_note: skills 命中 upsert_env.py、api.py、registry.sqlite，deploy_env 组件描述属实。
---
# deploy-env
deploy-env 是 D:\repository\skills 中的部署环境相关组件，涉及仪表盘、注册表接口和 AGENTS.md 部署面板配置。

## 提交记录
- 2026-11-24 已推送 28ed9a70。
- 2026-11-24 已推送 d72eab21。
- 2026-11-24 已推送 d55ae787。

## 关注点与未推送工作
- 28ed9a70 涉及 dashboard/api.py 和 index.html 中的明文仪表盘密码。
- d55ae787 涉及 AGENTS.md 的 P0 部署面板块、upsert_env.py、POST /api/registry/upsert 和两处 SKILL.md 章节。
- 未推送工作 1a86b32b 涉及 index.html 网关换行和 registry.sqlite。

## 注册表与配置
- registry.sqlite 是项目身份与环境唯一来源，含三表：projects(key/display_name/aliases/status)、env_registry(project_key/display_name/project/env/port/port_base/dist_root/backend_gateway/frontend_url/login_user/login_selector/secret_ref/status/updated_at；UNIQUE(project_key,env) 与 port 唯一索引)、env_accounts(project_key/env/role/role_label/username/secret_ref/login_selector/sort_order；UNIQUE(project_key,env,role)，一环境多角色)；env_registry.project_key→projects.key。
- 去重归并：fdc-v3（display=苏州市房地产监测V3）含 6 个 env，其中 8098 原「苏州市房地产监测V3/local」改挂 fdc-v3/local-8098 保留站点；「榆林G bug6220」归并为「榆林G」（key=yulin-g）。
- nginx 站点由 `gen_nginx_sites.ps1` 依注册表生成 `D:\nginx\conf\env-sites\*.conf`（每 project×env 一个 server{}），顶层 include 写入 `D:\nginx\conf\nginx.conf`，归档片段在 `D:\nginx\conf\sites-archive\`，配置不放本仓项目目录内。
- 迁移脚本 `migrate_projects.py` 幂等、带备份与审计。

## 查询与密码
- 查询入口：加载 skill("deploy-env") 后先设 `$env:PYTHONIOENCODING='utf-8'`，再运行 `C:\Program Files\Python310\python.exe D:\repository\skills\deploy-env\query_env.py <project> <env>`，按 project+env 精确取一行，返回 UTF-8 JSON（port/frontend_url/backend_gateway/login_user/secret_ref/secret_ref_path/password_resolved/password）；查不到返回 error 且退出码 1。
- `resolve_password()` 仅从 secret_ref 解析隐私路径 `deploy_env/<project>/<env>/password`；login_user 为空时 password_resolved=false、password=null，不返回假密码。
- 密码绝不入库：secret_ref 只存占位符，单环境 `{{ov_privacy:deploy_env/<project>/<env>/password}}`、多角色 `{{ov_privacy:deploy_env/<project_key>/<env>/<role>/password}}`；真实密码由 agent 经 ov_privacy 解析后经 `POST /api/secrets/inject`（本地+token+白名单鉴权）注入看板进程内存，不落盘。
- 看板默认显示 ****，点「显示」经 `POST /api/account/reveal` 取明文；未注入返回 `need_reload`。
- bug 复现需要地址/账号/密码时第一步必查面板：`query_env.py <project> <env>` 或看板 `/api/state` 取 frontend_url/backend_gateway/login_user 等，禁猜地址/账号/密码。

<!-- MEMORY_FIELDS
{
  "category": "部署组件",
  "name": "deploy_env",
  "source_extraction_id": "9cacf4720f0f45f1a41d17e3e0e86fd7",
  "version": 2,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "部署组件",
  "name": "deploy_env",
  "source_extraction_id": "9cacf4720f0f45f1a41d17e3e0e86fd7",
  "version": 2,
  "memory_type": "entities"
}
-->