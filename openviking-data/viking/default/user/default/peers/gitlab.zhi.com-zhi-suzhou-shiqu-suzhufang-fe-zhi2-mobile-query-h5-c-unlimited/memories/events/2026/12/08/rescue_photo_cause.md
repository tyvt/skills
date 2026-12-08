# Summary
On 2026-12-08, the assistant confirmed the rescue photo display root cause: rescueRowToRecord stored attachUrl in rescue but did not populate values.photos, while the detail template rendered photos from values.photos.
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: I have all evidence. The root cause is confirmed: `rescueRowToRecord` stores `attachUrl` in `rescue` but never populates `values.photos`, while the detail template renders photos from `values.photos`. Let me write the plan to the global plan directory.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: <path>D:\plan\苏住房防汛C端\12e23d3c3417.md</path>
<type>file</type>
<content>
Created file
</content>

<!-- MEMORY_FIELDS
{
  "event_name": "rescue_photo_cause",
  "goal": "Identify photo bug",
  "summary": "On 2026-12-08, the assistant confirmed the rescue photo display root cause: rescueRowToRecord stored attachUrl in rescue but did not populate values.photos, while the detail template rendered photos from values.photos.",
  "ranges": "10-11",
  "source_extraction_id": "8002b5c7dbf74d5dbbc7c3ed24c6d70b",
  "version": 1,
  "memory_type": "events"
}
-->