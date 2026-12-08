# 禅道 DBX 数据规则
禅道 DBX 直连操作中的表结构字段、事务机制与中文编码处理规则。

## 表结构与字段
- zt_task 无 title，正文/标题字段是 name，且无 product（从需求取，如 story 1558 的 `,50,`）。
- zt_task.project 和 execution 来自任务自身；zt_task.desc 常为空，因此 zt_task.name 是稳定来源。
- 禅道日志页对应 zt_effort.work，不是 zt_taskestimate。
- MariaDB 保留字需反引号：left、read，不加引号会语法错误；磁盘上的 SQL 文件不因此改动。
- zt_bug 用 pri 表示优先级，没有 priority 列（2026-12-08 bug 7333 查询报错确认）。

## 事务与会话
- DBX 写事务必须在 open_session 中用 session_id 打开；先开 session 再 BEGIN 会失败，需关闭重开；zt_bug 有 resolvedDate。

## 编码与长单元格
- 中文 comment 经 bash 会乱码；base64 可用 FROM_BASE64() 解码，但事务会话禁止 FROM_BASE64()、FIELD() 等函数。
- comment 不含英文单引号时内联 UTF-8 中文是安全的。
- DBX 单单元格截断到 200 字符；长 comment 用 UNION ALL 分段约 180 字符读取。
- zentao_file.py --help 会触发 HTTP 404，因为它是 API 操作脚本，不是本地 help 命令。

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "zentao_db_rules",
  "source_extraction_id": "eae73405dacc48329b971acd5b180387",
  "version": 1,
  "memory_type": "entities"
}
-->