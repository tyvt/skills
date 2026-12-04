# zhi0-mobile-shimin-h5-c-unlimited（xishan-owner-h5）
锡山物管业主端 H5 项目，GitLab 路径 `gitlab.zhi.com/zhi-wuxi-xishan-wuguan-fe/zhi0-mobile-shimin-h5-c-unlimited`，当前分支 `main-feature-v2`。

## 仓库与部署
- 部署面板登记 key 为 `xishan-owner-h5`，本地环境 `http://localhost:8194/`。
- 2026-12-03 会话开始时工作区在 `main-feature-v2` 上干净；修复提交 `ca136bf` 已推送至 `origin/main-feature-v2`（2327916..ca136bf）。
- 2026-12-03 分组模式最少人数为空导致的「4~4」显示修复也已推送：提交 `5a2d233` 到 `main-feature-v2`，基线构建与修复后 `npm run build` 均通过，dist 产物确认包含新逻辑；按用户要求未截图验证，由用户自行验证。
- 前端构建用 `npm run build`；2026-12-03 基线构建与修复后构建均 exit 0。

## 表决选举组件
- 分组选举组件为 `src/pages_ownerV2/elect/components/StepChooseGroup.vue`，计数由 `allChecked`/`groupRange` 计算，提示文案含「已选N/4位」「至少还需选4名」。
- 已选缓存 `voteStore.electChecked` 持久化在 sessionStorage，旧决策残留按旧分组 id 回填会造成计数虚高；`next()` 会用当前分组重建 `electChecked` 清除残留。
- 2026-12-03 修复：`StepChooseGroup.vue:9` 与 `StepChoose.vue:11` 原直接渲染 `{{ detailInfo.min }}~{{ detailInfo.max }}`，分组模式 `minOptionNum` 为空经 `|| optionNum` 兜底成 4 导致「4~4」；两组件新增 `optionNumRangeText`，无有效下限或下限≥上限时只显示上限，`getDetail` 用 `Number(minOptionNum) > 0` 兼容 0/'0'/空值。

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "zhi0_mobile_shimin_h5_c_unlimited",
  "source_extraction_id": "e3d7c3042d9847359dc84219cd871df8",
  "version": 2,
  "memory_type": "entities"
}
-->