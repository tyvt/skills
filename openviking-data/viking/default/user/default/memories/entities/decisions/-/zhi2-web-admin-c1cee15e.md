---
decision_id: -/zhi2-web-admin-c1cee15e
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: c1cee15e15bed2d631423a66f04ddcf297948939
created: 2026-11-18
dedup_key: a337285a35137120
---

# fix(api): 修复请求体中数组与签名参数处理问题



- 优化 moveLandPlotCodeToBody 函数，避免数组通过展开操作变成对象，防止后端参数类型错误
- 确保数组请求体不挂自定义属性，改为放入 query 参数避免污染数组结构
- 新增 normalizeSignParams 函数，统一数组签名参数规范，避免验签失败
- 改进 collectParamsFromBody 函数，精确判断 JSON 字符串，支持数组类型的正确解析与归一化

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->