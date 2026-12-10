# 禅道 Bug 7188 Election Duplicate Save
Zentao bug 7188 is a frontend duplicate-save defect in the Wuxi Xishan V2 zhi2-web-admin submodule; as of 2026-12-03 hop4 verified the anti-duplicate fix works, but a successful save is still blocked by a business prerequisite.

## Goal and Constraints
- Defect: Zentao 7188 "【锡山物管】业委会选举申请新增保存多次点击产生重复数据" (owners-committee election apply, rapid save clicks create duplicate data).
- Acceptance: rapid save clicks create only 1 record; after fix, browser verification plus user confirmation, then commit/push and Zentao writeback with screenshots.
- chain_id=`bug7188-election-duplicate-save`, maxHops=10; handoff doc marked hop=3 handing off to hop4; section 4 was non-empty so work continued (hop<10).

## Fix and Verification
- Fix in `zhi2-web-admin/form.js`: debounce(500ms) plus a flag around the `/autonomy/ownerCommitteeElection` POST; not yet committed.
- Native network capture: 6 rapid "保存" clicks produced exactly 1 POST to `ownerCommitteeElection`, confirming the debounce+flag fix works.
- The single POST returned 400 due to business prerequisite "业委会选举征集确认单未公示通过" (candidate confirmation not publicized), so no record was created; the "1 record" screenshot is still pending.

## Key Findings
- The add URL must include `?formMode=add`: formMode comes from the route query; without it decisionWay is disabled yet required, blocking valid submission - likely why earlier hops could not save.
- Preparatory-apply API `/autonomy/preparatoryApply/page` (GET) filters `bizState=2&complexId=...`; browser fetch intermittently returned 404/fake 200, so retry.
- Area "阳光物业验收测试" had no preparatory application; switched to "金水湾" (complexId=1990956216414023681) with application number YW2025645.
- decisionWay=0 (分组) disables the committee-count min/mix fields, simplifying form filling.
- Candidate-confirm businessName=`ownerCandidateConfirm`; form candidateConfirmId was undefined in the POST, so a publicized preparatory application is still needed.

## Handoff
- 2026-12-03 P0 handoff doc `D:/plan/无锡锡山V2/HANDOFF-CHAIN-bug7188-election-duplicate-save-hop5-20261203-0946.md` (9 sections; section 5 has chain_id/hop=5/maxHops=10; section 4 lists 4 pending items).
- Next hop5 scheduled `schedule-a33ab457-...`, one-time delivery 09:47:18, target=new.
- Pending: find a publicized candidate-confirm application for a successful save, capture a full-page screenshot to %TEMP% with timestamp plus read_image self-check and inline image; after user confirmation commit/push only form.js and comment on Zentao 7188 with the image, then clean temp scripts.

<!-- MEMORY_FIELDS
{
  "category": "禅道缺陷",
  "name": "zentao_bug_7188",
  "source_extraction_id": "99612a18ce1947cc8d77c9c4d2565ffc",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "禅道缺陷",
  "name": "zentao_bug_7188",
  "source_extraction_id": "99612a18ce1947cc8d77c9c4d2565ffc",
  "version": 1,
  "memory_type": "entities"
}
-->