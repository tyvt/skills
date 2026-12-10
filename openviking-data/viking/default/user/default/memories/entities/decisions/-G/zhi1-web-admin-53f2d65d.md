---
decision_id: -G/zhi1-web-admin-53f2d65d
source_repo: 太仓G/zhi1-web-admin
commit_sha: 53f2d65defafeb41b473be4686e22c26f989fd57
created: 2026-07-29
dedup_key: e3d6e42cc1663559
---


# refactor(detail.vue): 将按钮可见性的 v-show 替换为 v-if

- 更新了 `detail.vue` 中的按钮可见性条件，改用 `v-if` 而非 `v-show`，确保操作按钮仅在业务已提交且用户具备相应权限时才渲染。
- 此改动提升了代码的清晰度和可维护性，并通过避免不必要的按钮渲染改善了用户界面。


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->