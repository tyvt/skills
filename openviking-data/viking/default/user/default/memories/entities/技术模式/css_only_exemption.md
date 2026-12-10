# CSS-Only Change Exemption and Redtip 验证 Workflow
In the 物业手持B端 (shimin-h5) project, CSS/text-only changes use a CSS-only exemption that skips the baseline build and is closed out with strict artifact and delivery checks.
## Change Scope
- CSS-only changes (color values, template text nodes, CSS blocks) declare the exemption at change start and need no baseline build.
- The bug7315 redtip hint text originally appeared in 6 files (record/add.vue plus 5 issue dialog components); only 5 target entries were fixed, with TransferDialog and UrgeDialog left out.
- Two old phrases must be verified as cleared from artifacts: "最多上传9张图片" and "请上传 大小不超过".
## Verification
- Build checks must grep both old phrases and define the 5-entry chunk exclusion boundary, to avoid ambiguous or incomplete judgments.
- Before screenshot assertions, confirm localhost:8182 serves the current dist (restart or clear cache if needed) to avoid stale-build results.
- Before commit, run git status --short and explicitly git add the 5 target files to avoid staging env/ or public/version.json.
- Re-review the plan after any post-approval revision; after approval bind approved_sha256 and approved_version and require human confirmation.

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "css_only_exemption",
  "source_extraction_id": "a54e2f096a1d4f7eb22d2b172fbbfb72",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "css_only_exemption",
  "source_extraction_id": "a54e2f096a1d4f7eb22d2b172fbbfb72",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "css_only_exemption",
  "source_extraction_id": "a54e2f096a1d4f7eb22d2b172fbbfb72",
  "version": 1,
  "memory_type": "entities"
}
-->