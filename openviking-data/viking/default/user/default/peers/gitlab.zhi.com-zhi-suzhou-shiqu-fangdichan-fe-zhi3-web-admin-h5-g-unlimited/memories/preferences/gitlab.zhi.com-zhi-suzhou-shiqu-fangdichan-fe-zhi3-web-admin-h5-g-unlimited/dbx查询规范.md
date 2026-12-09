- 做 DBX 查询/回写时才读取 DBX 手册，不与入口 skill 一起加载。
- 每条禁忌最多重试一次，第二次直接换 SQL 或换工具。
- Dameng 找表直接查询 ALL_TABLES，不用 dbx_list_tables；查列优先 ALL_TAB_COLUMNS 并显式 owner，dbx_describe_table 也必须显式 owner。
- 每次 dbx_execute_query 都带 connection_name 或 connection_id，不只依赖 session_id。
- 调 mcp_gateway 时 server="dbx" 只用于列工具；执行必须带 tool 与 arguments，SQL 参数名是 sql，固定用 tool="dbx_execute_query"。
- 同一连接、同一对象的多条查询合并成分号分隔的多语句，不分散多次查询。
- 字段、枚举或返回结构不确定时，先查表结构和样本行，再读业务代码；根因顺序为症状→真实数据→代码。
- 长文本先取 LENGTH 并心算段数，用 UNION ALL 一次取完；仍拿不全改查 git log，禁止同形态连续重试。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "user": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "topic": "DBX查询规范",
  "source_extraction_id": "f31eee49df7c465b839a09f43d808cbb",
  "version": 1,
  "memory_type": "preferences"
}
-->