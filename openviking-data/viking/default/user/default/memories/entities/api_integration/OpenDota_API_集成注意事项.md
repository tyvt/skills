# OpenDota API 集成注意事项
在向 Dota2Helper 添加 hero-build 推荐时发现的实用 OpenDota API 陷阱。

## 比赛数据字段
- 最近比赛的 player objects 不包含 `ability_upgrades`；实际字段是 `ability_upgrades_arr`，其中包含数字 ability IDs。
- 本地 `abilities` 常量没有数字 `id` 字段，因此 ability_id-to-slug 映射必须来自专用的 `ability_ids` endpoint。
- `heroStats` endpoint 提供用于下拉框的 127 个英雄列表。

## 访问与限流
- 提供 User-Agent header 可解决 OpenDota 此前返回的 HTTP 403。
- 需要按英雄进行 throttling 以避免 rate limits；之前的 delay 只适用于 retries。

## 已验证结果
- 从存储的 OpenDota tables 提供的推荐被标记为 `source=opendota_builds`；hero 1 (Anti-Mage) 已验证包含 12 个 items、6 个 skills 和 1 个 lane。

<!-- MEMORY_FIELDS
{
  "category": "api_integration",
  "name": "opendota_api_notes",
  "source_extraction_id": "1168a8e0e0cc415f904e49a4bbf28ac3",
  "version": 1,
  "memory_type": "entities"
}
-->