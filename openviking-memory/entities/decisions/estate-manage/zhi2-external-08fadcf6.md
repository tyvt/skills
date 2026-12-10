---
decision_id: estate-manage/zhi2-external-08fadcf6
source_repo: estate-manage/zhi2-external
commit_sha: 08fadcf65d1636e240451ea1d54bc9263798155a
created: 2026-06-09
dedup_key: e9b1eb3cd7dd027d
---

# refactor(lingxi): 更新房屋查询逻辑使用房屋代码字段



- 将 AppMyHouseRequestVo 中的 houseId 字段重命名为 houseCode
- 移除未使用的 HouseQueryDto 导入
- 更新日志消息中的方法名描述从 listHouse 到 getByHouseCode
- 修改 queryHouseByFwdm 方法使用 getByHouseCode 接口查询
- 调整房屋查询逻辑从通过外部ID列表查询改为直接通过房屋代码查询
- 移除多余的数据验证逻辑简化代码流程

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->