# 摘要
# OpenViking Python SDK
The OpenViking Python SDK client is installed locally and provides batch file operations used for memory auditing.

## Installation and Version
- Installed at `C:\Program Files\Python310\Lib\site-packages\openviking`, reported as version 0.5.5 on 2026-12-10.
- `openviking/__init__.py` defines `__getattr__` exposing only `SyncHTTPClient` (from `openviking_cli.client.sync_http`) and `AsyncHTTPClient` (from `openviking_cli.client.http`), with `__all__ = ["SyncHTTPClient", "AsyncHTTPClient"]`; `AsyncOpenViking` does not exist.
- In script context, `from openviking import SyncHTTPClient` raised ImportError, and importing `openviking_cli.client.sync_http` failed because httpx/click calls `inspect.cleandoc`, which is missing in this Python 3.10 environment.

## Batch Capabilities
- The SDK exposes `initialize`, `glob`, `read`, `read_raw`, `mv`, `batch_write`, `write`, and `ls`, plus `grep`, `search`, `find`, and `tree`.
- `glob` discovers files by pattern; `read` and `read_raw` accept offset and limit for one uri or several uris; `batch_write` performs bulk operations under a root uri; `write` supports replace mode.
- A diagnostic scan script at `C:\Users\Administrator\.dsh\cache\memory-audit\scan_foreign_memory.py` wrote `foreign-memory-scan.json`.

## Environment Notes
- Running Python from the cache directory printed memory-plugin background logs on every start (`generated_at=...`, `BATCHES_WRITTEN=1`) and pulled in shadow modules that broke `inspect`; moving the script to the system temp directory avoided the pollution.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "openviking_system",
  "name": "openviking_python_sdk",
  "source_extraction_id": "4ae9e5502a994dd1b4145b772a69ab33",
  "version": 1,
  "memory_type": "entities"
}
-->