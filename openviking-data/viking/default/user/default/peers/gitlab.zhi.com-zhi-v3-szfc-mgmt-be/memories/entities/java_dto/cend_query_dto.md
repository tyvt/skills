# 摘要
# CendMineQueryDto
Java DTO for C-end "my filing" query input in the lease contract module.

## Description
- Package: com.zhishu.presale.leaseContract.contract.domain.cend.
- Purpose: C-end my filing query input for Story1546 section 3.6.
- Author: zhishu; date: 2026-12-09.
- Observed in the Story1546 C-end worktree of the Suzhou real estate detection V3 backend repository.

## Fields
- pageNum: Integer; page number, default 1.
- pageSize: Integer; page size, default 10.
- bizState: String; state filter: 0 pending submission, 1 under review, 2 filed, or rejected state.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "java_dto",
  "name": "cend_query_dto",
  "source_extraction_id": "00543238317d46c4b9d28f7fb30edf24",
  "version": 1,
  "memory_type": "entities"
}
-->