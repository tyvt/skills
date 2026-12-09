# Zentao Database
The Zentao database reference describes status enums, action records, and detail-query paths used by the analyzer.
## Bug Records
- zt_bug columns include id, title, status, severity, openedBy, openedDate, resolvedBy, resolvedDate, resolution, resolvedBuild, assignedTo, product, project, and execution.
- zt_bug uses resolvedBuild, not build.
- Bug status flow is active to resolved to closed.
- resolution values are bydesign, duplicate, external, fixed, notrepro, postponed, willnotfix, and productized.
## Task Records
- zt_task completion status is done; real enums are wait, doing, done, closed, cancel, and pause, so completion is done, not finished.
- Completing a task writes finishedBy and finishedDate, sets left to 0, and requires consumed to be filled.
- Work hours are stored in zt_task.consumed, zt_task.left, and zt_task.estimate; task estimate details use zt_taskestimate(task,date,left,consumed,account,work,order), where account is the operator and work is the work content.
- Assignment to the creator uses assignedTo = openedBy even when already equal, and assignedDate is updated.
## Action Records
- zt_action(objectType='task') actions are finished, recordworkhour, and assigned; commented cannot replace those elements.
- INSERT zt_action strictly uses 14 columns and files must be NULL.
- For resolved bugs, extra stores the resolution, vision is 'rnd', `read` must be backtick-quoted, product can be a plain number or comma-wrapped value consistent with other bugs from the same product, and comment is HTML with root cause, fix, and verification evidence such as build time, deployment site, and commit number.
## Detail Queries
- Bug detail URL m=bug&f=view&bugID= maps to zt_bug; task detail URL m=task&f=view&id= maps to zt_task; story detail URL m=story&f=view&storyID= maps to zt_story plus zt_storyspec.
- For subtasks where parent > 0 or the body is empty, query the parent task and zt_storyspec.spec.
- For cross-project reuse, search git history with git log --grep=<keyword>.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "schema",
  "name": "zentao_database",
  "source_extraction_id": "ce682d560890436c939c283f5a8f130b",
  "version": 1,
  "memory_type": "entities"
}
-->