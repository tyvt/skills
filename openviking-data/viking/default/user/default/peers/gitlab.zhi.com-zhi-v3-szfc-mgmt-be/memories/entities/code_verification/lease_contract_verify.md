
# LeaseContract 验证细节
在后端 worktree 中确认了 story1546 租约合同行为的代码验证锚点。

## 归属检查
- LeaseContractServiceImpl.java 第 208-210 行仅检查面积 RD、证件号和权利人证件号。
- 该逻辑从不检查房产是否属于发起人，因此 C 端可直接复用，无需改动归属检查。

## 机构分支
- LeaseContractServiceImpl.java 第 171-179 行按登录 ORGAN_TYPE 分支。
- 对租赁机构，房产所有权人为机构名称，证件类型固定为 08（统一社会信用代码），出租方表写入一条固定的"单位"行。
- 对代理机构，选择与输入证件号匹配的权利人，若无匹配则取返回的第一个权利人，并把返回的所有个人权利人写入出租方表。
- C 端必须修复个人权利人分支。

## 管理端 Controller
- 管理端 LeaseContractController 位于 story1546 worktree 的 zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/controller/LeaseContractController.java，使用 @RequestMapping("/presale/leaseContract").
- 它暴露 /propertyRightVerification, /loginOrganInfo, /directCreate, /propertyRightCompare, /save, /detail, /delete, /submit, /approval, /extensionSave, /printRecordCertificate,, 和 /regenerateRecordCert.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "code_verification",
  "name": "lease_contract_verify",
  "source_extraction_id": "6857f536cf444409870db4778b7e1b6c",
  "version": 1,
  "memory_type": "entities"
}
-->