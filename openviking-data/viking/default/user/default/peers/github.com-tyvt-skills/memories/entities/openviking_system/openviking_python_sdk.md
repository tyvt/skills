# OpenViking Python SDK（记录）


# OpenViking Python SDK
OpenViking Python SDK 客户端已安装在本地，提供用于记忆审计的批量文件操作。

## 安装与版本
- 安装于 C:\Program Files\Python310\Lib\site-packages\openviking，2026-12-10 报告版本为 0.5.5。
- openviking/__init__.py 定义了 __getattr__，只暴露 SyncHTTPClient（来自 openviking_cli.client.sync_http）和 AsyncHTTPClient（来自 openviking_cli.client.http），__all__ = ["SyncHTTPClient", "AsyncHTTPClient"]；不存在 AsyncOpenViking。
- 在脚本上下文中，"from openviking import SyncHTTPClient" 抛出 ImportError，导入 openviking_cli.client.sync_http 失败，因为 httpx/click 调用了此 Python 3.10 环境中缺失的 inspect.cleandoc。

## 批量能力
- SDK 暴露 initialize、glob、read、read_raw、mv、batch_write、write 和 ls，以及 grep、search、find 和 tree。
- glob 按模式发现文件；read 和 read_raw 对单个或多个 uri 接受 offset 和 limit；batch_write 在 root_uri 下执行批量操作；write 支持 replace 模式。
- 位于 C:\Users\Administrator\.dsh\cache\memory-audit\scan_foreign_memory.py 的诊断扫描脚本写出了 foreign-memory-scan.json。

## 环境备注
- 从缓存目录运行 Python 会在每次启动时打印 memory-plugin 后台日志（generated_at=...、BATCHES_WRITTEN=1），并引入破坏 inspect 的影子模块；将脚本移到系统临时目录可避免这种污染。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "openviking_system",
  "name": "openviking_python_sdk",
  "source_extraction_id": "136dc87fad72451a8399fc9217b8a449",
  "version": 1,
  "memory_type": "entities"
}
-->