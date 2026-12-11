# deploy-env
deploy-env 是用于多环境部署查询与登录的本地技能，按项目和环境从注册表返回连接信息。
## 功能与数据
- 目标是一份 dist 按访问端口切换接口目标，前端零环境感知；项目×环境二维，每项目独占端口段，切换环境等于换端口，零代码改动且无需重启 nginx。
- 技能资源基目录为 C:\Users\Administrator\.dsh\skills\deploy-env；相对路径需按该基目录解析，参考资源只按需加载。
- registry.sqlite 的 projects 表字段为 key/display_name/aliases/status，display_name 是治理后的干净显示名，看板分组和标题只读它，不从 dist 目录名推导。
- env_registry 表字段为 project_key/display_name/project/env/port/port_base/dist_root/backend_gateway/frontend_url/login_user/secret_ref/status/updated_at，约束为 UNIQUE(project_key,env) 加 port 唯一索引，且 project_key 对应 projects.key。
- env_accounts 表字段为 project_key/env/role/role_label/username/secret_ref/login_selector/sort_order，约束为 UNIQUE(project_key,env,role)，一个环境可配置多个角色。
## 去重与端口
- fdc-v3（display=苏州市房地产监测V3）含 6 个 env；8098 原苏州市房地产监测V3/local 改挂 fdc-v3/local-8098 并保留站点。
- 榆林G bug6220 已归并到榆林G，key 为 yulin-g。
- 端口规则为 port = port_base + env_index，其中 local=0、dev=1、test=2、uat=3、prod=4。
- portal 的 port_base 为 8090，对应 8090/8091/8092/8093/8094；fdc-v3 的 port_base 为 8100，对应 8100/8101/8102/8103/8104。
## 配置与查询
- gen_nginx_sites.ps1 由注册表生成 D:\nginx\conf\env-sites\*.conf，每个 project×env 一个 server{}，顶层 include 写入 D:\nginx\conf\nginx.conf，归档片段在 D:\nginx\conf\sites-archive\。
- 查询时先设置 $env:PYTHONIOENCODING='utf-8'，再运行 C:\Program Files\Python310\python.exe D:\repository\skills\deploy-env\query_env.py <project> <env>。
- query_env.py 只读注册表，按 project 和 env 精确取一行；查不到返回 {"error": ...} 且退出码 1。
- 查询返回 UTF-8 JSON，字段含 port/frontend_url/backend_gateway/login_user/secret_ref/secret_ref_path/password_resolved/password；login_user 为空时 password_resolved=false、password=null，不返回假密码。
- 迁移脚本 migrate_projects.py 是幂等的，并提供备份和审计。
## 密码与复现
- 密码绝不入库；secret_ref 只存占位符，单环境账号格式为 {{ov_privacy:deploy_env/<project>/<env>/password}}，多角色账号格式为 {{ov_privacy:deploy_env/<project_key>/<env>/<role>/password}}。
- 真实密码由 agent 经 ov_privacy 解析后通过 POST /api/secrets/inject 注入看板进程内存，不落盘；看板默认显示 ****，点显示经 POST /api/account/reveal 取明文，未注入返回 need_reload。
- bug 复现需要地址、账号、密码时，第一步必须查面板：query_env.py <project> <env> 或看板 /api/state，取 frontend_url/backend_gateway 等注册信息，禁止猜地址、账号、密码。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "技能",
  "name": "deploy_env",
  "source_extraction_id": "7bd30e8374d54e82b02603d65343aeb6",
  "version": 1,
  "memory_type": "entities"
}
-->