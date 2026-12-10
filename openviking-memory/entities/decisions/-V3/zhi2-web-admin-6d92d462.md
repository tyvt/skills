---
decision_id: -V3/zhi2-web-admin-6d92d462
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 6d92d4620ec25901bfcd96f5aed8ffc45d36bceb
created: 2026-10-30
dedup_key: c2b8632971b4ea36
---

# fix(company): 变更单提交请求体改为 { id } 对象

决策背景：命中决策信号 改为。

修复开发企业基本信息变更提交时报「请求参数格式错误或类型不匹配」。submitDevCompanyRecordChange 与 submitCompanyRecordChangeByLogin 与备案 submit 一致，POST 体使用 { id } 而非 JSON 字符串标量。禅道 #5966

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->