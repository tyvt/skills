# DBX 数据库 Connection List
On 2026-12-09, while investigating DDL execution channels, the user listed these DBX connections to assess direct connection feasibility; the list has no credentials.

## MySQL Connections
- 老禅道 (`e04d6343-852e-40cb-b822-b205b071f6a6`): `mysql.zhi.com:3306`, database `zentao`.
- 新禅道 (`4027e274-2f63-49e6-8a8d-5f25eb1e6c5e`): `192.168.1.87:13306`, database `zentao`.

## Dameng Connections (Property/Housing/Portal)
- 房地产监测V3 (`d4e4e9b7-06e4-4487-b8bf-4c4270255c61`): `dameng.v2.fangchanzonghe.shiqu.suzhou.dev.zhi.com:5236`.
- 苏住房测试 (`70d787c5-043c-41eb-9721-e4538276e305`): `dameng.v2.suzhufang.shiqu.suzhou.test.zhi.com:5236`.
- 苏住房dev (`131f47ca-1268-433d-9e81-c9fc32831b86`): `172.9.1.1:5236`.
- 门户Dameng-dev (`cd09bd70-ae23-44a9-8aaa-540f5e1c3318`): `192.168.1.101:15236`, database `ZHISHU_PORTAL`.
- 门户Dameng-dev2 (`b88a0070-0b16-4e5a-bf22-82392b8e7e70`): `dameng.v2.fangchanzonghe.shiqu.suzhou.dev.zhi.com:5236`, database `ZHISHU_PORTAL`.

## Dameng Connections (Park/Autonomy)
- 园区benefit-dev-Dameng (`dcdf34d5-33ef-4308-951c-968aed384b1c`): `dameng.v2.benefit.yuanqu.suzhou.dev.zhi.com:5236`, database `ZHISHU_MAINTENANCE`.
- 园区benefit-dev-Dameng-auth (`ced4af6e-997b-47af-aee0-3e1729b188b8`): `dameng.v2.benefit.yuanqu.suzhou.dev.zhi.com:5236`, database `ZHISHU_MAINTENANCE`.
- 自治-test-192.168.1.110 (`4907c1ed-c7fd-4aa8-b9d7-f4b580022631`): `192.168.1.110:15236`, database `ZHISHU_AUTONOMY`.
- 自治-惠山dev-5236 (`317db4b2-9855-41f6-83aa-b6910d6e107a`): `dameng.v2.benefit.xishan.wuxi.dev.zhi.com:5236`, database `ZHISHU_AUTONOMY`.

## Dameng Connections (Yulin/Huishan)
- 榆林G-物管后端(Dameng) (`b08963ef-5200-44d7-bb17-b251dcd9d525`): `dameng.v2.wuguan.all.yulin.test.zhi.com:5236`, database `COMMON_FRAMEWORK`.
- 惠山dev-自治模块(Dameng) (`6b8a0640-2a7e-412c-b69c-48ba9266c846`): `dameng.v2.product.huishan.wuxi.dev.zhi.com:5236`.

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "dbx_database_connections",
  "source_extraction_ids": [
    "19af9422145b44578c40933c04808c26",
    "699eb953d2354197a20069c1f0c23fd2"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->