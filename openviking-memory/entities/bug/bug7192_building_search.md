# Bug 7192 Fuzzy Building Number Search（记录）
Owner committee election voting details cannot fuzzy-search building numbers in the decision range; the root cause is an exact-match SQL filter in the backend mapper.

## Description
- ZenTao bug 7192: "业委会选举表决详情，楼幢号不能模糊搜索" (voting-detail building-number fuzzy search).
- Acceptance: entering "10" in the voting detail page's decision-range building number must fuzzy-match "10幢" houses, consistent with the apply detail page.
- Verification requires agent-browser screenshot evidence plus user confirmation before commit, push, and ZenTao write-back.

## Root Cause
- DecisionRangeMapper.xml:320-323 (statement selectTMfDecisionRangeIdList, used by page()) filters police_no with upper(police_no) = upper(#{policeNo}) — an exact match.
- Working apply-side OwnerCommitteeElectionRangeMapper.xml:106-108 uses police_no like concat('%',#{policeNo},'%').
- Both frontends send policeNo identically; the difference is purely backend SQL, so a frontend-only change cannot fix it.
- constructionNo already uses like at DecisionRangeMapper.xml:316-319.

## Fix Location and Constraints
- Conflict: the handoff designated frontend submodule zhi2-web-admin as the fix location, but evidence points to the backend mapper in the estate-manage repo.
- Backend repo D:/repository/estate-manage is on shared develop/v2.6.2 with 14 dirty submodules.
- No local backend is available; frontend :8193 proxies to a remote gateway that needs a token and returned 0 rows even unfiltered.

## Chain State
- chain_id=bug7192-表决详情楼幢号模糊搜索, hop=1 of maxHops=10, with eight unfinished items; the chain continues.
- A markdown handoff was written for hop=2 and scheduled with a fresh DTSTART; no production code was changed.

<!-- MEMORY_FIELDS
{
  "category": "bug",
  "name": "bug7192_building_search",
  "source_extraction_id": "c3e6100f64344e0b88abcd84d976cbb3",
  "version": 1,
  "memory_type": "entities"
}
-->