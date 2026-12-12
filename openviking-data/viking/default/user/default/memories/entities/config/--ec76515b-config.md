---
decision_id: --ec76515b-config
source_repo: 苏住房后端
commit_sha: ec76515b6a3e774e0a30f454226b02625d5f24b4
created: 2026-01-20
dedup_key: config:725c1a637317eb7e
memory_type: config
---

# feat(feeCustomType): 添加费用类型名称字段



- 在 FeeCustomType 实体类中新增 feeTypeName 字段
- 添加 FEE_TYPE_NAME 数据库表字段映射
- 配置 ApiModelProperty 注解用于接口文档生成
- 完善实体类属性定义以支持费用类型名称存储

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->