# 租赁 H5 真实接口
记录苏州市区租赁一件事H5 备案首页接口数据渲染、真实接口调用与 Mock 排查结果。

## 接口渲染
- 2026-12-11，src/pages/leaseContract/index.vue 已显式 import { mine } from '../../api/leaseContract'。
- 列表由 fetchMineList({pageNo,pageSize}) 调 mine() 更新 dataList/counts，并由 z-paging :fetch 驱动。
- 模板改为 v-for="item in dataList" 渲染备案卡片，使用 item.houseAddress、applicantLabel(item.applicantType)、formatApplyMeta(item)，不再是写死静态卡片。

## 用户要求与计划
- 2026-12-11，用户要求首页改为对接接口数据渲染；助手计划先查 z-paging 依赖与后端分页，再实现接口绑定和列表区内滚动（见「备案首页接口数据渲染改造」事件）。

## Mock 排查
- 2026-12-11，用户要求取消 Mock 状态、所有页面对接真实接口。
- 对 src 全量检索 mock/MOCK/useMock/VITE_*MOCK/假数据 得到 0 命中。
- src/api/request.js 经 VITE_BASE_API 调用 uni.request。
- src/api/leaseContract.js 各接口均走 /leaseContract/c 真实路径且前端不传 userId。
- 项目无独立 Mock 层需要移除。


<!-- MEMORY_FIELDS
{
  "category": "技术记录",
  "name": "lease_h5_real_api",
  "source_extraction_ids": [
    "58d7b4ad82df471f9aeb1179e10b9c77",
    "a78da96f16394614ac947aea1eee40fe"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->