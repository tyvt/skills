# 摘要
- `toMediaPath` must not include `/zs-fym/` extraction logic that wrongly rewrites generic URLs (e.g., homepage icons).
- Split rich-text-specific logic into `toRichTextMediaPath`; `resolveMediaUrl` should output full URL in the SuFuBan container.
- Verify changes against `ZsRichText.vue`, `utils/index.js`, `utils/sfb.js`, `api/gateway.js`, `ZsImage.vue`, `utils/formatter.js`, and related pages.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "media_path_handling",
  "source_extraction_id": "becbd0192a5e4eef9a825bdcb171efd1",
  "version": 2,
  "memory_type": "preferences"
}
-->