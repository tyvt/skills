# 租赁备案 mine 列表与 z-paging 集成任务
该任务于 2026-12-11 进行中：让 8202 首页 mine 列表与四态 counts 实机渲染，仅列表区滚动，不用 mock。

## 目标与验收
- 原始目标：本地启动对接接口服务，`http://localhost:8202/` 调 403/1104 不用 mock，对接 mine 列表，z-paging 仅列表区滚动、整页无滚动条。
- 验收：Network `POST /leaseContract/c/mine` 分页；四态与 counts 一致；列表 houseAddress 为接口数据；无整页滚动条；前端验证门截图+用户确认。
- 计划 `D:/plan/苏州市区租赁一件事H5/session-zpaging-mine-api.md` approved，human_confirmed true，approved_sha256=ee07c98aeb20e7bfa5eb965e2c8fa565e26f7966b68f26411c0800fac5886d88。
- chain_id=lease-h5-mine-zpaging、hop=1、maxHops=10；完成判定=统计非 0、列表接口地址、仅列表区滚动、截图用户确认。

## 已完成与验证
- `src/api/request.js:11` POST 体 `data ?? {}` 修 1104；`package.json` 加 `z-paging@2.8.8`；`pages.json` easycom + 首页 disableScroll true。
- `src/pages/leaseContract/index.vue`：h-screen/overflow-hidden 布局；四态绑定 counts；`:fetch="fetchMineList"`（约 38-46）返回 Promise 列表；删除竹辉新村等静态卡片。
- `npm run build:h5` 多次 EXIT_CODE=0；curl/页内 fetch 同源 code 200，counts 待提交 11 等、listLen 10。
- 验证状态：build 与接口通过；UI 失败（列表空、counts 全 0，曾现 z-paging 连接服务器超时）；前端验证门未执行；未跑单元/E2E。

## 未完成与坑
- P0：浏览器实机列表仍空、四态仍为 0，需查 :fetch 是否触发、fetchMineList 是否执行、counts 首屏是否写入。
- P0：前端验证门未完成（合格截图 + ask_user_question 确认），确认前禁止提交/推送；P1 确认 nginx 静态为最新 dist；P2 可选 bizState Tab 筛选。
- 已知坑：`@query` 里 `pagingRef.value?.complete` 首屏易超时，`uni.$emit('z-paging-complete-emit')` 在 loading=false 时可能被忽略，优先 :fetch 返回 Promise 数组；`document.documentElement.scrollHeight <= innerH` 曾满足但与列表空并存。
- 约束：nginx 手改禁止，用 `gen_nginx_sites.ps1`；后端 presale 9213（nginx /leaseContract/ 反代），VITE_BASE_API 同源；禁止全仓 grep node_modules。

<!-- MEMORY_FIELDS
{
  "category": "任务",
  "name": "租赁备案mine列表z分页集成任务",
  "source_extraction_id": "da04e6e5021b427290fd21c1399a61ee",
  "version": 1,
  "memory_type": "entities"
}
-->