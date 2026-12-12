---
decision_id: -G/zhi2-web-admin-40d0b0d4-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 40d0b0d4b8a7df198a1db0c93e94798b95eeec62
created: 2026-11-09
dedup_key: config:2e5ea793f2990b2c
memory_type: config
---

# task 2339 【苏住房】非物业服务小区变更记录审批流调整



6 类非物业服务小区(211~215、22)与专业化物业管理小区共用「变更记录」菜单，
但审批流应为「社区提交、街道审核」，按类型动态解析流程 busCode：

- complexManageType.js: 新增 NON_PROPERTY_SERVICE_TYPES 与
  resolveComplexChangeFlowBusCode()，按 complexManageType 取对应类型详情菜单
  的 meta.busCode；专业化/未知类型/菜单未配置时回退共用菜单 busCode，不写死编码
- complexChange/detail.vue: 新增 flowBusCode 传给 operation-btn-group 的
  :bus-code，覆盖提交/审核/取消/流程查看等流程接口
- complexChange/index.vue: handleView/handleUpdate 透传行上的
  complexManageType，详情页可提前识别类型并显示对应小区变更详情
- ruoyi.js: resolveTodoTaskNavigation 中，待办存储路径已指向带业务主键且已注册
  的 complexChange/:id 时直接沿用，避免按类型 busCode 反查落到「小区备案详情」

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->