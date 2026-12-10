# upsert env.py（实体记录）


# upsert_env.py
D:\repository\skills\deploy-env\upsert_env.py 中的一个 Python 脚本，用写锁在一个事务内幂等地写入部署面板注册表记录。
## 约束
- 允许的 env 值为 local、dev、test、uat 和 prod。
- 端口值必须全局唯一，同一项目和 env 的重复 upsert 除外。
- secret_ref 必须是 `{{ov_privacy:...}}` 占位符；脚本没有 --password 参数。
- 它使用 BEGIN IMMEDIATE 实现单个事务与写锁。
## CLI
- 必填参数为 --project 和 --env；--role 接受 admin、operator 或 viewer 等值。
- DB 路径来自 --db 或 DEPLOY_ENV_DB，允许测试指向临时副本。
- 它支持 --project-display、--detail、--role-label、--username、--sort-order、--aliases，以及为环境、账户和项目字段生成的标志。
- 它把 --project 映射为 project_key，把 --project-display 映射为项目显示名。
## 行为
- 它 upsert projects、env_registry 行和 env_accounts，然后插入一条 registry_upsert deploy_event。
- CLI 输出为 JSON，成功时退出状态为 0，失败为 1。
- 校验可返回缺少 project_key、env 错误、端口错误、角色为空及占位符无效等错误。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "deployment_script",
  "name": "upsert_env_py",
  "source_extraction_id": "b33e1d4f9ab64555a891e7647b420398",
  "version": 1,
  "memory_type": "entities"
}
-->