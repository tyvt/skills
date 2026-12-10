# Lease Contract Question Mark Image Update（记录）
In 苏州市房地产监测V3, the two question mark hints for lease contract filing, "产权证类型" and "产权证书编号", were changed to hint images aligned with the 苏找房 verification module, and the work was completed and submitted as 0bfec58dd.

## Changes
- `PropertyVerifyDialog.vue` image-related changes replaced both "?" hint texts with hint images from the 苏找房 project.
- The "产权证类型" question mark corresponds to 苏找房 `tipComponent type=4`; its tooltip has two certificate-cover columns (left: 房产证 examples with a new red 房屋所有权证 and an old dark cover; right: 不动产证 example with a red cover).
- The "产权证书编号" question mark corresponds to 苏找房 `tipWarrant` and dynamically switches red-box-annotated register diagrams by region and certificate type.
- Region handling matches 苏找房: `RD002=工业园区` shows the dedicated industrial park diagram.

## Validation and Ownership
- Audit status was valid and was last checked at 2026-11-28T05:16:35+08:00.
- A full-library check hit 3/3 involved files (`PropertyVerifyDialog.vue`, `lease-contract-helpers.js`, `lease-contract-real-api-flow.spec.js`) and 1/2 key symbols (`PropertyVerifyDialog`); the code state matched the memory description.
- Verification evidence: extracted source=workbuddy, project=苏州市房地产监测V3.
- Involved files: `PropertyVerifyDialog.vue`, `e2e/fixtures/lease-contract-helpers.js`, `e2e/presale/lease-contract-real-api-flow.spec.js`; project: 苏州市房地产监测V3; source session ID: 3112e935-8b6c-4c36-bde1-da3d29bbabd9; code baseline: none.

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "lease_qmark_image",
  "source_extraction_id": "dc894913bd594dfcaeb7341f5b49da92",
  "version": 2,
  "memory_type": "entities"
}
-->