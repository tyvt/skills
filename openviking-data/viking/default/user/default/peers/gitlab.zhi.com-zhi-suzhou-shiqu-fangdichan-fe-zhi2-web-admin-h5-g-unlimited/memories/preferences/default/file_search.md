# 摘要
- Use narrow, single-level directory listings with an explicit extension filter, such as `Get-ChildItem -Path <specific directory> -Filter *.<extension>`.
- When recursion is actually needed, run `Get-ChildItem -Path <specific directory> -Recurse -Filter *.<extension>` or use a glob with an explicit path and pattern.
- Do not use bare `-Recurse`, `-r`, or `/s` full-tree scans.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited",
  "user": "default",
  "topic": "file_search",
  "source_extraction_id": "371deb503c204978bfe405bc02864cfa",
  "version": 1,
  "memory_type": "preferences"
}
-->