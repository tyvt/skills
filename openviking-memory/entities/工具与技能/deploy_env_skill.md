# deploy-env 部署环境查询与登录技能
位于 `D:\repository\skills\deploy-env\SKILL.md`，按 project+env 从注册表查端口、前端 URL、后端网关、账号并解析密码后用 agent-browser 登录目标环境的多环境部署技能。

## 机制与端口
- 一份 dist 按访问端口切接口目标（同源、前端零环境感知）；切环境＝换端口，零代码改动、零 nginx 重启。
- `port = port_base + env_index`，local=0/dev=1/test=2/uat=3/prod=4；portal base=8090→8090/8091/8092/8093/8094，fdc-v3 base=8100→8100/8101/8102/8103/8104。
- 注册表 `registry.sqlite` 含 projects / env_registry / env_accounts 表，UNIQUE(project_key,env) 加端口唯一索引；显示名从 projects 读取。

## 查询与登录
- `query_env.py <project> <env>` 或看板 `/api/state` 取 frontend_url/backend_gateway/login_user/secret_ref；禁止猜端口、网关、密码，查不到才问用户并用 agent-browser 实机验证。
- 密码绝不入库，`secret_ref` 存 ov_privacy 占位符，真实值经 `POST /api/secrets/inject` 注入看板内存不落盘；未补录则停止，禁止占位符试登。
- 登录用 agent-browser 按 `login_selector` 填 login_user 与解析密码提交并核验跳转；切环境换端口重开浏览器。

## 看板与治理
- 看板开机自启（计划任务 deploy-env-dashboard），手动 `python dashboard/api.py` 绑 127.0.0.1:18098/占用退 18099，页面 `http://127.0.0.1:18098/`。
- 多环境 conf 在 `D:\nginx\conf\env-sites\{项目显示名}-{env}.conf`，由 gen_nginx_sites.ps1 生成；缺 conf 先查磁盘再跑 selftest_dashboard.py，禁手改 sites-enabled。
- 非本地网关以 local（含 local-*）的 backend_gateway 为准；清理 prune_mismatched_gw_envs.py 先 dry-run 再 --apply。

<!-- MEMORY_FIELDS
{
  "category": "工具与技能",
  "name": "deploy_env_skill",
  "source_extraction_id": "446e76e6ba7c4dee87b35a4e58c91088",
  "version": 1,
  "memory_type": "entities"
}
-->