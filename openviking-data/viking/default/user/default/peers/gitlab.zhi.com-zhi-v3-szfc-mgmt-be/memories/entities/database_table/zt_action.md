
# Zt Action 表
zt_action 是禅道中存放对象操作的表，已检查其是否包含需求评论回写字段。
## 表结构
- 列包括 id、objectType、objectID、product、project、execution、actor、action、date、comment、files、extra、read、efforted 和 vision。
- 评论操作 107702 使用 objectType='story'、objectID=1546、product=',77,'、project=200、execution=201、actor=hexiaofan、action='commented'、date=2026-12-09 09:24:17、files=NULL、extra=''、read=0、efforted=0、vision='rnd'。
## 可复用值
- 对于需求 1546，操作 107702 和 107424 都使用 product=',77,'、project=200 和 execution=201。
- 自定义需求评论插入语句应镜像这些对象和上下文字段，并使用 action='commented'。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "database_table",
  "name": "zt_action",
  "source_extraction_id": "4e2ead22757244178b4035f08226b86e",
  "version": 1,
  "memory_type": "entities"
}
-->