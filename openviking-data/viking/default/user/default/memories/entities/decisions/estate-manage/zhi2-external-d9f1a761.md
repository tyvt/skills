---
decision_id: estate-manage/zhi2-external-d9f1a761
source_repo: estate-manage/zhi2-external
commit_sha: d9f1a7613b86808f09e52b8758e03cd27fb21348
created: 2026-04-29
dedup_key: 20aa4ff79f819aa1
---

# task 35703【无锡物管】C端小程序开发-后端 http://zentao.zhi.com/task-view-35703.html



fix(wuxi-lingxi): 修复房屋验证响应中的ID类型转换问题

- 将AppVerifyHouseResponseVo中的complexId和houseId字段从Long类型改为String类型
- 在LingXiHouseServiceImpl中将返回的数值ID转换为字符串类型
- 确保房屋验证接口返回正确的数据类型避免类型转换错误

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->