# Inspection Label Role Determination（记录）
Zentao 6774 aligned flood-season inspection labels with the G-end: government accounts (street/community/district/city) show "派出巡查组" and property personnel show "出动人员(人次)".

## Solution
- `src/pages/inspection/index.vue` changed `isPropertyRole` to use authoritative getInfo fields `terminalType` and `isCompanyAdmin` instead of the old `roleKey`
- New `src/utils/terminalUser.ts` caches authoritative fields first with old `roleKey` fallback; payload fields unchanged
- `isBPractitioner` equals `terminalType === "B" && !isCompanyAdmin`

## Verification
- H5 uses `sessionStorage` keys `flood-token-v1` / `flood-login-user-v1`
- Both roles were verified by seeding sessionStorage and mocking getInfo via `network route`, without a real property account
- `npm run build:h5` exited 0; agent-browser screenshots confirmed both labels; the "内部服务器错误" toast came from an unrelated template-list API

## Outcome
- Zentao 6774 metadata: product=79, project=141, execution=142, openedBy=lichandan
- Dev branch commit `8f93cba` pushed (`d44fb19..8f93cba`) on 2026-12-03
- Zentao 6774 written back as resolved/fixed with comment attachments fileID 25551 and 25552
- Handoff chain terminated after section 4 was cleared; no next hop

<!-- MEMORY_FIELDS
{
  "category": "frontend_notes",
  "name": "inspection_label_role",
  "source_extraction_id": "9c7aa9921ae14ab69a41b473a28b43d0",
  "version": 1,
  "memory_type": "entities"
}
-->