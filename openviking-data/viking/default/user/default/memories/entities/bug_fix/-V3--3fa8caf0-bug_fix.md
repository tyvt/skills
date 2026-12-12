---
decision_id: -V3--3fa8caf0-bug_fix
source_repo: 苏州市房地产检测V3后端仓库
commit_sha: 3fa8caf0a1ef1f7dad8b6d47c245201265f4391a
created: 2026-12-08
dedup_key: bug_fix:393e1df34ea32ca3
memory_type: bug_fix
source_issue: 7314,7318,7331
---

# fix(prefund): 预售资金监管缺陷修复 (bug 7314/7318/7331)



- bug 7314 合同缴款通知书归属部门兜底取项目部门：不选监管项目时 regulatorProjectId 为空且 DTO 无 deptId 字段，原按创建人部门回填导致主管部门/系统账号代录的数据挂在政府部门下，开发企业管理员按项目授权不可见。存量数据需配套执行 dept_id 校正 SQL
- bug 7318 进度节点变更新增关联楼幢：删除 selectListByProChangeBuild 中按拟变更节点的 SQL 预过滤（V1 刻意不启用，V3 迁移时激活导致楼幢整批消失），恢复"全量展示+disableReason 拦截"的 V1 行为；同时补查 b.building_type 修复弹窗楼幢类型列空值
- bug 7331 监管标准按房屋性质过滤：BuildingVo 补 purpose 字段，resolveHouseProperty 改用楼幢房屋用途（cyzt_lpgl_purpose 字典）解析住宅/非住宅

Generated with [Devin](https://devin.ai)

Co-Authored-By: Devin <158243242+devin-ai-integration[bot]@users.noreply.github.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->