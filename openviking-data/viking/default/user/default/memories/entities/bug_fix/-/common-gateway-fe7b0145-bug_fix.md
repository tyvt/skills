---
decision_id: -/common-gateway-fe7b0145-bug_fix
source_repo: 苏住房后端/common-gateway
commit_sha: fe7b0145b961aef7a764f70a441f70fe2eeeddbe
created: 2026-09-01
dedup_key: bug_fix:b7f2ea38ae90d6f8
memory_type: bug_fix
---

# fix(gateway): 修正路径匹配逻辑，支持路径和忽略路径叠加处理



- 调整路径匹配优先级，先匹配paths再排除ignorePaths
- 实现paths和ignorePaths规则同时生效，改善匹配准确性
- 仅配置ignorePaths时默认全处理，排除例外路径
- 优化注释，明确匹配逻辑说明

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->