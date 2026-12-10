# Disbursement Plan Building Delete Bug（记录）
ZenTao bug 7312 in 苏州市房地产监测V3 (Suzhou property test environment): deleting an already-selected building in the 预售资金银行监管-资金解款-用款计划备案 page leaves it displayed.

## Bug Details
- Bug 7312: 【苏州房产客测环境】预售资金银行监管-资金解款-用款计划备案，已选择楼幢删除后仍然显示; status active, type codeerror, severity 3
- Opened by zhunan on 2026-12-07 14:12:47 and assigned to tiany; ZenTao project 200, product 72, module 1487
- 步骤: in 用款计划备案 an already-selected building still shows after deletion; 期望: 正常删除 (normal deletion)
- zt_action had only opened and assigned actions by zhunan at 2026-12-07 14:12:48, with no backlog comments

## Evidence
- Screenshot fileID 26011 (cached at D:\禅道附件\bug\7312\file26011_26011.png) shows a "删除成功" alert while building "2号楼" remains in the table
- Network tab: delete request returned HTTP 200 followed by a page request (200), yet the deleted building stayed visible
- Active page "用款计划" under "用款计划备案"/"资金解缴"; form shows project "1102验证小区" and developer "测试验证开发企业注册1030"
- Front end is RuoYi-based, with the XHR initiator named ruoyi-CaObihol...

## Investigation Status
- Bug and comments were read from the 新禅道 DBX connection (zentao database); the old ZenTao DB is write-forbidden
- Work was on branch develop/v3.0.0 of 苏州市房地产监测V3 when the session stopped while locating the page code
- No fix conclusion yet as of 2026-12-07; next step is to map the screenshot menu name to its route and inspect the delete/refresh logic

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "yongkuan_building_delete",
  "source_extraction_id": "c3664d6ce7154686b83c691937a45e39",
  "version": 1,
  "memory_type": "entities"
}
-->