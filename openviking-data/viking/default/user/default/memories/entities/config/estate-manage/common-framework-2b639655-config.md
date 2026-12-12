---
decision_id: estate-manage/common-framework-2b639655-config
source_repo: estate-manage/common-framework
commit_sha: 2b639655f24376a86e6392b3771ad5e59a37c018
created: 2026-05-27
dedup_key: config:862fb5a1f6fff68d
memory_type: config
---

# task 351 添加账号类型字段



feat(user): 实现基于机构类型的账号分类管理功能

- 在SysUser实体类中新增accountType字段用于存储账号类型
- 在CompanyOrganType常量类中新增物管会和经纪机构类型定义
- 实现根据机构类型自动映射账号类型的功能方法
- 在多个服务类中集成机构类型到账号类型的转换逻辑
- 重构用户登录名生成规则，采用账号类型+流水号模式
- 根据账号类型自动分配终端类型(G端或B端)
- 更新数据库映射配置以支持账号类型字段操作
- 添加按账号类型获取最大流水号的数据库查询方法
- 定义完整的账号类型常量值(主管部门到其他机构)

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->