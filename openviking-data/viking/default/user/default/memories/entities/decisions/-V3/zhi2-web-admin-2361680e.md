---
decision_id: -V3/zhi2-web-admin-2361680e
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 2361680e9628a34a77ad0a2c71b39032d48bddb6
created: 2026-11-09
dedup_key: c583422436562f85
---

# fix(监管账户开户): 选择开户网点按所选承办银行过滤(禅道#6164)



agreement/account/detail.vue 的 showVisionOfBank 仅向 /system/unionBank/page
传 workBankId，未传 bankName，导致网点列表退化为返回全部网点(选中国银行仍显示
工商银行)。改为同时传 bankName(承办银行名称)，由联行表 bank_name 模糊过滤，
不再依赖后端按 workBankId 反查名称的兜底。前两轮修复只覆盖了 mainAccount 与
regulatoryAccountNew，遗漏此页。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->