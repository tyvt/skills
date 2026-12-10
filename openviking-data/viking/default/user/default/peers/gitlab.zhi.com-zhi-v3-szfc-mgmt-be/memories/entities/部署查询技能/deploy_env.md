# deploy-env（实体记录）
deploy-env 是用于多环境部署查询与登录的技能。

## 架构与数据
- 目标是让一份 dist 按访问端口切接口目标，实现同源和前端零环境感知。
- 项目与环境采用二维模型，每项目独占端口段；切换环境即换端口，零代码改动、零 nginx 重启。
- registry.sqlite 存 projects（key/display_name/aliases/status）、env_registry（project_key/display_name/project/env/port/port_base/dist_root/backend_gateway/frontend_url/login_user/login_selector/secret_ref/status/updated_at）和 env_accounts（project_key/env/role/role_label/username/secret_ref/login_selector/sort_order）；projects.key 是项目身份唯一来源，display_name 为治理后的干净显示名，看板分组和标题只读它而不从 dist 目录名推导。
- env_registry 约束 UNIQUE(project_key,env) 且 port 唯一，project_key 指向 projects.key；env_accounts 约束 UNIQUE(project_key,env,role)，一环境可多角色。
- nginx 片段位于 D:\nginx\conf\env-sites\*.conf，由 gen_nginx_sites.ps1 从注册表生成并 include 到 D:\nginx\conf\nginx.conf；配置不放在本仓项目目录内，归档片段在 D:\nginx\conf\sites-archive\。

## 项目与端口
- 端口规则：port = port_base + env_index；local=0、dev=1、test=2、uat=3、prod=4。
- portal：base=8090，对应 8090/8091/8092/8093/8094。
- fdc-v3：display=苏州市房地产监测V3，含 6 个 env，base=8100，对应 8100/8101/8102/8103/8104。
- 去重归并中，8098 原“苏州市房地产监测V3/local”改挂 fdc-v3/local-8098 并保留站点；“榆林G bug6220”改为“榆林G”，key=yulin-g。

## 查询流程
- 查询命令设置 PYTHONIOENCODING=utf-8，并用 C:\Program Files\Python310\python.exe 执行 D:\repository\skills\deploy-env\query_env.py <project> <env>。
- query_env.py 只读注册表，按 project+env 精确取一行；查不到返回 error 且退出码 1。
- 查询返回 UTF-8 JSON，包含 port/frontend_url/backend_gateway/login_user/secret_ref/secret_ref_path/password_resolved/password。
- resolve_password() 仅从 secret_ref 解析隐私路径 deploy_env/<project>/<env>/password；login_user 为空时 password_resolved=false、password=null，不返回假密码。
- bug 复现需要地址、账号、密码时，先查 query_env.py 或看板 /api/state，禁止猜地址、账号、密码。

## 密码与迁移
- 密码绝不入库：secret_ref 只存占位符；单环境为 {{ov_privacy:deploy_env/<project>/<env>/password}}，多角色为 {{ov_privacy:deploy_env/<project_key>/<env>/<role>/password}}。
- 真实密码由 agent 经 ov_privacy 解析后，通过 POST /api/secrets/inject 注入看板进程内存，采用本地+token+白名单鉴权且不落盘。
- 看板默认显示 ****；点“显示”经 POST /api/account/reveal 取明文，未注入返回 need_reload。
- 迁移脚本 migrate_projects.py 幂等、备份并记录审计。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "部署查询技能",
  "name": "deploy_env",
  "source_extraction_id": "5a3e4b1dbe794b4895250635b50691ab",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "部署查询技能",
  "name": "deploy_env",
  "source_extraction_id": "5a3e4b1dbe794b4895250635b50691ab",
  "version": 1,
  "memory_type": "entities"
}
-->