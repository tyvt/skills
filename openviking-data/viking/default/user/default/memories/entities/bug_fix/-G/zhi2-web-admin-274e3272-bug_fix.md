---
decision_id: -G/zhi2-web-admin-274e3272-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 274e3272e783e3b561d44a0f0ae980807815c51b
created: 2026-11-13
dedup_key: bug_fix:0626aa3098261873
memory_type: bug_fix
---

# fix(home-v2): 物业服务企业总数量跳转不再带是否本地机构条件 (zentao#6576)



总数卡展示本地+非本地合计，但 KEY_DATA_STAT_NAV.company.params 误带 isLocalOrganization:1，跳列表后默认只查本地企业。

company 项只保留 bizState:2，并新增 clearLocalOrgParam 标记；index-v2.vue 跳转时 delete 缓存里的 isLocalOrganization，防止从「本地」子项进入后缓存残留。

禅道: http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=6576

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->