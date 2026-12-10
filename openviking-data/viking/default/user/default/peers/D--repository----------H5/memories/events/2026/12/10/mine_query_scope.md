# Summary
On 2026-12-10, the user corrected an earlier misunderstanding and clarified that the '我的备案' (my filings) list returned by the `mine()` API must be queried only by whether the application was submitted by the logged-in user, not filtered by whether the user is a lessor or lessee. The same person can submit both lessor-role and lessee-role applications, and role is an attribute of each record. Because the existing caller-independent `mine()` call in `src/pages/leaseContract/index.vue` already isolates data by login state, the assistant confirmed no API code change was needed.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=D--repository----------H5]**: 不对，应该只根据这个备案申请是不是我提交的来查询，我既可以是出租人，也可能是承租人
...
**assistant [peer=D--repository----------H5]**: 理解，纠正得对，我先前那个选项表述有误。你的口径是：**「我的备案」= 只按「这条申请是不是我提交的」查**（按登录态/提交人隔离），而不是按「我是出租人还是承租人」过滤——同一个人既可能提交出租人角色的申请，也可能提交承租人角色的申请，角色是每条记录的属性。当前前端 `mine()` 无参、按登录态隔离，正好就是这个语义，**接口这块无需改代码**。

那剩下要做的只有滚动穿透全局修复。我先确认一下 App 的入口结构，好确定「全局」怎么落地最省改动。

<!-- MEMORY_FIELDS
{
  "event_name": "mine_query_scope",
  "goal": "Confirm my-filings query scope",
  "summary": "On 2026-12-10, the user corrected an earlier misunderstanding and clarified that the '我的备案' (my filings) list returned by the `mine()` API must be queried only by whether the application was submitted by the logged-in user, not filtered by whether the user is a lessor or lessee. The same person can submit both lessor-role and lessee-role applications, and role is an attribute of each record. Because the existing caller-independent `mine()` call in `src/pages/leaseContract/index.vue` already isolates data by login state, the assistant confirmed no API code change was needed.",
  "ranges": "68,79",
  "source_extraction_id": "1f35378da407420184b34ed2898eb97b",
  "version": 1,
  "memory_type": "events"
}
-->