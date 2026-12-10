# deploy-env（实体记录）
deploy-env 是用于多环境部署查询与登录的技能，按项目与环境从注册表提供连接信息、端口规则和密码解析流程。

## 核心机制
- 一份 dist 按访问端口切接口目标，采用同源访问且前端零环境感知。
- 系统为项目×环境二维模型，每个项目独占端口段；切换环境等于换端口，零代码改动、零 nginx 重启。
- 端口规则为 port = port_base + env_index，其中 local=0、dev=1、test=2、uat=3、prod=4。
- portal 的 port_base=8090，对应端口 8090/8091/8092/8093/8094。
- fdc-v3 的 port_base=8100，对应端口 8100/8101/8102/8103/8104。

## 数据与目录
- 基目录为 C:\Users\Administrator\，相对路径 dsh\skills\deploy-env 需先按基目录解析，并且只按需加载引用资源。
- registry.sqlite 的 projects 表字段为 key/display_name/aliases/status，是项目身份唯一来源；display_name 是治理后的干净显示名，看板分组和标题只读它。
- env_registry 表字段为 project_key/display_name/project/env/port/port_base/dist_root/backend_gateway/frontend_url/login_user/login_selector/secret_ref/status/updated_at，约束为 UNIQUE(project_key,env) 和 port 唯一索引，project_key 指向 projects.key。
- env_accounts 表字段为 project_key/env/role/role_label/username/secret_ref/login_selector/sort_order，约束为 UNIQUE(project_key,env,role)，支持一环境多角色。
- fdc-v3 显示名为苏州市房地产监测V3且含 6 个 env；8098 原苏州市房地产监测V3/local 改挂 fdc-v3/local-8098 保留站点；榆林G bug6220 归并为榆林G，key=yulin-g。

## 生成与查询
- D:\nginx\conf\env-sites\*.conf 由 gen_nginx_sites.ps1 按注册表生成，每个 project×env 一个 server{}；顶层 include 写入 D:\nginx\conf\nginx.conf，配置不放在本仓项目目录内；归档片段在 D:\nginx\conf\sites-archive\。
- 迁移脚本 migrate_projects.py 具备幂等、备份和审计能力。
- 查询命令先设置 $env:PYTHONIOENCODING='utf-8'，再用 C:\Program Files\Python310\python.exe 执行 D:\repository\skills\deploy-env\query_env.py <project> <env>。
- query_env.py 只读注册表并按 project+env 精确取一行；查不到返回 {"error": ...} 且退出码 1。
- 查询后端返回 UTF-8 JSON，包含 port/frontend_url/backend_gateway/login_user/secret_ref/secret_ref_path/password_resolved/password。

## 登录与密码
- 凡 bug 复现需要地址、账号或密码，第一步必须查面板，使用 query_env.py <project> <env> 或看板 /api/state 获取连接信息，禁止猜地址、账号或密码。
- 密码绝不入库，secret_ref 只存占位符；单环境账号占位符为 {{ov_privacy:deploy_env/<project>/<env>/password}}，多角色账号占位符为 {{ov_privacy:deploy_env/<project_key>/<env>/<role>/password}}。
- 真实密码由 agent 经 ov_privacy 解析后通过 POST /api/secrets/inject 注入看板进程内存，采用本地+token+白名单鉴权且不落盘。
- 看板默认显示 ****，点击显示经 POST /api/account/reveal 获取明文，未注入时返回 need_reload。
- resolve_password() 仅从 secret_ref 解析隐私路径 deploy_env/<project>/<env>/password；本次 login_user 为空时 password_resolved=false、password=null，不返回假密码。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "技能/部署工具",
  "name": "deploy_env",
  "source_extraction_id": "4abce9254c1147ff87f45abe06c07763",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "技能/部署工具",
  "name": "deploy_env",
  "source_extraction_id": "4abce9254c1147ff87f45abe06c07763",
  "version": 1,
  "memory_type": "entities"
}
-->