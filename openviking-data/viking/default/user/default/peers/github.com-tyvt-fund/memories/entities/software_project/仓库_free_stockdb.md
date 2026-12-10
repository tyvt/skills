# free-stockdb（实体记录）
free-stockdb 是一个面向 A 股日线和分钟 K 线数据以及 ETF 分钟数据的本地量化数据引擎，集成了增量同步、本地缓存、复权、批量查询、回测和指标计算。

## 描述
- GitHub 仓库：https://github.com/hello245m/free-stockdb；测试版本 0.3.5；README SHA 710db1c99692bb5aea959f77c7b564d2e7217545。
- 于 2026-12-07 根据通过 GitHub API 获取并经过 base64 解码为 UTF-8 的官方 README 验证。
- 支持日线、周线、月线和 1/5/15/30 分钟 K 线，并按需支持 tick data。
- 字段包括 price、volume、turnover、valuation、market cap 和 ST；支持 forward、backward、no adjustment 和 raw adjustment factors。
- 覆盖股票、ETFs、行业板块和概念板块，并支持双向查找。

## 数据模型
- 它是本地数据引擎，不是数据源，自身不产生行情数据。
- 数据由用户配置的 `sync_url.txt` 同步节点、内网快照、`file://` 离线同步或本地写入接口提供。
- 数据以 Zstd 压缩方式本地存储，避免远程 API 延迟和并发配额。
- README 中的 “5 indices” 是技术指标 MA/MACD/KDJ，而不是证券指数估值。

## 指数估值方面的限制
- 没有证券指数估值序列，因此没有 CNI indices 980081/980092 的历史股息率或 PE 分位数。
- 估值和市值字段仅适用于个股口径。
- 可配置的本地服务支持 LAN 协作和分布式回测。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "software_project",
  "name": "free_stockdb",
  "source_extraction_id": "b5cbc549979d4fd7b3f217ddec689579",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "software_project",
  "name": "free_stockdb",
  "source_extraction_id": "b5cbc549979d4fd7b3f217ddec689579",
  "version": 1,
  "memory_type": "entities"
}
-->