# deploy-env（实体记录）
deploy-env 是多环境部署查询与登录系统，一份 dist 按访问端口切换接口目标（同源、前端零环境感知），项目×环境二维、每项目独占端口段，切换环境即换端口、零代码改动且无需重启 nginx。

## 架构与端口规则
- port = port_base + env_index，其中 local=0、dev=1、test=2、uat=3、prod=4。
- portal 的 port_base=8090，对应 8090/8091/8092/8093/8094；fdc-v3 的 port_base=8100，对应 8100/8101/8102/8103/8104。
- 看板分组与标题的显示名只读 projects 表，不再从 dist 目录名推导。

## 数据与配置
- registry.sqlite 的 projects 表字段 key/display_name/aliases/status，是项目身份唯一来源。
- env_registry 表字段 project_key/display_name/project/env/port/port_base/dist_root/backend_gateway/frontend_url/login_user/login_selector/secret_ref/status/updated_at；env_accounts 表字段 project_key/env/role/role_label/username/secret_ref/login_selector/sort_order。
- 去重归并：fdc-v3（display=苏州市房地产监测V3）含 6 个 env，其中 8098 原 苏州市房地产监测V3/local 改挂 fdc-v3/local-8098 保留站点；榆林G bug6220 归并为 榆林G（key=yulin-g）。
- D:\nginx\conf\env-sites\*.conf 由 gen_nginx_sites.ps1 从注册表生成（每 project×env 一个 server{}），顶层 include 写进 D:\nginx\conf\nginx.conf，归档片段在 D:\nginx\conf\sites-archive\；迁移脚本 migrate_projects.py 幂等、带备份与审计。

## 密码安全
- 密码绝不入库，secret_ref 只存占位符；单环境账号用 {{ov_privacy:deploy_env/<project>/<env>/password}}，多角色账号用 {{ov_privacy:deploy_env/<project_key>/<env>/<role>/password}}。
- 真实密码由 agent 经 ov_privacy 解析后经 POST /api/secrets/inject 注入看板进程内存（本地+token+白名单鉴权），不落盘。
- 看板默认显示 ****，点“显示”经 POST /api/account/reveal 取明文，未注入返回 need_reload。

## 查询与复现流程
- 查询时设置 PYTHONIOENCODING=utf-8，用 C:\Program Files\Python310\python.exe 执行 D:\repository\skills\deploy-env\query_env.py <project> <env>，返回含 port/frontend_url/backend_gateway/login_user/secret_ref/secret_ref_path/password_resolved/password 的 UTF-8 JSON。
- query_env.py 只读注册表，按 project+env 精确取一行；查不到返回 {"error": ...} 且退出码 1。
- resolve_password() 仅从 secret_ref 解析隐私路径 deploy_env/<project>/<env>/password；login_user 为空时 password_resolved=false、password=null，不返回假密码。
- bug 复现需要地址/账号/密码时，第一步必查面板（query_env.py <project> <env> 或看板 /api/state）取 frontend_url/backend_gateway/login_user，禁猜地址/账号/密码。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "部署工具",
  "name": "deploy_env",
  "source_extraction_id": "b65cbbd75f07450ea7339021c76096f2",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "部署工具",
  "name": "deploy_env",
  "source_extraction_id": "b65cbbd75f07450ea7339021c76096f2",
  "version": 1,
  "memory_type": "entities"
}
-->