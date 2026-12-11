# 摘要
于 2026-07-30, commit 0ae4ef90095298957c3c983015b41a1e54505e71 in repository 太仓G/zhi1-web-admin was recorded as decision_id -G/zhi1-web-admin-0ae4ef90-bug_root_cause with dedup_key bug_root_cause:1d228bcda337ec9c. The change, titled "refactor(DecisionRangeTable.vue, detail.vue): Improve table selection logic and data handling (record)", listed changed files ../components/DecisionRangeTable.vue, src/views/estate/generalDecision/detail.vue, src/views/estate/maintainDecision/detail.vue, and src/views/estate/ownerDecision/detail.vue. It updated DecisionRangeTable.vue with a new rowSelectable method based on edit permissions and voting state, modified getList to handle null responses by keeping table data as an array and total count at zero, and enhanced detail.vue tab-change handling so the decision range table refreshed and laid out correctly.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...md ===
---
decision_id: -G/zhi1-web-admin-0ae4ef90-bug_root_cause
source_repo: 太仓G/zhi1-web-admin
提交_sha: 0ae4ef90095298957c3c983015b41a1e54505e71
created: 2026-07-30
dedup_key: bug_root_cause:1d228bcda337ec9c
memory_type: bug_root_cause
changed_files: .../components/DecisionRangeTable.vue,src/views/estate/generalDecision/detail.vue,src/views/estate/maintainDecision/detail.vue,src/views/estate/ownerDecision/detail.vue
---

# refactor(DecisionRangeTable.vue, detail.vue): improve table selection logic and data handling（记录）

- Updated `DecisionRangeTable.vue` to introduce a new `rowSelectable` method for enhanced row selection logic based on edit permissions and voting state.
- Modified the `getList` method to handle potential null responses more gracefully, ensuring the table data is always an array and total count defaults to zero.
- Enhanced `detail.vue` to streamline the handling of tab changes, ensuring the decision range table is properly refreshed and laid out after changes, improving overall user experience.


<!-- MEMORY_FIELDS
{
  "event_name": "decision_range_refactor",
  "goal": "Record decision range refactor",
  "summary": "On 2026-07-30, commit 0ae4ef90095298957c3c983015b41a1e54505e71 in repository 太仓G/zhi1-web-admin was recorded as decision_id -G/zhi1-web-admin-0ae4ef90-bug_root_cause with dedup_key bug_root_cause:1d228bcda337ec9c. The change, titled \"refactor(DecisionRangeTable.vue, detail.vue): Improve table selection logic and data handling (record)\", listed changed files ../components/DecisionRangeTable.vue, src/views/estate/generalDecision/detail.vue, src/views/estate/maintainDecision/detail.vue, and src/views/estate/ownerDecision/detail.vue. It updated DecisionRangeTable.vue with a new rowSelectable method based on edit permissions and voting state, modified getList to handle null responses by keeping table data as an array and total count at zero, and enhanced detail.vue tab-change handling so the decision range table refreshed and laid out correctly.",
  "ranges": "12-18",
  "source_extraction_id": "974fcc05cd9743458db00175cf8aaba2",
  "version": 1,
  "memory_type": "events"
}
-->