---
decision_id: -/zhi2-maintenance-8baa0ec9-config
source_repo: 苏住房后端/zhi2-maintenance
commit_sha: 8baa0ec9b15568b1586069cf99687c9fda4fd3dd
created: 2026-02-09
dedup_key: config:e46c2b23765c0107
memory_type: config
---

# feat(print): 添加打印配置和维修资金打印功能



- 新增 PrintConfigDto 数据传输对象用于打印配置信息
- 在 RemotePrintService 中添加 printList 接口用于获取打印配置列表
- 实现 RemotePrintFallbackFactory 中的 printList 回退逻辑
- 添加 PrintInfoDTO 和 PrintInfoObjectDTO 用于维修资金使用打印功能
- 支持业务编码、打印模板名称、模板编码等打印参数配置
- 实现打印信息对象的数据结构定义和相关属性映射

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->