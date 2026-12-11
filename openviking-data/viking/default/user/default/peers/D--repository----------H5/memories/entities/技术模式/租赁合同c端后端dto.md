# 租赁合同C端后端DTO
Story1546 租赁合同备案 C 端后端办理进度节点与共有人保存对象。

## 办理进度节点
- `CendProgressNode.java`（Story1546 3.5，@date 2026-12-09）：字段 nodeName、state、time、desc。
- 节点名为提交申请/系统受理/区县审核/备案完成；状态为已完成/处理中/待办理。

## 共有人整组保存
- `LeaseContractCoOwnerBatchSaveDto.java`（禅道2555）：共有人整组保存，含 leaseContractId 与 ownerList。
- ownerList 为空视为无共有人，整组替换（先删该合同下全部共有人行再批量插入），避免行序错乱与幽灵行。

## 共有人单行校验
- `LeaseContractCoOwnerItemDto.java`（禅道2555，@date 2026-11-18）：字段 ownerName、idNumber。
- 姓名非空且去除首尾空格后长度≤200（对齐 VARCHAR(200 CHAR)）；身份证号非空且为15位或18位标准格式（尾号可 X/x），入库前统一转大写，逐字段独立提示。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "技术模式",
  "name": "租赁合同C端后端DTO",
  "source_extraction_id": "f42986a5709e42fd84f96ec6f9a47379",
  "version": 1,
  "memory_type": "entities"
}
-->