---
decision_id: -V3/zhi2-web-admin-b49e622f
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: b49e622f14d8b2b14d403bf690615b3637937125
created: 2026-11-02
dedup_key: ce27401ea241398e
---

# fix(priceFiling): 修正项目选择弹窗「项目所在地」不显示(bug6047)



价格备案申请等页面的项目选择弹窗读取 regionName 列，而 /building/project/page
返回的项目实体行政区划字段为 region（编码），导致该列恒为空。

改为 prop=region + formatter=fullRegionFormatter，按编码解析为所属行政区域名称，
与项目列表页行政区划列的展示口径一致。

同步修正共用同一弹窗配置的 4 个页面：
- priceFiling/recordPriceMngSuzhou/detail.vue（价格备案申请）
- priceFiling/recordPriceMngSuzhou/changeDetail.vue（价格备案申请变更）
- presale/template/detail.vue（合同模板）
- presale/contractRevoke/detail.vue（合同撤销）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->