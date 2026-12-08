# Zentao 1497
ZenTao issue 1497 tracks the Park V2H5 budget/final-account announcement deep-link and read/unread work.

## Requirements
- Add read/unread state for announcements, including a table and APIs.
- Implement a C-end endpoint to query maintenance applications by project, modeled on the G-end feature.
- Make budget/final-account announcement deep links first select a maintenance application and then open the matching detail tab.

## Scope And Decisions
- The approved implementation plan was version 2, human-confirmed, and tied to approved_sha256 a52cb1b4...d077.
- User-confirmed scope covers msgUrl changes, the C-end project-application query endpoint, the selection page, and announcement read/unread UI; G-end frontend changes are excluded.
- The approved backend branch is yuanqu-wg; implementation, the read-status UI, and that branch were user-confirmed with no further questions allowed.
- The external project-apply list API lands in zhi2-autonomy PublicityOwnerController/PublicityOwnerServiceImpl and fetches data through Feign; moving it to zhi2-maintenance requires plan_review and user confirmation.

## Constraints
- The public NoticeList is shared by six places and must not be changed; G-end frontend changes and estimate deep-link wording are excluded.
- relBusinessCode is not the projectId; budget/final-account links use relBusinessId.
- The backend submodule root is D:/repository/estate-manage rather than the Park V2H5 frontend repository.

## Completion Gate
- Completion requires announcement click to application selection to detail tab, read/unread UI working, backend and frontend builds passing, user confirmation, commit and push, and ZenTao writeback with a screenshot.
- Frontend real-device verification with screenshots must precede commit, push, and writeback.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "issue_tracker",
  "name": "zentao_1497",
  "source_extraction_id": "18da1e89446b4a50af46f77a51f625b8",
  "version": 1,
  "memory_type": "entities"
}
-->