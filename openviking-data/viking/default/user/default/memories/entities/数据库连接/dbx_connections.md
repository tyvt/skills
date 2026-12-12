# DBX 连接清单
DBX 连接清单记录 2026-12-11 对话中列示的数据库连接 ID、名称、类型、主机、端口和默认数据库。

## MySQL连接
- `e04d6343-852e-40cb-b822-b205b071f6a6` 老禅道：mysql，`mysql.zhi.com:3306`，数据库 `zentao`。
- `4027e274-2f63-49e6-8a8d-5f25eb1e6c5e` 新禅道：mysql，`192.168.1.87:13306`，数据库 `zentao`。

## 达梦监测与住房
- `d4e4e9b7-06e4-4487-b8bf-4c4270255c61` 房地产监测V3：dameng，`dameng.v2.fangchanzonghe.shiqu.suzhou.dev.zhi.com:5236`，未显示数据库。
- `70d787c5-043c-41eb-9721-e4538276e305` 苏住房测试：dameng，`dameng.v2.suzhufang.shiqu.suzhou.test.zhi.com:5236`，未显示数据库。
- `131f47ca-1268-433d-9e81-c9fc32831b86` 苏住房dev：dameng，`172.9.1.1:5236`，未显示数据库。
- `955b8940-19ca-42b9-a2fe-e55d7b032e23` 淮安存量房开发：dameng，`dameng.v2.cunliangfang.all.huaian.dev.zhi.com:5236`，未显示数据库。

## 达梦门户与物业
- `cd09bd70-ae23-44a9-8aaa-540f5e1c3318` 门户Dameng-dev：dameng，`192.168.1.101:15236`，数据库 `ZHISHU_PORTAL`。
- `b88a0070-0b16-4e5a-bf22-82392b8e7e70` 门户Dameng-dev2：dameng，`dameng.v2.fangchanzonghe.shiqu.suzhou.dev.zhi.com:5236`，数据库 `ZHISHU_PORTAL`。
- 2026-12-11 DBX 同一连接下有两个含 `SYS_USER` 的 schema：`COMMON-FRAMEWORK-PORTAL`（含连字符，SQL 须引号限定）与 `COMMON_FRAMEWORK`。
- `b08963ef-5200-44d7-bb17-b251dcd9d525` 榆林G-物管后端(Dameng)：dameng，`dameng.v2.wuguan.all.yulin.test.zhi.com:5236`，数据库 `COMMON_FRAMEWORK`。
- `6b8a0640-2a7e-412c-b69c-48ba9266c846` 惠山dev-自治模块(Dameng)：dameng，`dameng.v2.product.huishan.wuxi.dev.zhi.com:5236`，未显示数据库。

## 达梦自治与权益
- `dcdf34d5-33ef-4308-951c-968aed384b1c` 园区benefit-dev-Dameng：dameng，`dameng.v2.benefit.yuanqu.suzhou.dev.zhi.com:5236`，数据库 `ZHISHU_MAINTENANCE`。
- `ced4af6e-997b-47af-aee0-3e1729b188b8` 园区benefit-dev-Dameng-auth：dameng，`dameng.v2.benefit.yuanqu.suzhou.dev.zhi.com:5236`，数据库 `ZHISHU_MAINTENANCE`。
- `4907c1ed-c7fd-4aa8-b9d7-f4b580022631` 自治-test-192.168.1.110：dameng，`192.168.1.110:15236`，数据库 `ZHISHU_AUTONOMY`。
- `317db4b2-9855-41f6-83aa-b6910d6e107a` 自治-惠山dev-5236：dameng，`dameng.v2.benefit.xishan.wuxi.dev.zhi.com:5236`，数据库 `ZHISHU_AUTONOMY`。

<!-- MEMORY_FIELDS
{
  "category": "数据库连接",
  "name": "dbx_connections",
  "source_extraction_id": "54a28df107a74a93863145a41f497b31",
  "version": 2,
  "memory_type": "entities"
}
-->