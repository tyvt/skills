# 租赁合同主保存DTO
LeaseContractSaveDto 是 Story1546 租赁合同备案 C 端主保存对象 DTO，@date 2026-10-12，房源信息由产权核验带出、仅接收租赁信息与附件。

## 入参约定
- applicantType 为申请身份（1 出租人/2 承租人，Story1546 C端苏服办个人用户发起身份）。
- applicantUserId 由后端 currentUserId() 注入、前端无需传；leaseContractId 为产权核验通过后返回的主数据 ID。
- 出租人/承租人通过独立子表接口操作，房源信息不接受前端覆盖。

## 租赁字段
- signDate、leaseStartDate、leaseEndDate（不传则按租赁开始日期+合同签订月数自动计算）、leaseMouths（1-12）、monthlyRent（≥0，保留 2 位小数）、paymentMethodPay/paymentMethodLock（付/押月数）、remark 备注。
- leaseType 字典 lease_type：0整租、1分租(原合租)、2集宿、3按床位（后两者已停用，仅兼容历史数据）；rentalArea>0 且≤建筑面积、保留 2 位小数。

## 附件与当事人
- attachmentList 为房产证/产权人身份证正反面/住房租赁合同/其他材料的附件 ID，前端先调 t_appendix 上传拿 appendixIds 再随单据提交，busCode=zlhtba。
- lessorList/lesseeList 为页面本地编辑的全量列表（禅道2555），非 null 时后端整组替换（先删该单据下当事人再插入），null 表示不涉及当事人、保持兼容。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "技术模式",
  "name": "租赁合同主保存DTO",
  "source_extraction_id": "57ea89aa1c624119912d29d0ad5d44d4",
  "version": 1,
  "memory_type": "entities"
}
-->