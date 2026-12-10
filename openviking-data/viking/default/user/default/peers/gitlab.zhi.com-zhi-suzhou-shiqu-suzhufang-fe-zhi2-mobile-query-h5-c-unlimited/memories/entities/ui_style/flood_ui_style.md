# 摘要
# Flood C-End UI Style Rules
This card records design fidelity requirements and style audit results for the Suzhou flood-control H5 app.

## Design Fidelity
- The authoritative artifact `artifacts\design-mine-mine.webp` (820×1800 = 410×900@2x) required 100% fidelity for colors, radius, spacing, and font sizes.
- On 2026-11-27, only fonts below 14px were raised to 14px across 25 files and 223 places: 206 CSS px, 9 ECharts `fontSize: 12`, 2 rpx, and 6 SVG `setAttribute` cases.
- Fonts already at or above 14px were left unchanged; 390×844 checks showed `.notice-text`, `.key-title`, `.key-row-label`, `.stat-label`, and `.todo-sub` at 14px plus `.key-row-value` at 18px and `.card-title` at 15px.
- Screenshot `C:\Users\Administrator\AppData\Local\Temp\font14-home-20261127-172859.png` must not be deleted before user confirmation.

## Style Audit
- On 2026-12-07, `src/styles/theme.css` form-class usage was `sec-item-label` in 1 file, `seg-choice` in 1 file, `choice` in 5 files, and `stepper-button` in 3 files.
- `.bottom-nav-image` was used only by `src/components/BottomNav.vue`, with global rules in `theme.css:69` (21px) and `:72` (selected `saturate(1.9)`), and a scoped override in `BottomNav.vue:32` (24px) after use at `:22`; changing the scoped rule did not affect other components.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "ui_style",
  "name": "flood_ui_style",
  "source_extraction_id": "0986387b88864528bc28e564b91679e1",
  "version": 1,
  "memory_type": "entities"
}
-->