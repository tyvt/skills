---
decision_id: -/zhi2-web-admin-d838c20c-config
source_repo: 门户/zhi2-web-admin
commit_sha: d838c20cde1ed7b518dc4e1a06870d4b792a1cfd
created: 2026-10-29
dedup_key: config:db3e3cf159b27667
memory_type: config
---

# feat(portal): 首页菜单/待办跳转管理端时运行时携带目录名称(portalCategory)



- 新增 utils/portalCategory.js：统一构造携带 portalCategory 的跳转地址（query 与 hash query 段双写，兼容网关 302 丢弃 query）
- homeDataMixin 按功能/业务流解析所属板块标题，跳转时追加，不再依赖写死的跳转配置
- 附带自测用例

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->