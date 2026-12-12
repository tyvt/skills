---
decision_id: i-H5-9982a727-bug_fix
source_repo: i淮安H5
commit_sha: 9982a727e77ac711719c5cb3587c95199fa2b574
created: 2026-11-04
dedup_key: bug_fix:6a15e9b0f70947b7
memory_type: bug_fix
---

# fix(assetsPublicity): 进入页面前补全小区信息，修复名称与数据不显示



从首页快捷入口进入时 userStore.project 为空导致资产接口无小区 ID；
对齐公共收益页在 onShow 先 ensureProjectInfo 再请求数据，并增加名称展示回退。
(移植自 dev_wuxi-sfb a790f5a，适配 dev 现有结构)

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->