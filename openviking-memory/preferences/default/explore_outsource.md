# 摘要
- For discovery or exploration with unknown roots, cross-module work, or three or more targets, dispatch the `dsh-explore` read-only sub-agent before direct exploration; exact read/pwsh remains exempt.
- The main controller should receive no more than 30 lines of conclusions and use local reads with offset/limit when more detail is needed.
- If the first exploration in a session has not dispatched a read-only sub-agent, dispatch one; if one was already dispatched, ignore the reminder.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "user": "default",
  "topic": "explore_outsource",
  "source_extraction_id": "606edb3592324417acdd65ab0919ab89",
  "version": 1,
  "memory_type": "preferences"
}
-->