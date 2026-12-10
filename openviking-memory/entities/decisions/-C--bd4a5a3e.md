---
decision_id: -C--bd4a5a3e
source_repo: 苏住房防汛C端
commit_sha: bd4a5a3e080ea123e9f7c764a306ee1642dfceab
created: 2026-11-10
dedup_key: 11cde971b3e16402
---

# fix(flood): 汛前检查改用预警下拉接口，修复物业账号看不到全市预警



手持端 fetchTemplate 原先用 /event/page 自选预警，该接口带部门数据权限，物业账号看不到市住建创建的全市预警，误报当前阶段暂无可填报。改为与 B 端检查单新增同一口径的 /event/options（已备案、按阶段过滤、不受数据权限限制）。禅道 bug 6413。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->