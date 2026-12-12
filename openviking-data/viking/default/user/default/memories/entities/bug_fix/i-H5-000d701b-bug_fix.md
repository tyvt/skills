---
decision_id: i-H5-000d701b-bug_fix
source_repo: i淮安H5
commit_sha: 000d701b3a165065536daab83340bf12e0d1596b
created: 2025-11-26
dedup_key: bug_fix:ea8faed8672811d2
memory_type: bug_fix
---

# fix(utils): 处理 getDictLabel 中 val 为空的场景



当 val 为 null 或 undefined 时直接返回空字符串，避免 split 方法报错。同时将 val 转为字符串类型确保 split 方法正常执行

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->