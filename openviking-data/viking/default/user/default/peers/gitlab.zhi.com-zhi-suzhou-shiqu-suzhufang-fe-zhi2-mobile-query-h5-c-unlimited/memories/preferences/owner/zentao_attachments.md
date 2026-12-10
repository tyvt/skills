- Store ZenTao attachments and screenshots under D:\禅道附件\<类型>\<id>\ rather than project directories, reusing local cached copies when possible.
- Download attachments in cache mode: first query zt_file for id and title, then run python zentao-analyzer/zentao_file.py --object-type <bug|task|story|requirement> --object-id <id> --titles "id:title,..." <fileID...> from the repository root; batch with --sync-object id1,id2.
- Do not ask the user for credentials, do not use bare Invoke-WebRequest, and do not use vision on internal URLs; credentials are in credentials.py.
- Analyze images with mcp__magpie-vision__analyze_image text descriptions rather than read_image.
- Do not read screenshots for column widths, visibility, or single-field details.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "user": "Owner",
  "topic": "zentao_attachments",
  "source_extraction_id": "bfe6180222a2431d996e2c272e81f632",
  "version": 1,
  "memory_type": "preferences"
}
-->