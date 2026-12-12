---
decision_id: estate-manage-v3/data-property-d6424356-config
source_repo: estate-manage-v3/data-property
commit_sha: d64243567836ff9fb7916d2e04708c32fbcd314c
created: 2026-03-23
dedup_key: config:625cda46e5998ccc
memory_type: config
---

# chore(build): 升级版本号至3.0.0并简化依赖管理



- 将项目版本从2.5.0-SNAPSHOT升级到3.0.0-SNAPSHOT
- 移除大量未使用或注释的依赖版本配置
- 更新common-framework和common-api版本为3.0.0-SNAPSHOT

db(building): 添加楼幢及房屋相关字段注释

- 为T_BUILDING表新增多字段注释，完善字段说明
- 为T_BUILDING_CHANGE表新增相关字段注释和字段说明
- 扩充T_HOUSE表多个字段的注释，涵盖房屋详细信息
- 补充T_HOUSE_CHANGE及T_HOUSE_CHANGE_DTL表全面的字段注释
- 为T_HOUSE_OBLIGEE表添加详细字段注释
- 修正T_HOUSE_SPLIT_MERGE及T_HOUSE_SPLIT_MERGE_RANGE表的注释及字段描述，改正乱码
- 删除部分无效注释，保证注释内容的规范和一致性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->