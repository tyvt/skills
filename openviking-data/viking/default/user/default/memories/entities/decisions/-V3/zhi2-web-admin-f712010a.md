---
decision_id: -V3/zhi2-web-admin-f712010a
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: f712010a5a69327ae422b048a5ae053d9e97a245
created: 2026-11-05
dedup_key: 59eccb59597067fc
---

# fix(bug6081): 待办/已办/流程业务类型输入后查询不生效



- resolveBusCodeByKeyword 兜底解析原用 $get 调 listBusCodeMenuByKeyWord，请求层会把非白名单接口
  改写成 POST+JSON body，后端 @RequestBody String 收到 {"keyWord":"xx"} 字面量导致 like 匹配 0 条，
  解析恒失败、busCode 为空后静默按全量查询，表现为"输入业务类型后查询不过滤"
- 改为与下拉一致的 text/plain 纯文本提交关键词，解析可正确命中 busCode
- 解析不到唯一业务类型时提示"未匹配到业务类型，请从下拉列表中选择"并中止查询，不再静默全量查询
- 影响页面：todo.vue / finished.vue / process.vue

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->