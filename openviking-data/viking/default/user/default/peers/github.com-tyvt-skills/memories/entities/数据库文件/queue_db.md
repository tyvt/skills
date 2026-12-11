# queue.db
OpenViking 本地队列数据库，路径为 C:\Users\Administrator\.openviking\data\_system\queue\queue.db。
## 结构
- 包含 queue_metadata 和 queue_messages 两张表，另有 sqlite_sequence。
- queue_messages 字段依次为 id、queue_name、message_id、data、timestamp、status、processing_started_at、created_at。
- queue_messages 的 status 默认为 'pending'，created_at 默认为 strftime('%s','now')。
## 元数据
- queue_metadata 字段依次为 queue_name、created_at、last_updated。
- created_at 与 last_updated 默认值均为 strftime('%s','now')。
## 队列名称
- 登记的队列包括 Embedding、Semantic、ExternalParse、AddResource、Reindex、ContentWrite、SessionCommit、ExternalTask、UserDeletion。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "数据库文件",
  "name": "queue_db",
  "source_extraction_id": "ea9584ad94f64fdf96b1f9b90399a7c6",
  "version": 1,
  "memory_type": "entities"
}
-->