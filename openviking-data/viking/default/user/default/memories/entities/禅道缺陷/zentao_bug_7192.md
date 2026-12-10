# 禅道 Bug 7192 Fuzzy Building Number Search in Vote Details
Zentao bug 7192 requires decision-range building number `policeNo` input `10` in vote details to fuzzy-match `10幢`, consistent with application details, and the user chose the backend estate-manage solution rather than a frontend workaround.

## Root Cause and Fix
- Root cause: `DecisionRangeMapper.xml` L133/L321 used exact matching `upper(police_no) = upper(#{policeNo})`; the correct `like` template was at L317-L318, and `OwnerCommitteeElectionRangeMapper.xml:107` used `police_no like`.
- Fix is in `selectTMfDecisionRangeList` (L96/L133, used by `/page`); it was local and uncommitted, and there was no local fixed backend.
- The approved approach chose the backend estate-manage fix instead of a frontend workaround.

## Review and Implementation
- Review passed with 88/100 and 0 P0 issues; P1/P2 notes covered missing unit tests for L133/L321, `like` wildcard escaping wording, and build-status wording; build-status was resolved by relying on handoff section 7 rc=0 with unchanged SHA and moving `session-3161dc8e8484-bug7192.md` into approved/human_confirmed=true.
- On 2026-12-03 the user confirmed implementation; approval metadata was status approved, human_confirmed true, approved_sha256 `870767e9…5a328`; L133-134 and L321-322 were byte-identical, one edit used the L317-L318 template preserving indentation and `upper()`, generating `like concat(concat('%', upper(#{policeNo})), '%')`; grep found exactly 2 matches and no wrong edits.
- The edit changed both exact-match locations consistently and did not alter unrelated mapper logic.

## Validation Status
- Gateway HTTP curl was 200 without redirect; hop1 old-gateway reproduction passed; the local uncommitted fix compiled, but Zentao writeback, screenshot/user confirmation, commit/push, and panel writeback remained pending.
- The handoff decisionId `212808346151160627` was wrong because it missed the trailing `2`; the correct ID `2128083461511606272` had 1009 decisionRange rows containing `policeNo="10幢"` (garbled in GBK display); the wrong ID returned code 500 "未查询到表决信息" and total=0; the vote list proved the gateway had data such as 花海家园.
- With the correct ID, `policeNo=10` still returned 0 rows because development gateway backend `172.10.6.1:8080` ran the old exact-match code; hop10 had to select a locally fixed backend or deploy the gateway before screenshot/user confirmation.

## Handoff Chain and Cost Limit
- Cost handoff used handoff documents plus scheduled tasks: bug7192 first handed off to hop4 on 2026-12-03; the 155k cost limit after edit/grep handed off to hop5 with `new_once` at 10:15:13 +08; hop5 document `D:/plan/无锡锡山V2/HANDOFF-CHAIN-bug7192-表决详情楼幢号模糊搜索-hop5-20261203-1014.md` had non-empty section 4, no termination, and no background tasks.
- Earlier chain rules said AGENTS.md/chain reminders disabled maxHops and termination depended only on section 4 being empty; in hop9 the document was treated as authority and recorded hop=10/maxHops=10; if hop10 hit the limit again it had to report termination.
- hop9 wrote `D:/plan/无锡锡山V2/HANDOFF-CHAIN-bug7192-表决详情楼幢号模糊搜索-hop10-20261203-1048.md` with 9 sections and scheduled hop10 as `schedule-2c329b83-c0ee-4f0c-8414-1cd39ed62a24`, `new_once`, at 2026-12-03 10:49:05 +08:00.


<!-- MEMORY_FIELDS
{
  "category": "禅道缺陷",
  "name": "zentao_bug_7192",
  "source_extraction_id": "dc5d88a2ebaf46af9a178aaadf6bdbae",
  "version": 2,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "禅道缺陷",
  "name": "zentao_bug_7192",
  "source_extraction_id": "dc5d88a2ebaf46af9a178aaadf6bdbae",
  "version": 2,
  "memory_type": "entities"
}
-->