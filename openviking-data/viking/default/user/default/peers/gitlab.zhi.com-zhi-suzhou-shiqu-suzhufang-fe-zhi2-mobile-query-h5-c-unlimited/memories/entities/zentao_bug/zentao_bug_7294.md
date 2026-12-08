# Zentao Bug 7294
Management APP inspection-item role mismatch bug in the Su Housing Flood C-end mobile query H5; the user proposed removing the `subject=property` query parameter for mid-flood/post-flood inspection template URLs.

## Ticket And Symptom
- Link: http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7294; opened by lichandan at 2026-12-04 18:46:50; type codeerror; status active.
- Title: management APP, when a community role opens mid-flood inspection or post-flood check pages, inspection items display property-role items configured in warning matters; items should display according to the role in warning management.
- Street, community, district/county, and municipal housing-bureau roles all show this behavior.
- `zt_action` had no comments; actions were opened and assigned at 2026-12-04 18:46:50, then edited at 2026-12-04 18:49:29 and 2026-12-04 18:50:08.

## Proposed Fix
- The user stated that for mid-flood/post-flood, `v2.0/safety/flood/inspection/template?eventId=2128790155313672193&inspectionStage=3&subject=property` should simply drop the `subject=property` query parameter.
- Target URL after the proposed fix keeps `eventId` and `inspectionStage` while omitting `subject=property`.
- No fix had been committed in the observed session; investigation was still locating URL construction and subject handling.

## Investigation Context
- The relevant code area was `src/pages/inspection/index.vue`, where subject lock/default logic, URL parts including `eventId`, and submit draft values are handled.
- Work started from repository `D:/repository/苏住房防汛C端` on branch `dev`, with a clean worktree at HEAD `3337165af6bd` during the 2026-12-07 session snapshot.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "zentao_bug",
  "name": "zentao_bug_7294",
  "source_extraction_id": "88f5fe14d48d4261aedbdc26cbddfb4f",
  "version": 1,
  "memory_type": "entities"
}
-->