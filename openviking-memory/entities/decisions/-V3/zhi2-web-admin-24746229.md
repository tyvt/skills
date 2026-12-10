---
decision_id: -V3/zhi2-web-admin-24746229
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 247462295073c30fae6e3b97b126fa8771516fee
created: 2026-11-02
dedup_key: 44d86692fc0a02e5
---

# feat(prefund): 预售资金新-账户管理与监管协议页面(#1413 #1415)



新增 4 个业务模块页面，走新接口与老页面物理隔离：
- 监管机构管理 regulatorOrg（/prefund/regulatorOrg）
- 监管主账户 mainAccount（/prefund/mainAccount）
- 监管账户 regulatoryAccountNew（/prefund/regulatoryAccountNew）
- 监管协议 superviseAgreementNew（沿用 /prefund/superviseAgree + 新增字段）

配套 api：src/api/finance/{regulatorOrg,mainAccount,regulatoryAccountNew}.js

联调修复：
- 监管账户详情/列表后端只返回 orgId/mainAccountId，不返回名称，
  改为按 ID 反查补齐 fillOrgName/fillMainAccountName
- 监管协议版本下拉原用旧接口 bbId 字段，改为
  /prefund/superviseAgreeVersion/page + regulatoryAgreementVId

验证：eslint 0 error，构建通过，接口 15/15 全通（经 nginx 8098）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->