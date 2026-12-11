# OpenViking task_store 模块
OpenViking 的任务存储相关代码位于 Python 3.10 site-packages 的 openviking/service 目录。
## 文件
- C:\Program Files\Python310\Lib\site-packages\openviking\service\task_store_mysql_schema.py 第 33 行定义 TaskStoreModels，第 45 行提供 make_task_store_models(table_prefix: str = "ov_tasks")，第 238 行返回 TaskStoreModels(Base, Task, Work, table_prefix)。
- C:\Program Files\Python310\Lib\site-packages\openviking\service\task_store_mysql.py 第 61 行导入 TaskStoreModels，第 119 行使用 make_task_store_models(table_prefix)。
- C:\Program Files\Python310\Lib\site-packages\openviking\service\task_store.py 第 379 行定义 TaskStore = TaskWorkStore。
## 类与常量
- PersistentTaskStore 定义在 task_store.py 第 406 行；第 437 行和第 1587 行在缺少 account_id 与 user_id 时抛出 ValueError。
- SYSTEM_TASK_ACCOUNT_ID 为 "_system"，SYSTEM_TASK_USER_ID 为 "root"。
- ACTIVE_TASK 为 "active_task"，TASKS_DIRNAME 为 "tasks"。
## 状态逻辑
- task_store.py 多处通过 ACTIVE_TASK_STATUSES 判断活跃任务，并在第 1749 行用 TERMINAL_TASK_STATUSES 判断终态。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "代码模块",
  "name": "openviking_task_store",
  "source_extraction_id": "ea9584ad94f64fdf96b1f9b90399a7c6",
  "version": 1,
  "memory_type": "entities"
}
-->