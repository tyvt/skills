- 每次 dbx_execute_query 都带 connection_name（或 connection_id），否则 CONNECTION_NOT_FOUND；不能只在有 session_id 时才带。
- Dameng 找表直接查目录 SQL（SELECT OWNER, TABLE_NAME FROM ALL_TABLES WHERE TABLE_NAME LIKE '%关键词%'），不用 dbx_list_tables（pattern 被忽略）；不带 schema 查业务表会报「无效表名」。
- dbx_describe_table 必须显式 owner，否则 No columns found；优先 ALL_TAB_COLUMNS 查列。新禅道 MariaDB/MySQL 查列用 information_schema.COLUMNS（无 ALL_TAB_COLUMNS）。
- 根因顺序：症状 → 先查真实数据（表结构 SELECT COLUMN_NAME ... ORDER BY COLUMN_ID + 样本行 SELECT * WHERE ROWNUM=1 或 LIMIT 1）→ 再读代码；字段名/枚举/返回结构不确定时，先跑出表结构与样本行再读业务代码。
- 长文本（steps/comment）按 cell 约 200 字截断、SUBSTRING 分段也拿不全时改 UNION ALL 每段一行或 dbx_execute_and_show，仍不全改 git log，不要连续分段试。
- 每条禁忌最多重试一次，第二次直接换 SQL/换工具；调 mcp_gateway 时 server:"dbx" 只用来列工具，执行要带 tool 与 arguments，SQL 参数名是 sql。
- 取详情按链接映射：m=bug&f=view&bugID=→zt_bug，m=task&f=view&id=→zt_task，m=story&f=view&storyID=→zt_story+zt_storyspec；子任务（parent>0）或正文为空时查父任务与 zt_storyspec.spec；晚于 opening 的 commented 评论优先于 steps，接口路径/入参/字段名原文抄下来再对代码。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-homeland-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited",
  "user": "gitlab.zhi.com-zhi-suzhou-yuanqu-homeland-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited",
  "topic": "DBX 查询规范",
  "source_extraction_id": "6292a82d542e41eea53a3b3915734bee",
  "version": 1,
  "memory_type": "preferences"
}
-->