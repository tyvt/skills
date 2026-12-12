---
decision_id: -C--fa097928-bug_fix
source_repo: 苏住房防汛C端
commit_sha: fa0979282fd60817ee21d0b843bed5eb340d9596
created: 2026-11-17
dedup_key: bug_fix:70a4413f6e608f3b
memory_type: bug_fix
---

# fix(flood): 检查单保存 fillOptions 序列化为JSON字符串,修复请求参数不匹配



后端 FloodInspectionSaveDto.Item.fillOptions 为 String 字段,
前端原样提交 string[] 数组导致 Jackson 反序列化失败
(HttpMessageNotReadableException -> 请求参数格式错误或类型不匹配)。
buildSavePayload 中将数组 JSON.stringify,空/无则透传。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->