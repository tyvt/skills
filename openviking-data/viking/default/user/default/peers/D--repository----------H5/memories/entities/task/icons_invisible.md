# App Icons Invisible In H5（记录）
New issue on 2026-12-10, after the Tailwind style fix, where all icons were invisible in the Suzhou lease H5.

## Report
- On 2026-12-10, after styles rendered normally on port 8772, the user's `ui_verify` feedback was "所有icon看不到了" (all icons cannot be seen).
- The assistant began investigating the invisible icons; no root cause or fix was confirmed by the end of this session.

## AppIcon Component
- `src/components/AppIcon.vue` renders each icon as an inline `<svg viewBox="0 0 24 24" fill="currentColor" class="w-[1em] h-[1em]" aria-hidden="true" focusable="false">` with `<path :d="pathD" />`, inside a `<text class="inline-flex items-center justify-center align-middle leading-none shrink-0" v-bind="$attrs">` wrapper.
- `pathD` comes from an `ICONS` map of Material-style path strings (add, add_circle, arrow_drop_down, calendar_month, check, check_circle, delete, description, download, expand_more, image, info, lock, person, radio_button_unchecked, real_estate_agent, save, warning) with `ICONS.info` as fallback.
- `src/pages/leaseContract/index.vue` uses AppIcon 7 times, including `<AppIcon name="add" class="text-[20px]" aria-hidden="true" />` in the "发起备案申请" button plus `real_estate_agent`, `check_circle`, `radio_button_unchecked`, and `person` icons.

## Investigation State
- Some AppIcon usages still carry `style="font-variation-settings: 'FILL' 1;"` even though AppIcon uses inline SVG paths.
- A CSS search found uni-app button styles in `dist/build/h5/assets/uni.0855830f.css` and base64 SVG data in `dist/build/h5/assets/index-Dm5TN5NB.css`.


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "task",
  "name": "icons_invisible",
  "source_extraction_id": "a0b42d316da0437c9dc487e0125f0c51",
  "version": 1,
  "memory_type": "entities"
}
-->