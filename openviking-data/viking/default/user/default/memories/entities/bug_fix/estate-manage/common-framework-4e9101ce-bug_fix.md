---
decision_id: estate-manage/common-framework-4e9101ce-bug_fix
source_repo: estate-manage/common-framework
commit_sha: 4e9101ce2207da489da85ac047b3e0d304df8e00
created: 2026-08-21
dedup_key: bug_fix:d103268d54eedaf5
memory_type: bug_fix
---

# fix(auth): 修复密码更新时间判断逻辑



- 优化密码更新时间判断条件，避免空指针异常
- 修改时间比较逻辑为直接使用Date对象比较
- 删除多余的日期格式化字符串比较
- 保证密码过期判断的准确性和代码简洁性


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->