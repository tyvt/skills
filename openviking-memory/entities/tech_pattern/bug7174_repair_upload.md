# Bug 7174 Repair Upload（记录）
ZenTao 7174 on 2026-12-02 concerned repair upload broken images and DB paths in zhi2-mobile-shimin.

## Code Paths
- `ZsUploader.vue:199` ran `fileSite` through `resolveMediaUrl` and emitted the result to `str` at `:242`.
- `submit.vue:336` split `','` and submitted relative paths instead of server absolute paths.
- `ImageGrid.vue:26-31` passed `props.list` directly to `uni.previewImage` with no URL resolution, while thumbnails worked because base64 DOM watermark was applied at `:179-196`.

## Diagnostics
- Tests showed `/zhi2-dev/<key>` returned 200 `image/png`, but `/api/v2.0/zhi2-dev/<key>` and `/szf/zhi2-dev/<key>` returned 404 JSON.
- The `2024/y/g/c/` prefix was empty in object storage; the true cause needed an on-device choice.

## Outcome
- Plan `D:\plan\苏住房C\session-20261202-bug7174.md` passed plan_review with sha `cb4689de`, the user selected "确认实施" and approved.
- `uni build` succeeded and `http://localhost:8187/` served the latest build version `d6a0786f`.
- The panel test account could fill forms but was blocked by arithmetic captcha `0+2=?` with `type="number"` allowing digits only, so the fix did not land and was handed off hop1/10 with `HANDOFF-CHAIN-bug7174repair-hop1-20261202-1825.md`, schedule 18:25:04 / `schedule-28203e14`, and session `session-30a00185`.
- After login, the next step was to decide relative resolution versus object missing, then change `ZsUploader` rawUrl/emit/delete matching and perhaps `ImageGrid.preview`, rebuild, screenshot, confirm, push, and write back.

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "bug7174_repair_upload",
  "source_extraction_id": "6f7d4624afe74dd9a4572d8e6e54c2f4",
  "version": 1,
  "memory_type": "entities"
}
-->