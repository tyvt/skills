# 租赁申请身份与数据注意
Story1546 租赁 H5 的历史 applicantType 数据、回填脚本与数据库列名注意事项。

## 历史数据与处理
- 历史 mock 数据 applicantType 为 null；用户已否决“洗数据”路线，勿再向 NULL 行补值。
- 替代方案是重新发起备案：发起备案→选出租人/承租人→产权核验下一步，新流程带 applicantType 且 save 写入。

## 回填脚本
- 回填脚本位于 cend 仓 `zhi3-presale/.../manual/V3.0.0-20261211-backfill-applicant-type-mock.sql`。
- 2026-12-11 已执行 10 行，勿重跑；详见事件「房源申请身份回填执行」。

## 数据库列
- DB 列名注意：是 `CHANNEL` 不是 `CHANEL`。
- 无 `APPLY_DATE` 列（用 `CREATE_TIME`）。
- `APPLICANT_TYPE` 是 `VARCHAR(128 BYTE)`。


<!-- MEMORY_FIELDS
{
  "category": "租赁H5数据注意",
  "name": "applicant_type_data",
  "source_extraction_id": "f45031adcbb34bda9f57a06e11abd3b7",
  "version": 1,
  "memory_type": "entities"
}
-->