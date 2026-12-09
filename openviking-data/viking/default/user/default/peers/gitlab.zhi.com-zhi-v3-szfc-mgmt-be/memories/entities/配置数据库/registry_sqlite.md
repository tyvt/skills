# registry.sqlite 环境注册表
registry.sqlite 是 deploy-env 技能的项目与环境身份、端口和账号配置唯一注册数据源。
## 数据表
- projects 表字段为 key/display_name/aliases/status；key 是项目身份唯一来源，display_name 为治理后的干净显示名，看板分组与标题只读它，不再从 dist 目录名推导。
- env_registry 表字段为 project_key/display_name/project/env/port/port_base/dist_root/backend_gateway/frontend_url/login_user/login_selector/secret_ref/status/updated_at。
- env_registry 具有 UNIQUE(project_key,env) 和 port 唯一索引，project_key 指向 projects.key。
- env_accounts 表字段为 project_key/env/role/role_label/username/secret_ref/login_selector/sort_order。
- env_accounts 具有 UNIQUE(project_key,env,role)，一个环境可配置多个角色。
## 归并规则
- fdc-v3（display=苏州市房地产监测V3）含 6 个 env。
- 8098 原“苏州市房地产监测V3/local”改挂为 fdc-v3/local-8098，保留站点。
- “榆林G bug6220”改名为“榆林G”，key 为 yulin-g。
## 端口与迁移
- port = port_base + env_index；env_index 为 local=0、dev=1、test=2、uat=3、prod=4。
- portal 的 port_base=8090，对应 8090/8091/8092/8093/8094。
- fdc-v3 的 port_base=8100，对应 8100/8101/8102/8103/8104。
- 迁移脚本 migrate_projects.py 具备幂等、备份和审计能力。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "配置数据库",
  "name": "registry_sqlite",
  "source_extraction_id": "9f3c16ab3bb04cb99b5e8dab276e9c85",
  "version": 1,
  "memory_type": "entities"
}
-->