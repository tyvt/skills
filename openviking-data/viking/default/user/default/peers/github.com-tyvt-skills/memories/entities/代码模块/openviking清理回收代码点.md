# OpenViking清理回收代码点
OpenViking 源码中负责墓碑回收、取消挂起工作与过期清理的存储层方法位置，来自本地 site-packages 下的 Python 文件。

## Watch 墓碑回收
- `openviking/resource/watch_store_mysql.py`：第 673 行注释 "Tombstone a Watch; a row still occupied by a run is purged when it settles."；`_purge(session, task_ids)` 定义在第 732 行，第 700、960 行各有 `await self._purge(session, [task_id])`。
- `openviking/resource/watch_store.py`：第 144 行有相同墓碑注释 "Tombstone a Watch; a row still occupied by a run is purged when it settles."。
- `openviking/resource/watch_store_file.py`：第 301 行注释 "The row to keep after a change; an idle tombstone is purged."。

## 任务挂起工作取消
- `openviking/service/task_store.py`：`_cancel_pending_and_inline_work(work_set: _WorkSet)` 定义在第 649 行，第 603、642 行调用。
- `openviking/service/task_store_mysql.py`：异步版 `_cancel_pending_and_inline_work(session, task_id, account_id, user_id)` 定义在第 1548 行，第 1236、1343 行以 await 方式调用。

## 过期与待定清理
- `openviking/server/upload_token_store.py`：`_purge_expired(self)` 定义在第 201 行，第 133 行有 `self._purge_expired()` 调用。
- `openviking/ingest/cursor_store.py`：`clear_pending(self, harness, native_session_id)` 定义在第 231 行。
- `openviking/ingest/replay.py`：第 145 行调用 `self.store.clear_pending(harness, ref.native_session_id)`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "代码模块",
  "name": "OpenViking清理回收代码点",
  "source_extraction_id": "d2c619370ce5457b8fec5c9c1c7cc3e0",
  "version": 1,
  "memory_type": "entities"
}
-->