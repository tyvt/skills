# C端产权核验字典接口对接链
cend-dict-hop4 链负责苏州市区租赁一件事H5取消 Mock、产权核验表单对接 Story1546 后端通用字典接口，2026-12-12 计划审核通过。

## 目标与审核
- 计划文件 `D:\plan\苏州市区租赁一件事H5\chain-propertyVerify-dict-hop4.md`，会话 `session_id=cend-dict-hop4`。
- 2026-12-12 plan_review 审核 PASS：82/100、0 P0、3 条 P1，审核模型 `workbuddy/hy4flash-free`，version=1，plan_sha256=`1216a808bdc7469a0a983bf82005058a7655e1be3591bc60fc0cacb2f213c96a`。
- 本链聚焦产权核验（propertyVerify）字典数据对接，与 lease_contract_mapping（产权核验表单字段映射与申请身份字段不一致问题）相关。

## 方案拍板
- 2026-12-12 用户拍板不走 Feign 包装，直接通过网关调用通用字典接口 `/system/dictData/listByType` 并转发到 common-framework（9211）。
- 原 Feign 空值/异常包装建议不再是本链方向。

## 计划哈希更新
- 用户回填计划 sha256=`0b4ded39f5a5912c28e91cbb6aeaabcd18b2e90688e7eaabf14ef8ad1752fd12` 与 `bebb27fadd9c0657f500ab47548bc4a90750c426ab5235678725dbbcf3c1cfe7`。
- 用户多次更新 `D:\plan\苏州市区租赁一件事H5\chain-propertyVerify-dict-hop4.md`。


<!-- MEMORY_FIELDS
{
  "category": "项目链路",
  "name": "cend_dict_api",
  "source_extraction_id": "f45031adcbb34bda9f57a06e11abd3b7",
  "version": 3,
  "memory_type": "entities"
}
-->