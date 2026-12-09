# xishan-owner-h5 Voting Pages
The voting pages and components define how Xishan owner H5 renders decision lists, routes decision types, and handles election signing and group counts.

## Page Structure
- Owner pages are in `pages_ownerV2/` and old pages in `pages_owner/`; both have `decision/components/DecisionList.vue` but render business types differently.
- `getDictLabel` (`utils/index.ts:128-137`) maps `decision_business_type` dictValue to dictLabel, with value `2` = `业委会选举表决`.
- `pages_ownerV2/elect/index.vue` is the election list page and imports DecisionList at line 39 (historically it once imported the old version, ZenTao defect 7245); V2 `src/pages_ownerV2/elect/form.vue` is isomorphic to sibling `src/pages_ownerV2/decision/form.vue`.

## Decision Routing
- V2 voting uses `decisionType` routing: `NORMAL`→generalVote→`decision/common/`, `OPTION`→optionVote→`decision/optional/`, and `SORT`→sortVote→`decision/sort/`.
- `decision/index.vue:101` fetches `["NORMAL","OPTION","SORT"]`, `:125-134` routes, `decision/detail.vue:157-170` maps to generalVote/optionVote/sortVote, and `decision/form.vue:6-10` mounts StepChooseCommon/Optional/Sort.
- Each V2 decision subdirectory has `detail.vue`, `form`/`StepChoose`, `DecisionRecord`, `DecisionResult`, and `ResultStatistics`; there is no H5 V2 "multi-topic"/"multiply" page, and strict multi-topic voting with `VotingItemsTable` belongs to the G-end admin, not this H5 repo.

## Signing And Group Election
- C-end V0 development domain was `http://unlimited.c.h5.shimin.mobile.v0.wuguan.xishan.wuxi.dev.zhi.com`; V0 upload endpoint `/version/1/app/FileUpload` returned 405, while V2 upload endpoint is `/api/v2.0/file/file/upload`.
- Sign components are V2 `src/pages_ownerV2/decision/components/StepSign.vue` and V0 `@/pages_owner/decision/components/StepSign.vue` using `@/apiV1/auth`; 2026-12-03 bug7248 commit `15f7056` fixed V2 election signing using the V0 upload API.
- Group election uses `src/pages_ownerV2/elect/components/StepChooseGroup.vue` with counts from `allChecked`/`groupRange` and prompts `已选N/4位`/`至少还需选4名`; old `voteStore.electChecked` sessionStorage residuals backfilled by old group ids inflate counts, so `next()` rebuilds it from current groups.
- The `4~4` root cause was `StepChooseGroup.vue:9` and `StepChoose.vue:11` rendering `{{ detailInfo.min }}~{{ detailInfo.max }}`; empty group `minOptionNum` fell through `|| optionNum` to 4.
- `optionNumRangeText` was added to show only the upper bound when lower is missing or >= upper, and `getDetail` uses `Number(minOptionNum) > 0` to handle `0`, `'0'`, and empty values.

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