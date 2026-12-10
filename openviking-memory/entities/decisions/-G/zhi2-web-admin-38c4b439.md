---
decision_id: -G/zhi2-web-admin-38c4b439
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 38c4b439b3acaf15173dc3988f4624d744acf10e
created: 2026-10-29
dedup_key: 15ed474fc3ce0b86
---

# fix(flood): 修复操作列权限绕过与六类详情保护，统一上传/检查逻辑



- zs-operate-column: 修复 visible 提前返回导致权限失效，改为 visible 与 permission 的 AND 组合
- 新增 detailPage 公共保护: 按状态/权限约束保存与提交、过期响应隔离、保存去重
- zs-file-upload: 修复 5MB 边界(<=)、单对象回显、扩展名大小写匹配、在途上传计数与失败收敛
- 检查详情: 按 inspectionType/checkDate 回填写实模板主键，保留 0 值与手工值，乱序请求丢弃
- 移除主键 Number(id)，保留长 ID；接入求援 feedbackRescue 反馈接口
- 文档分层: 通用新人手册迁移至 docs/frontend，错误台账与修复记录更新

验证: 范围 ESLint 0/0；源码回归 scripts/verify-flood.cjs 10/10；npm test 构建通过

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->