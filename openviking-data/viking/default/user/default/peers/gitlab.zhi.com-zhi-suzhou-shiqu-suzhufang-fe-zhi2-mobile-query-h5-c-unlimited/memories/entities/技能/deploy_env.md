# deploy-env 多环境部署查询与登录
deploy-env 是一份按访问端口切接口目标的单 dist 多环境部署查询与登录技能，前端零环境感知，切换环境即换端口、零代码改动与零 nginx 重启。
## 注册表与数据
- registry.sqlite 的 projects 表含 key/display_name/aliases/status，是项目身份唯一来源，display_name 为治理后的干净显示名（看板分组/标题只读它，不再从 dist 目录名推导）。
- env_registry 表含 project_key/display_name/project/env/port/port_base/dist_root/backend_gateway/frontend_url/login_user/login_selector/secret_ref/status/updated_at，UNIQUE(project_key,env) 且 port 唯一索引，project_key 指向 projects.key。
- env_accounts 表含 project_key/env/role/role_label/username/secret_ref/login_selector/sort_order，UNIQUE(project_key,env,role)，一环境多角色。
- 去重归并：fdc-v3（display=苏州市房地产监测V3）含 6 env，其中 8098 原 苏州市房地产监测V3/local 改挂 fdc-v3/local-8098 保留站点；榆林G bug6220 改为 榆林G（key=yulin-g）。
- migrate_projects.py 为幂等、带备份与审计的迁移脚本。
## 端口与配置
- port = port_base + env_index，其中 local=0、dev=1、test=2、uat=3、prod=4。
- portal：base=8090，对应 8090/8091/8092/8093/8094。
- fdc-v3：base=8100，对应 8100/8101/8102/8103/8104。
- D:\nginx\conf\env-sites\*.conf 由 gen_nginx_sites.ps1 按注册表生成（每 project×env 一个 server{}），顶层 include 写入 D:\nginx\conf\nginx.conf，归档片段在 D:\nginx\conf\sites-archive\，配置不放在本仓项目目录内。
## 密码处理
- 密码绝不入库：secret_ref 仅存占位符；单环境账号为 {{ov_privacy:deploy_env/<project>/<env>/password}}，多角色账号为 {{ov_privacy:deploy_env/<project_key>/<env>/<role>/password}}。
- 真实密码由 agent 经 ov_privacy 解析后通过 POST /api/secrets/inject 注入看板进程内存（本地+token+白名单鉴权），不落盘。
- 看板默认显示 ****，点“显示”经 POST /api/account/reveal 取明文，未注入则返回 need_reload。
## 查询与复现
- 查询命令：设置 $env:PYTHONIOENCODING='utf-8' 后用 C:\Program Files\Python310\python.exe 执行 D:\repository\skills\deploy-env\query_env.py <project> <env>，返回 UTF-8 JSON。
- query_env.py 只读注册表，按 project+env 精确取一行；查不到返回 {"error": ...} 且退出码 1。
- 返回 JSON 含 port/frontend_url/backend_gateway/login_user/secret_ref/secret_ref_path/password_resolved/password；resolve_password() 仅从 secret_ref 解析出隐私路径 deploy_env/<project>/<env>/password，login_user 为空时 password_resolved=false、password=null，不返回假密码。
- bug 复现凡需地址/账号/密码，第一步必查面板（query_env.py <project> <env> 或看板 /api/state），取 frontend_url/backend_gateway/login_user/password，禁猜地址/账号/密码。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "技能",
  "name": "deploy_env",
  "source_extraction_id": "9f1f28e60f4f47b79ebc70fc77402da9",
  "version": 1,
  "memory_type": "entities"
}
-->