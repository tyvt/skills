---
decision_id: --2236a260-deploy_env
source_repo: 昆山市民
commit_sha: 2236a2600533dfa2601941621e8206c02e36c7b2
created: 2026-10-22
dedup_key: deploy_env:de654b641b7cbd00
memory_type: deploy_env
---

# feat: 鹿路通 web-view 内附件下载适配 downloadFile 桥接



在 filePreview 中检测小程序环境并调用 action=downloadFile；新增 wxJssdk 下载类型映射与 navigateTo 封装。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->