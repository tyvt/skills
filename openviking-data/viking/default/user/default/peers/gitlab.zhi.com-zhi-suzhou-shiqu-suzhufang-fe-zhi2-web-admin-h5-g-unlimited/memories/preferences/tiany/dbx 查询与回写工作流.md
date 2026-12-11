- DBX 查询/回写时才读 references/dbx.md，不与入口 SKILL.md 一起加载；手册逐条禁忌，每条最多重试一次，第二次直接换 SQL/换工具
- Dameng 找表直接用目录 SQL `SELECT OWNER, TABLE_NAME FROM ALL_TABLES WHERE TABLE_NAME LIKE '%<关键词>%'`，不用 dbx_list_tables（pattern 会被忽略、不带 schema 报无效表名）；拿到 schema 后用 `SELECT COLUMN_NAME, DATA_TYPE FROM ALL_TAB_COLUMNS WHERE OWNER='<schema>' AND TABLE_NAME='<表名>'` 查列
- 每次 dbx_execute_query 都带 connection_name（或 connection_id），只传 session_id 会 CONNECTION_NOT_FOUND
- dbx_describe_table 必须显式 owner，否则 No columns found；优先 ALL_TAB_COLUMNS
- 长文本（steps/comment）按 cell 约 200 字截断，SUBSTRING 分段也拿不全，改用 UNION ALL 每段一行或 dbx_execute_and_show；仍不全改 git log，不连续分段试
- INSERT zt_action 严格 14 列，files 用 NULL（bug6369/bug6401 曾因列数不匹配报错）
- 只读连接写会被拒；事务流程 dbx_open_session(enable_transactions=true)→dbx_begin_transaction→写→复核→dbx_commit_transaction（或 rollback）
- mcp_gateway 的 server:"dbx" 只用于列工具，执行必须带 tool 与 arguments，SQL 参数名 sql；tool:"query" 会 tool not found；模板 `mcp_gateway { "server": "dbx", "tool": "dbx_execute_query", "arguments": { "connection_name": "新禅道", "sql": "<SQL>" } }`
- 根因顺序：症状→先查真实数据→再读代码；字段名/枚举/返回结构不确定时先查表结构（ALL_TAB_COLUMNS 按 COLUMN_ID）和样本行（ROWNUM=1 或 LIMIT 1），未出结果前不读业务代码
- 详情取数：bug 链接→zt_bug，task→zt_task，story→zt_story+zt_storyspec；评论 action='commented' 是需求变更/后端说明必须读完，晚于 opening 的评论优先于 steps；子任务（parent>0）或正文为空时查父任务与 zt_storyspec.spec
- 回写用 `node D:\repository\skills\zentao-analyzer\zentao-resolve.mjs <bugId> --comment-file <path>` 或 `--comment-b64 <base64>`；跨项目复用用 `git log --grep=<关键词>`


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "user": "tiany",
  "topic": "DBX 查询与回写工作流",
  "source_extraction_id": "c67374a464d244fababd9f4417fbfa90",
  "version": 1,
  "memory_type": "preferences"
}
-->