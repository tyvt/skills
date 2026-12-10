---
decision_id: -/zhi2-web-admin-ee03caad
source_repo: 门户/zhi2-web-admin
commit_sha: ee03caad4a8cc8a442aaf2c69810df00f87224bb
created: 2026-10-30
dedup_key: 3489749eb2b20e15
---

# style(portal): 二级页顶部 banner 换为一级页同款夜景实拍图



PortalDialogHost.vue 的 banner 由浅蓝线稿 portal_city_banner.svg 改为新增的 portal_city_banner.png（3840x322，含平台标题）；portal.scss 的 banner 容器宽高比同步改为 3840/322，避免拉伸与留白。


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->