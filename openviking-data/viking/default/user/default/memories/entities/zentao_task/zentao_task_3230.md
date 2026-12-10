# Zentao Task 3230 - Certificate List Status Label Change（记录）
Zentao task 3230 changes the filing status label to business status in two certificate management lists; code changes, verification, and commit push are complete, leaving only ZenTao write-back and cleanup.

## Task and Handoff
- ZenTao task 3230: 【房产】项目证书管理-不动产证书与建筑工程施工许可证列表的备案状态需要调整为业务状态, in project 200/execution 201, opened by zhunan and assigned to tiany on 2026-12-09.
- `chain_id=zentao3230-cert-bizstate-label`; hop=2; maxHops=10; main workspace develop/v3.0.0; do not enter or modify other people's worktrees.
- Handoff document: `D:\plan\苏州市房地产监测V3\HANDOFF-CHAIN-zentao3230-cert-bizstate-label-hop2-20261209-1153.md`; plan document `session-436c9ce7-ce2a-4e62-b882-ec9a442d8e6e.md` was approved.
- The user already confirmed in the verification gate and authorized commit push plus write-back; no second confirmation is needed.
- Completion criteria: ZenTao 3230 done plus work hours, assignment, and attached images verified in the DB, and process artifacts removed.

## Completed Work
- Changed `zhi2-web-admin/src/views/projectManagement/certificate/consLic/components/LicTable.vue:76` and `zhi2-web-admin/src/views/projectManagement/certificate/stateLandLic/components/StateTable.vue:78` to `label: '业务状态'`.
- Reference files were `zhi2-web-admin/src/views/projectManagement/certificate/planLic/components/PlanTable.vue:83` and `zhi2-web-admin/src/constants/bizStateFixed.js:15`.
- Code changes, verification, and commit push were already completed before this handoff; do not redo them.

## Remaining Write-back
- Set `status='done'` with `finishedBy`/`finishedDate` and `left=0`.
- Fill consumed work hours and `zt_taskestimate`, and add a `recordworkhour` action.
- Assign back to `openedBy` (zhunan) with `assignedDate` and an `assigned` action.
- Add a comment with the two verification images (fileID 26446 and 26447, `files='26446,26447'`, `UPDATE zt_file SET objectType='task', objectID=3230`).
- Write back with transactional SQL (live `zt_action` has 15 columns, `files=NULL` unless attachments, backticks for `read`, `vision='rnd'`) or a dedicated script; `zentao-resolve.mjs` only supports bugs, not tasks.

## Cleanup and Constraints
- Use only the new ZenTao (zentao-biz) via DBX connection "新禅道"; the old ZenTao is read-only and write-back comments must include images.
- After DB verification, stop background jobs, check `job_list`, and remove `$env:TEMP\zentao-3230-*` and `D:\禅道附件\task\3230` only after write-back is confirmed.
- Parent repo `env/.env` and untracked junk files are pre-existing dirty files; do not touch them.
- Task 3229 (same actor tiany, finished plus recordworkhour plus assigned with an attachment) is a suitable write-back template.


<!-- MEMORY_FIELDS
{
  "category": "zentao_task",
  "name": "zentao_task_3230",
  "source_extraction_id": "2503b06d5ab340a8b10c8fca86ffe0a8",
  "version": 2,
  "memory_type": "entities"
}
-->