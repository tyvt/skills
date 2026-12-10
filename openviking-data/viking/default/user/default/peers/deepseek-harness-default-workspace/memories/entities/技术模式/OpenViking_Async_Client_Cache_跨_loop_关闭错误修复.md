# OpenViking Async Client Cache 跨 loop 关闭错误修复
OpenViking 0.5.3 console 抛出 RuntimeError("Task attached to a different loop")；根因是 async_client_cache.close_all 创建一个新的 event loop 来关闭绑定到服务器主 loop 的 clients；修复方式是在每个 client 的 home loop 上关闭它，并 await 关闭完成。

## 症状
- openviking console 记录了 ERROR "Task exception was never retrieved"，并带有 RuntimeError("Task <Task pending...> attached to a different loop")
- Traceback 来自 aiohttp client.py:1593 close() -> connector.py:1083 close()；内部 aiohttp ClientSession 绑定到服务器的主 loop
- 在 2026-11-09 16:58 和 17:18 watchdog 重启 OpenViking 时触发；错误日志时间戳为 2026-11-09 17:59:35
- 用户在 2026-11-10 03:29 再次粘贴了相同的“Task exception was never retrieved” / “attached to a different loop” Traceback (client.py:1593 -> connector.py:1083)；后来将这一反复出现的错误根因定位为 litellm_embedders.py 中另一个独立的 LiteLLM embedder aiohttp 跨 loop 关闭问题（见 openviking_litellm_loop_fix），因此仅靠 async_client_cache 补丁并不充分

## 根因
- 当不存在 running loop 时，openviking/utils/async_client_cache.py 中的 close_all()（第 132 行）会调用 asyncio.run(self._close_clients(...))（第 146 行），创建一个新的 loop 来关闭 clients
- 缓存的 clients 是在服务器的主 loop 中创建的（例如 AsyncOpenAI / Volcengine async SDK 内部的 aiohttp ClientSession 绑定到主 loop）
- 触发链：OpenAIEmbedder.close()（同步） -> close_all_with_close() -> 当不存在 running loop 时进入 asyncio.run 分支 -> 在一个新的 loop 上关闭绑定到主 loop 的 sessions -> RuntimeError
- OpenViking 0.5.3 是常规的 site-packages 安装（C:\Program Files\Python310\Lib\site-packages\openviking），没有 source checkout

## 修复
- 已修补 async_client_cache.py，以跟踪每个 client 的 home loop，并在该 loop 上关闭，而不是在新的 loop 上关闭
- pop_all() 记录 client 的创建 loop；close_all() 被重写为 loop-aware 的关闭逻辑
- Cross-thread 情况下，现在会在目标 loop 上 await 关闭完成，以避免 fire-and-forget 的“Unclosed client session” / “Task was destroyed but it is pending”；same-loop 情况则避免 deadlock
- 已验证：三条真实路径（cross-loop / cross-thread awaited / same-loop inline）都能干净关闭，没有 RuntimeError，也没有 unclosed-session warnings

## 部署状态
- 补丁已写入已加载的 site-packages 副本；syntax check 和 module-level tests 通过
- 正在运行的 openviking-server.exe 仍在内存中持有旧代码；修复只有在 service restart 后才会生效（watchdog 可以自动恢复）

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "openviking_async_loop_fix",
  "source_extraction_id": "10a5b6db04964ff69bb531bc5aeb19fe",
  "peer_id": "deepseek-harness-default-workspace",
  "version": 3,
  "memory_type": "entities"
}
-->