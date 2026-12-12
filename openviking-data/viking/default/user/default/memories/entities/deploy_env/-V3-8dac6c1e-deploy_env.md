---
decision_id: -V3-8dac6c1e-deploy_env
source_repo: 苏州市房地产监测V3
commit_sha: 8dac6c1e1a52c941525886df8b7f787eb4b5ce2b
created: 2026-11-03
dedup_key: deploy_env:c2628e7f4e15f262
memory_type: deploy_env
---

# docs(sql): 新增预售资金 #1413 #1415 菜单与按钮权限 SQL 脚本



将此前通过 DBX 直接插入的菜单与权限字符固化为可复用脚本，
供其他环境（测试/生产）初始化时执行。

内容：
- SYS_MENU 菜单 5 条新增（监管机构管理、监管机构、监管主账户、
  监管账户详情、监管协议签署详情），另 3 条列表菜单为初始化数据自带，脚本仅校验
- SYS_MENU 按钮权限 30 条（查询/新增/修改/删除/详情/提交/审批/
  撤回提交/撤回审批/打印/余额查询）
- SYS_PROJECT_MENU 项目关联 5 条（admin 分支路由依赖，缺失会导致新增按钮无反应）

所有 INSERT 带 WHERE NOT EXISTS 守卫，按 (PROJECT_ID, MENU_ID) 判重，可重复执行。
附执行后校验查询、已知重复关联问题说明与回滚脚本。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->