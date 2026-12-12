# DBX 数据库连接清单
DBX MCP 已配置的数据库连接清单，含连接 ID、类型、主机、端口与默认库，供禅道查询和业务库回写时选用。

## 禅道连接
- 新禅道：ID `4027e274-2f63-49e6-8a8d-5f25eb1e6c5e`，mysql，192.168.1.87:13306，库 zentao（标准禅道查询连接）
- 老禅道：ID `e04d6343-852e-40cb-b822-b205b071f6a6`，mysql，mysql.zhi.com:3306，库 zentao

## 房产与门户达梦连接
- 房地产监测V3：ID `d4e4e9b7-06e4-4487-b8bf-4c4270255c61`，dameng，dameng.v2.fangchanzonghe.shiqu.suzhou.dev.zhi.com:5236；2026-12-12 确认仅 1 张表，不含 lease_contract 业务表
- 苏住房测试：ID `70d787c5-043c-41eb-9721-e4538276e305`，dameng，dameng.v2.suzhufang.shiqu.suzhou.test.zhi.com:5236
- 苏住房dev：ID `131f47ca-1268-433d-9e81-c9fc32831b86`，dameng，172.9.1.1:5236
- 门户Dameng-dev：ID `cd09bd70-ae23-44a9-8aaa-540f5e1c3318`，dameng，192.168.1.101:15236，库 ZHISHU_PORTAL
- 门户Dameng-dev2：ID `b88a0070-0b16-4e5a-bf22-82392b8e7e70`，dameng，dameng.v2.fangchanzonghe.shiqu.suzhou.dev.zhi.com:5236，库 ZHISHU_PORTAL

## 物管与自治达梦连接
- 榆林G-物管后端(Dameng)：ID `b08963ef-5200-44d7-bb17-b251dcd9d525`，dameng，dameng.v2.wuguan.all.yulin.test.zhi.com:5236，库 COMMON_FRAMEWORK
- 惠山dev-自治模块(Dameng)：ID `6b8a0640-2a7e-412c-b69c-48ba9266c846`，dameng，dameng.v2.product.huishan.wuxi.dev.zhi.com:5236
- 自治-test-192.168.1.110：ID `4907c1ed-c7fd-4aa8-b9d7-f4b580022631`，dameng，192.168.1.110:15236，库 ZHISHU_AUTONOMY
- 自治-惠山dev-5236：ID `317db4b2-9855-41f6-83aa-b6910d6e107a`，dameng，dameng.v2.benefit.xishan.wuxi.dev.zhi.com:5236，库 ZHISHU_AUTONOMY

## 园区与存量房达梦连接
- 园区benefit-dev-Dameng：ID `dcdf34d5-33ef-4308-951c-968aed384b1c`，dameng，dameng.v2.benefit.yuanqu.suzhou.dev.zhi.com:5236，库 ZHISHU_MAINTENANCE
- 园区benefit-dev-Dameng-auth：ID `ced4af6e-997b-47af-aee0-3e1729b188b8`，dameng，dameng.v2.benefit.yuanqu.suzhou.dev.zhi.com:5236，库 ZHISHU_MAINTENANCE
- 达梦 Dameng_w6zs（淮安存量房开发）：ID `955b8940-19ca-42b9-a2fe-e55d7b032e23`，dameng，dameng.v2.cunliangfang.all.huaian.dev.zhi.com:5236

<!-- MEMORY_FIELDS
{
  "category": "database_tool",
  "name": "dbx_connections",
  "source_extraction_id": "1ffd45a38ba94a1683b72822c5906505",
  "version": 2,
  "memory_type": "entities"
}
-->