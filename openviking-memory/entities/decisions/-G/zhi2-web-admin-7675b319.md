---
decision_id: -G/zhi2-web-admin-7675b319
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 7675b3197500355b9507d2c8e8d1f8ad1c3373ee
created: 2026-11-10
dedup_key: 145850bd3aa3266f
---

# fix(flood): 应急预案附件下载鉴权失败跳转登录页 (bug 6369)



DetailTemplate.downloadAttachmentFile 用裸 fetch 下载附件，文件接口需 token 鉴权，
裸 fetch 不带 token 命中 401，失败后 <a> 回退把当前地址栏跳到 /login。
改为走 downloadGet 统一鉴权下载通道，失败兜底 window.open 新标签。
影响 flood plan/inspection/cause 三个详情页附件下载。见禅道 6369。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->