---
decision_id: -H5-c0b7faa0
source_repo: 江阴H5
commit_sha: c0b7faa07ed8115d095f22aebaf2b1c8492ae3a3
created: 2026-03-06
dedup_key: 2fe16e8028333938
---

# fix(api): 更新小区社区子区接口路径以匹配新API



将获取小区社区子区的API路径从'/property/complex/listComplexCommunitySubdistrictByToken'更改为'/property/house/listYiXingComplexInfo'，并在home.vue中移除不必要的API调用以简化逻辑。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->