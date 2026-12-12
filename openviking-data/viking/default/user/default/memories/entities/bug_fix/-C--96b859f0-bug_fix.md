---
decision_id: -C--96b859f0-bug_fix
source_repo: 苏住房防汛C端
commit_sha: 96b859f06ebc0e57cb87017b119d4ed14c6e2f81
created: 2026-11-18
dedup_key: bug_fix:fc174360bbabcba4
memory_type: bug_fix
source_issue: 6730
---

# fix(project-check): 提交前清洗本地图片地址，修复 base64 写库导致数据库长度溢出 (bug 6730)



- 新增 ensureServerUrl：仅将 blob:/data: 本地图片上传换成服务端地址，不按逗号切分 data URL
- 检查填写 save/submit 前 flushImages 清洗现场图片 Photo 对象
- 整改反馈 save 前 flushImages 清洗整改照片，非 done 本地图片抛错中止
- 新增 ensureServerUrl 单测覆盖跳过/整段上传/失败抛错

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->