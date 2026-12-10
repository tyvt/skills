- 仅在查询或回写工作时阅读 DBX 参考材料，不要与主 skill 入口一起读。
- 按现象、真实数据、代码的顺序排查根因。
- 当字段名、枚举或响应结构不确定时，先核对表结构并查看一行样本，再读业务代码。
- 同一连接与对象的相关查询合并为一条多语句 dbx_execute_query。
- 对长文本，先取 LENGTH，计算分段数，并在一条 SQL 语句中取回全部片段；若仍被截断，改用 git log。
- 对子任务或空描述，查询父任务与 zt_storyspec.spec。
- 修改 bug 前先读 zt_action 评论；较晚的 commented 条目可能覆盖 steps，评论中的接口路径、入参和字段名必须逐字复制。
- 跨项目复用时用 git log --grep=<keyword> 搜索。
- 被禁止的 DBX 方式最多重试一次，然后改用其他 SQL 或工具。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->