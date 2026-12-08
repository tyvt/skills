# ZT1497 Budget/Final Accounts Deep Link
This is the ZenTao 1497 task for read/unread announcements and budget/final-account deep links that require selecting a repair application before opening the matching detail tab.

## Scope
- Approved scope covers msgUrl changes, a C-end endpoint to query applications by project, an application selection page, and announcement read/unread UI; the G-end frontend stays unchanged.
- Budget and final-account deep links use relBusinessId rather than relBusinessCode as projectId; estimate deep links remain word-for-word unchanged.
- The shared public NoticeList component is used in six places and must not be modified.

## Decisions
- The approved plan version was 2, human-confirmed with approved_sha256 a52cb1b4...d077 after a review score of 86/100; further user questioning is forbidden.
- The external landing point stays in zhi2-autonomy PublicityOwnerController and PublicityOwnerServiceImpl with Feign data access; moving it to zhi2-maintenance requires plan_review and renewed user confirmation.
- New response VO fields must match the frontend mapApplyRow contract: maintenanceApplyNo, maintenanceName, sortName, facilityName, displayState, and applyTime, or expose equivalent keys.

## Current Status
- As of 2026-12-08, hop6 is in progress: the backend endpoint and compile validation are pending, the frontend build has not run because node_modules is empty, and ZenTao writeback has not started.
- The zhi2-property read/unread backend changes are uncommitted and must be included in delivery; dev-v0 stash@{0} must remain untouched.
- The verification gate requires real-device screenshots, embedded evidence, and user confirmation before submission, push, or ZenTao writeback.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "software_project",
  "name": "zt1497_deep_link",
  "source_extraction_id": "632e910d388f4c1baa9abe6513848abd",
  "version": 1,
  "memory_type": "entities"
}
-->