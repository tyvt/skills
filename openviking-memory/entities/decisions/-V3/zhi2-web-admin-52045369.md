---
decision_id: -V3/zhi2-web-admin-52045369
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 52045369ca881c4c1dd4477c3840248629d17c40
created: 2026-11-03
dedup_key: 1adad5e3368ea8b7
---

# fix(flowable): 修复待办/已办/流程业务类型筛选输入后无数据与查询后清空 (#5980)



- listBusCodeMenuByKeyWord 后端为 @RequestBody String，改为 text/plain 纯文本提交关键词（原  JSON 序列化导致 like 恒 0 条、下拉全空）
- 新增 busCodeTypedKeyword 记录输入，覆写 handleQuery：busCode 为空时按名称解析为 busCode 再查询，保留输入内容不再清空
- resolveBusCodeByKeyword 精确匹配/去重后唯一模糊匹配，避免多义误选
- 影响页面：todo.vue / process.vue / finished.vue

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->