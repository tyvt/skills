---
audit_status: invalid
last_checked: 2026-11-29T04:55:18+08:00
verdict_note: 记忆声称的 zhi2-web-admin/docs/task-2095.md 配置说明文档在真实仓库中不存在（仅记忆归档命中），四仓库提交号无法用现状证明，判无效。
---
# 前端交付附配置说明文档规范
前端改完需后台配合的交付，要在仓库放配置说明文档，写明菜单授权与后端发布核对要求，不留在聊天里。

## 适用场景
- 跨项目（榆林G+苏住房G）同步修复工单迁移权限标识后，除代码推送还需配置说明 `zhi2-web-admin/docs/task-2095.md`
- 权限标识需后台菜单授权、后端同批标识发布，否则前后端不匹配

## 核心做法
- 交付放文档含：菜单授权清单（模块/业务/动作/权限字符）、后端发布核对项、验证方式
- 禅道回写写入文档路径、提交号、验证结果、发布注意事项；权限标识按接口附件核对大小写，跑通 108 组权限场景及 ESLint
- 交付表列全「四仓库×两级」分支与提交号，注明子模块任务分支尚未合并；禅道状态回写带工时（done、指派 huzhihao、消耗0.5h、剩余0h）

## 验证证据
- 来源会话 session-ebd327a2-fffc-48f6-97f4-7e6f70574beb（基线 5d68a74）
- 四仓库提交：榆林子模块 `cfdd4c55e`、榆林父仓 `bf38de4`、苏住房子模块 `a0b414d36`、苏住房父仓 `5f5d22a`；涉及文件 zhi2-web-admin/docs/task-2095.md

<!-- MEMORY_FIELDS
{
  "category": "工作流",
  "name": "frontend_delivery_doc",
  "source_extraction_id": "1131dd29a19c47a4b66189023f0620ab",
  "version": 1,
  "memory_type": "entities"
}
-->