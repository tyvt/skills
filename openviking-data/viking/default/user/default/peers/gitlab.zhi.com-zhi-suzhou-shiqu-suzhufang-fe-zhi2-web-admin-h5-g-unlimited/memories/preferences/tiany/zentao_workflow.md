- Only operate on new ZenTao at http://zentao-biz.zhi.com; use DBX connection "新禅道" for query and write.
- Never write to the old ZenTao database because its ID space overlaps with the new one.
- Read zt_action comments first before any work; backend interface changes are recorded in comments, not in steps.
- Download attachments to D:\禅道附件\<类型>\<id>\ and reuse the local cache; never store them in the project directory.
- Use magpie-vision analyze_image text descriptions for screenshots, not read_image or vision on internal URLs.
- Reproduce browser-observable bugs with agent-browser before writing a fix plan.
- Query real data (table schema or a sample row) before reading business code when field names, enums, or API returns are uncertain.
- Put temporary files outside the project: $env:TEMP\zentao-<id>\ on Windows or ${TMPDIR:-/tmp}/zentao-<id>/ elsewhere.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "user": "tiany",
  "topic": "zentao_workflow",
  "source_extraction_id": "383c578676254a6e8a6f8ecff0dcf6f3",
  "version": 1,
  "memory_type": "preferences"
}
-->