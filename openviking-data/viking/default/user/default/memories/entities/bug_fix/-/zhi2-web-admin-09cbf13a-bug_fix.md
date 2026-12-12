---
decision_id: -/zhi2-web-admin-09cbf13a-bug_fix
source_repo: 门户/zhi2-web-admin
commit_sha: 09cbf13a671f331f628e4da10f385f3d558314de
created: 2026-11-04
dedup_key: bug_fix:6ce08a02e5d59e9c
memory_type: bug_fix
---

# fix(portal): 根部门 parentId='0' 导致登录态解析失败，超管被误判为企业端



getPortalUserInfo 取上级部门时原用 dept.parentId 真值判断，超管所在根部门
parentId 为字符串 '0'（真值）会去请求 dept/detail?deptId=0，后端返回 500
「部门不存在」，导致整个 GetInfo 抛异常被路由守卫兜底为 ROLE_DEFAULT、
权限清空，超管被当成企业端用户走 HomeLayoutSidebar（右侧为 AI 面板），
无法进入管理员工作台。

修复：
- 新增 isRootDeptId 判断，parentId 为 '0'/0/null/undefined 视为根部门
- fetchDept 对根部门直接返回 null，不再请求
- fetchDept 加 noMessage + catch 容错，部门接口异常不再拖垮登录态解析

验证：admin 登录后 roles=['admin']、isSuperAdmin=true，走 HomeLayoutAdmin；
deptId=0 请求不再发出。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->