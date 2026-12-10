---
decision_id: -V3/zhi2-web-admin-a62e460c
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: a62e460caf3175c82950a8164b0ba7a885d52d36
created: 2026-11-09
dedup_key: 8458c3fbc6e3b465
---

# fix(company): 企业基本信息变更保存不再校验未展示的股东数据 (bug 6353)



禅道6353：企业基本信息—变更，保存提示“请输入正确的身份证号码”。

股东信息板块自 afb6a3528（2026-10-10）起不再在本页展示，但保存时仍对
接口灌入的 shareholderChangeList 做强校验（2026-10-31 65335b2f4 加入身份证
校验位校验），存量股东数据中任一条证件号不合规即卡死整个变更单保存，且页面
上既看不到也改不了该数据，提示又与用户实际操作的字段无关。

校验与展示改为共用同一开关 showShareholderSection：板块不展示时不校验股东
数据，避免无法修正的隐藏数据阻塞保存；将来开放股东变更只需置 true 即恢复校验。
股东管理页与股东弹窗的身份证格式校验保持不变。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->