# Enterprise Change Return View（记录）
In Suzhou Real Estate Monitoring V3's zhi2-web-admin, clicking Back in enterprise or developer change edit mode either left the URL in formMode=edit or reset it to formMode=view without saving drafts, while an E2E empty-title matcher caused false assertions.

## Problem and Analysis
- In enterprise change edit mode, clicking Back reset the URL to formMode=view and did not save drafts; re-entry showed server original values.
- In developer basic information change edit mode, editing a contact and clicking Back left the URL at formMode=edit; the detail page did not show the Change button and could show the unsaved contact.
- E2E file company-record-change.spec.js used getByText(''), which matched an empty title node when the test account's contact value was empty.
- The test asserted detail-page echo only when the contact value was non-empty; case 01b first failed because of this false match.
- Earlier analysis proposed fixing empty-title matching and either saving drafts on return or defining a clear reset behavior; that source conversation described only the phenomenon.

## Resolution
- The E2E assertion was changed to check detail-page echo only when the contact value was non-empty.
- After the fix, returning changed the URL to formMode=view, the detail page showed the Change button again, and no unsaved contact appeared.
- Re-entering change mode kept server original values and did not restore the unsaved draft.

## Files
- zhi2-web-admin/e2e/company/company-record-change.spec.js and zhi2-web-admin/src/views/company/institutionRegister/index.vue.
- zhi2-web-admin/src/views/company/companyManagement/companyBasicInfo/detail.vue and zhi2-web-admin/src/views/company/companyManagement/change/detail.vue.
- zhi2-web-admin/src/views/company/companyManagement/components/DeveloperBasicInfoDetail.vue and zhi2-web-admin/src/views/company/companyManagement/components/companyBasicInfoShared.js.
- zhi2-web-admin/src/views/toB/companyRecord/detail.vue and zhi2-web-admin/src/mixins/detailMixins.js.
- zhi2-web-admin/src/components/OperationBtnGroup/index.vue.

## Validation and Provenance
- Validation command "cd zhi2-web-admin && npx playwright test e2e/company/company-record-change.spec.js -g "01 企业端|01b"" passed cases 01 and 01b.
- Project: Suzhou Real Estate Monitoring V3; source session: db089cf1-03c8-448c-a942-78bec363a420; code baseline: none.
- Evidence: extracted source=cursor project=Suzhou Real Estate Monitoring V3; source file 苏州市房地产监测V3/113.md.
- Earlier audits marked the pattern valid on 2026-11-27T12:50:12+08:00 with formMode/getByText/01b hits and on 2026-11-28T15:12:49+08:00 with the empty-title mismatch confirmed.

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "change_return_view",
  "source_extraction_id": "d7c170628d6a43919ae65a37e33adb8a",
  "version": 2,
  "memory_type": "entities"
}
-->