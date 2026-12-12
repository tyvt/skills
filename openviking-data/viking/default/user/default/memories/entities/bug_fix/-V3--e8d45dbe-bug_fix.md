---
decision_id: -V3--e8d45dbe-bug_fix
source_repo: 苏州市房地产检测V3后端仓库
commit_sha: e8d45dbe0a720c7696ea29991e2799e15d933387
created: 2026-11-02
dedup_key: bug_fix:62d7ef50ecf74c8c
memory_type: bug_fix
---

# http://zentao-biz.zhi.com/index.php?m=task&f=view&taskID=2264 2264 【苏州房产】企业入网确认和管理员维护：按行政区划查询，没有查出符合条件的记录



管理员维护列表行政区划筛选修复：前端传 ECONOMIC_INSTITUTIONS_REGION 字典值(0~10)，
后端原样 eq t_company_record.province_city_area(存6位区划编码)导致永远查不出记录。
改经 EconomicInstitutionsRegionEnum 将字典值转区划编码后再过滤；「全部」(0)不加条件；
未命中字典的值按原值使用(兼容直接传编码的调用方)。前端零改动。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->