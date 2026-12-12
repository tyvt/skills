---
decision_id: -G/zhi2-web-admin-9d4613aa-bug_fix
source_repo: 惠山二期G/zhi2-web-admin
commit_sha: 9d4613aa9dcf16a34d6e3c6361f385567079720d
created: 2025-12-15
dedup_key: bug_fix:fcb9633a77dd2264
memory_type: bug_fix
---

# fix(ImageUpload): 修复上传提示在禁用状态下仍显示的问题并统一添加禁用属性



修复ImageUpload组件在上传提示中未考虑disabled状态的问题，同时在多个视图文件中统一添加了disabled属性绑定以控制上传组件的禁用状态

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->