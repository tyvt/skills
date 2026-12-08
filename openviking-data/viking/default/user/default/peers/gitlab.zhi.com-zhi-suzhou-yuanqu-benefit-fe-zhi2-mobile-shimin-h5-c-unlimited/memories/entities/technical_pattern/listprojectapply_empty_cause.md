# listProjectApply Empty Root Cause
Direct G-side query listProjectApply?id=64162 returned total=0 rows=[], proving the empty result is unrelated to user-visible community checks.

## Root Cause
- Historical business filters in MaintenanceApplyServiceImpl.java:222-234, including `.isNull(maintenanceProjectCode)`, exclude real historical applications because they are already linked to a project.
- The deep-link entry reuses the create-project select-apply endpoint, causing a semantic mismatch with the intended query.

## Status
- Finding recorded on 2026-12-08; the code was already finalized and compiled, and no code change was made in this session.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "technical_pattern",
  "name": "listprojectapply_empty_cause",
  "source_extraction_id": "2cf39149aaa74997bd6117694e12c9f4",
  "version": 1,
  "memory_type": "entities"
}
-->