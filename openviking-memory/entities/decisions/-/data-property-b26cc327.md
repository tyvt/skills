---
decision_id: -/data-property-b26cc327
source_repo: 苏住房后端/data-property
commit_sha: b26cc32709c67882f8fb915d4f217df75b16163b
created: 2026-08-26
dedup_key: d8c6d789efc681f2
---

# style(excel): 更新Excel导入模板文件名和下载头信息



- 将楼幢导入模板文件名从"楼幢导入模版.xlsx"改为"building-import.xlsx"
- 将房屋导入模板文件名从"房屋导入模版.xlsx"改为"house-import.xlsx"
- 将项目导入模板文件名从"项目导入模版.xlsx"改为"project-import.xlsx"
- 将单元导入模板文件名从"单元导入模版.xlsx"改为"unit-import.xlsx"
- 更新HTTP响应头Content-Disposition以支持UTF-8编码的文件名下载
- 修复URL编码中的加号替换为%20以确保文件名正确显示

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->