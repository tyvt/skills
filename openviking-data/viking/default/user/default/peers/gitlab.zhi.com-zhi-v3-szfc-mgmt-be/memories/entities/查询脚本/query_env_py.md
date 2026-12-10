# query env.py（实体记录）
query_env.py 是 deploy-env 技能中按 project+env 精确查询连接信息的只读脚本。
## 命令
- PowerShell 查询时先设置 $env:PYTHONIOENCODING='utf-8'。
- 再执行 & 'C:\Program Files\Python310\python.exe' 'D:\repository\skills\deploy-env\query_env.py' <project> <env>。
- 查询后端返回 UTF-8 JSON，字段为 port/frontend_url/backend_gateway/login_user/secret_ref/secret_ref_path/password_resolved/password。
## 行为
- query_env.py 只读注册表，按 project+env 精确取一行；查不到时返回 {"error": ...} 且退出码为 1。
- resolve_password() 仅从 secret_ref 解析出隐私路径 deploy_env/<project>/<env>/password。
- 当本轮 login_user 为空时，password_resolved=false、password=null，不返回任何假密码。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "查询脚本",
  "name": "query_env_py",
  "source_extraction_id": "9f3c16ab3bb04cb99b5e8dab276e9c85",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "查询脚本",
  "name": "query_env_py",
  "source_extraction_id": "9f3c16ab3bb04cb99b5e8dab276e9c85",
  "version": 1,
  "memory_type": "entities"
}
-->