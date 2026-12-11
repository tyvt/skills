# 租赁 H5 真实接口
记录苏州租赁 H5 在 2026-12-11 对 Mock 状态和真实接口配置的排查结果。

## Mock 排查
- 2026-12-11，用户要求取消 Mock 状态、所有页面对接真实接口。
- 对 `src` 全量检索 `mock`、`MOCK`、`useMock`、`VITE_*MOCK` 和 `假数据`，得到 0 命中。

## 请求路径
- `src/api/request.js` 经 `VITE_BASE_API` 调用 `uni.request`。
- `src/api/leaseContract.js` 各接口均走 `/leaseContract/c` 真实路径，前端不传 `userId`。
- 项目没有独立 Mock 层需要移除。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "技术模式",
  "name": "lease_real_api",
  "source_extraction_id": "a78da96f16394614ac947aea1eee40fe",
  "version": 1,
  "memory_type": "entities"
}
-->