---
decision_id: -G/zhi2-web-admin-d51faf3a-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: d51faf3aeb6a9efd447e855d5a807843706c7f4f
created: 2026-11-12
dedup_key: bug_fix:3d300b37a71aef37
memory_type: bug_fix
source_issue: 6369
---

# fix(flood): 应急预案附件下载后缀变.txt（bug 6369 二次回归）



saveBlobToFile 重建 Blob 时保留服务端 MIME，并在调用方文件名缺扩展名时回退响应头 Content-Disposition 的真实文件名；
新增 extractFilenameFromDisposition / hasFileExtension / resolveDownloadName，downloadGet 增加 returnRawResponse；
DetailTemplate 新增 getAttachmentDownloadName，优先取带扩展名的真实文件名；
同步更新防汛常见错误台账 E25。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->