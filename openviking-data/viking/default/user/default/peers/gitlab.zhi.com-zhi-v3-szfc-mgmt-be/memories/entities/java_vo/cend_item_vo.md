# 摘要
# CendMineItemVo
Java response item VO for the C-end my-filing list in the lease contract module.

## Description
- Package: com.zhishu.presale.leaseContract.contract.domain.cend.
- Purpose: C-end my filing list item for Story1546 section 3.6.
- Author: zhishu; date: 2026-12-09.

## Fields
- leaseContractId: Long; document ID.
- houseAddress: String; house location built by concatenating region name and address.
- statusLabel: String; status text: pending submission, under review, filed, or rejected.
- applicantType: String; applicant identity: 1 lessor or 2 lessee.
- applyDate: Date; application date.
- leasePeriod: lease period string.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "java_vo",
  "name": "cend_item_vo",
  "source_extraction_id": "00543238317d46c4b9d28f7fb30edf24",
  "version": 1,
  "memory_type": "entities"
}
-->