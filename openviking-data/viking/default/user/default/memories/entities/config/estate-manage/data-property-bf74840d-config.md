---
decision_id: estate-manage/data-property-bf74840d-config
source_repo: estate-manage/data-property
commit_sha: bf74840d4c76e7826671d7fe08d997344412dbfb
created: 2026-03-04
dedup_key: config:3e83007df7e029ae
memory_type: config
---

# refactor(util): 将金额校验工具类重构为通用数字工具类



- 将 AmountValidateUtil 中的金额校验方法迁移到 NumberUtil
- 统一金额精度和舍入模式配置到 NumberUtil
- 移除 AmountValidateUtil 中的重复代码，调用 NumberUtil 方法
- 添加安全获取金额、格式化金额等通用数字处理方法
- 保持原有功能不变的情况下提升代码复用性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->