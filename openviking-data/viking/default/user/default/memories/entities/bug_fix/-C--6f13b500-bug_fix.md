---
decision_id: -C--6f13b500-bug_fix
source_repo: 苏住房防汛C端
commit_sha: 6f13b50096210b274a066b725424a935d6f60265
created: 2026-11-06
dedup_key: bug_fix:08eacfa10ff756f5
memory_type: bug_fix
---

# fix(防汛检查): 现场照片补回 0/6 数量，统一上传计数展示



汛前/汛中页「现场照片」标题缺失 0/6 计数，与汛后「图片凭证」不一致。
补上 label-small 形式的 {{ photos.length }}/6，三页统一展示上传数量。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->