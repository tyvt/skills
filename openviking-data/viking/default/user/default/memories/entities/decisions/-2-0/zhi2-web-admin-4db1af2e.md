---
decision_id: -2-0/zhi2-web-admin-4db1af2e
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 4db1af2ec09366c01c30521e9e3ddf33cd224251
created: 2026-02-09
dedup_key: 7376a564e411d89d
---

# refactor(附件管理): 移除冗余的文件列表事件传递逻辑



重构附件相关组件的文件列表处理方式，改为在OperationBtnGroup组件中直接通过API获取文件列表数据。移除AnnexUpload组件和attachmentDraw组件中不必要的$emit事件传递，简化组件间通信逻辑。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->