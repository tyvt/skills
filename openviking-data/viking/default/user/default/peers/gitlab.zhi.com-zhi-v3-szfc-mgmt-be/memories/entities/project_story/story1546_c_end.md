
# Story1546 C 端
Story1546 C 端是一个苏服办个人住房租赁备案后端需求，新增申请人身份字段。

## 描述
- Story1546 C 端涉及预售后端中的苏服办个人住房租赁备案。
- 在 ZHISHU_PRESALE.T_LEASE_CONTRACT 中新增 APPLICANT_TYPE 列，类型为 VARCHAR(2 CHAR)。
- APPLICANT_TYPE 取值：1 表示出租人，2 表示承租人。
- 出租人和承租人都可作为 C 端个人用户发起申请。
- 不校验发起人对房屋的所有权；复用三要素核验方案。

## 实现
- SQL 变更日志 V3.0.0-20261209-001.sql 新增 APPLICANT_TYPE 列及注释。
- master.xml 通过针对 APPLICANT_TYPE 的 columnExists 检查来守护该 SQL 文件，保证幂等。
- LeaseContract.java、LeaseContractVerificationDto.java 和 LeaseContractSaveDto.java 增加了 applicantType 字段。

## 日期
- SQL 变更日志头标注 zhishu 和 2026-12-09。
- LeaseContractVerificationDto.java 和 LeaseContractSaveDto.java 的文件头标注 zhishu 和 2026-10-12。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "project_story",
  "name": "story1546_c_end",
  "source_extraction_id": "4f39d01087dc47ab951e425a39afdc73",
  "version": 1,
  "memory_type": "entities"
}
-->