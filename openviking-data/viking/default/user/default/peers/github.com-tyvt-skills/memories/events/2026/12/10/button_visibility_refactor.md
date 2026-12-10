# 摘要
# Summary
On 2026-12-10, detail.vue button visibility was refactored from v-show to v-if so action buttons render only when the business is submitted and the user has appropriate permissions; the change aimed to prevent unnecessary rendering.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...# refactor(detail.vue): replace v-show with v-if for button visibility

- Updated button visibility conditions in `detail.vue` to use `v-if` instead of `v-show`, ensuring that action buttons are only rendered when the business is submitted and the user has the appropriate permissions.
- This change enhances the clarity and maintainability of the code, improving the user interface by preventing unnecessary rendering of buttons....


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "event_name": "button_visibility_refactor",
  "goal": "Record UI refactor",
  "summary": "On 2026-12-10, detail.vue button visibility was refactored from v-show to v-if so action buttons render only when the business is submitted and the user has appropriate permissions; the change aimed to prevent unnecessary rendering.",
  "ranges": "34-36",
  "source_extraction_id": "32acfde10f4e4158a02727513d967dac",
  "version": 1,
  "memory_type": "events"
}
-->