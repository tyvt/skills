# Summary
On 2026-12-09, the user reported seeing two '暂无数据' (no data) messages on the '决策记录' (decision record) page. Investigation identified the page as `pages_ownerV2/decision/common/DecisionResult.vue` and found the root cause: `CardList.vue:8` renders its own ZsEmpty when `list` is empty while `DecisionResult.vue:17` also renders a separate ZsEmpty, so both display at once. Search also located ZsEmpty usages in `ZsEmpty.vue:12`, `CompanyInfoDialog.vue:26`, `pages_ownerV2/decision/index.vue:12`, and `optional/DecisionResult.vue:21`. Only the root cause was located; no fix was applied.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 显示了  两个  暂无数据
...
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 截图是「决策记录」页面（最近一次决策 + 决策记录 + 修改决策），对应 `common/DecisionResult.vue`。它本身只有一个 `ZsEmpty`，第二个空状态很可能来自 `CardList` 子组件。我核实一下。
...
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 根因找到了：`CardList.vue:8` 自带一个 `ZsEmpty`，而 `DecisionResult.vue:17` 在外部又放了一个，列表为空时两个同时显示。我再核对下另外两个决策结果页是否同样重复，以确定修复范围。

<!-- MEMORY_FIELDS
{
  "event_name": "duplicate_empty_state",
  "goal": "Locate duplicate empty state",
  "summary": "On 2026-12-09, the user reported seeing two '暂无数据' (no data) messages on the '决策记录' (decision record) page. Investigation identified the page as `pages_ownerV2/decision/common/DecisionResult.vue` and found the root cause: `CardList.vue:8` renders its own ZsEmpty when `list` is empty while `DecisionResult.vue:17` also renders a separate ZsEmpty, so both display at once. Search also located ZsEmpty usages in `ZsEmpty.vue:12`, `CompanyInfoDialog.vue:26`, `pages_ownerV2/decision/index.vue:12`, and `optional/DecisionResult.vue:21`. Only the root cause was located; no fix was applied.",
  "ranges": "0,187,209",
  "source_extraction_id": "9c195cee9c444420ad20248ec206d5d8",
  "version": 1,
  "memory_type": "events"
}
-->