---
decision_id: estate-manage/common-framework-667b9684-config
source_repo: estate-manage/common-framework
commit_sha: 667b9684d6f3f599e99ed13444e0dfaf566b7aa9
created: 2026-05-28
dedup_key: config:232aa5af7dbaa1e5
memory_type: config
---

# feat(database): 添加用户表账号类型字典配置



- 新增 sys_account_type_all 字典类型用于管理全部账号类型
- 添加主管部门、街道、社区、业委会/监委会/物管会等9种账号类型字典数据
- 实现字典数据的重复插入检查机制
- 配置各账号类型的排序、标签、值和状态信息
- 完善字典数据的创建和更新时间戳记录
- 添加详细的备注信息说明各账号类型的业务含义

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->