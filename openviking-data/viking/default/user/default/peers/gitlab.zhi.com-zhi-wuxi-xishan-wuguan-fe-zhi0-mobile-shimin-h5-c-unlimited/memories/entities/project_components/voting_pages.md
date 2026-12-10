
# xishan-owner-h5 投票页面
投票页面与组件定义了锡山业主 H5 如何渲染表决列表、按表决类型路由，以及处理选举签约与小组人数统计。

## 页面结构
- 业主页面位于 `pages_ownerV2/`，旧页面位于 `pages_owner/`；两者都有 `decision/components/DecisionList.vue`，但业务类型的渲染方式不同。
- `getDictLabel`（`utils/index.ts:128-137`）将 `decision_business_type` 的 dictValue 映射为 dictLabel，其中值 `2` = `业委会选举表决`。
- `pages_ownerV2/elect/index.vue` 是选举列表页，在第 39 行导入 DecisionList（历史上曾导入旧版本，禅道缺陷 7245）；V2 的 `src/pages_ownerV2/elect/form.vue` 与同级 `src/pages_ownerV2/decision/form.vue` 同构。

## 表决路由
- V2 投票使用 `decisionType` 路由：`NORMAL`→generalVote→`decision/common/`，`OPTION`→optionVote→`decision/optional/`，`SORT`→sortVote→`decision/sort/`。
- `decision/index.vue:101` 拉取 `["NORMAL","OPTION","SORT"]`，`:125-134` 负责路由，`decision/detail.vue:157-170` 映射到 generalVote/optionVote/sortVote，`decision/form.vue:6-10` 挂载 StepChooseCommon/Optional/Sort。
- 每个 V2 表决子目录都有 `detail.vue`、`form`/`StepChoose`、`DecisionRecord`、`DecisionResult` 和 `ResultStatistics`；H5 V2 没有“多议题”/“multiply”页面，带 `VotingItemsTable` 的严格多议题投票属于 G 端管理后台，而非本 H5 仓库。

## 签约与小组选举
- C 端 V0 开发域名为 `http://unlimited.c.h5.shimin.mobile.v0.wuguan.xishan.wuxi.dev.zhi.com`；V0 上传端点 `/version/1/app/FileUpload` 返回 405，而 V2 上传端点为 `/api/v2.0/file/file/upload`。
- 签约组件为 V2 的 `src/pages_ownerV2/decision/components/StepSign.vue` 和 V0 的 `@/pages_owner/decision/components/StepSign.vue`，使用 `@/apiV1/auth`；2026-12-03 的 bug7248 提交 `15f7056` 使用 V0 上传 API 修复了 V2 选举签约。
- 小组选举使用 `src/pages_ownerV2/elect/components/StepChooseGroup.vue`，人数来自 `allChecked`/`groupRange`，提示为 `已选N/4位`/`至少还需选4名`；由旧小组 id 回填的 `voteStore.electChecked` sessionStorage 残留会虚增人数，因此 `next()` 会基于当前小组重建它。
- `4~4` 的根因是 `StepChooseGroup.vue:9` 和 `StepChoose.vue:11` 渲染了 `{{ detailInfo.min }}~{{ detailInfo.max }}`；空小组的 `minOptionNum` 通过 `|| optionNum` 回退为 4。
- 新增 `optionNumRangeText`，当下限缺失或 >= 上限时只显示上限；`getDetail` 使用 `Number(minOptionNum) > 0` 来处理 `0`、`'0'` 和空值。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited",
  "category": "project_components",
  "name": "voting_pages",
  "source_extraction_id": "fc9e45ccda38450abdf9467aa5d12bec",
  "version": 1,
  "memory_type": "entities"
}
-->