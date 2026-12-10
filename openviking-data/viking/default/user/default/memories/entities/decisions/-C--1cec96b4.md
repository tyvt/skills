---
decision_id: -C--1cec96b4
source_repo: 苏住房防汛C端
commit_sha: 1cec96b4d6efc5af50f0796fc8ada0b26c52e97d
created: 2026-11-17
dedup_key: 94ff232550683e14
---

# fix(数智): 区域 chips 封顶到区县，参考 G 端不再全部展示到街道/社区



- 抽出 src/pages/data/regionTabs.ts 纯函数 flattenRegionTabs：全树取 type='0' 区县节点，市级(A)前置全市，无区县回退第一级，不递归街道/社区，按 deptId 去重（对齐 G 端 largeScreen/utils.js fetchPortalDeptRegionTabOptions）
- index.vue 改为引入该纯函数
- 新增 tests/region-tabs.test.ts unit（空树/区县/街道回退/多A/去重）
- e2e 更新区级用例并新增市级、街道用例

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->