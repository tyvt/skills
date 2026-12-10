---
decision_id: -V3/zhi2-web-admin-b1994ac7
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: b1994ac7c1bb6304695edfe4358321bdf2bf3875
created: 2026-11-09
dedup_key: b8f6c9d602ece8f4
---

# fix(presale-contract): 新增合同选房弹窗户室每页条数与表格行数一致，修复302等末行不显示(禅道#6382)



- 接口 queryHousesByBuildCode 按楼幢一次返回全量户室，前端按 pageSize 切片；
  原每页 5 条会把第6间房(302)切到第2页首页看不到，与[期望]所有房屋正常显示不符
- queryParams.pageSize 由 5 改为 10，常见楼幢(<=10间)一页展示全部；超10间正常分页
- pageSizeRows 由写死 5 改为 min(当前页实际行数, 每页条数)，消除表格算高偏差导致的末行裁切

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->