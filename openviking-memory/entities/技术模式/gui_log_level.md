# GUI 日志面板过滤 INFO 修复
Dota2Helper GUI 模式中的 logger 默认级别为 WARNING，导致 LOG.info 输出的阵容锁定、TRIGGER 和[模拟GSI]日志无法进入面板。

## 问题根因
- gsi_server 的阵容锁定、TRIGGER 等触发日志使用 LOG=getLogger("dota2-helper") 打印。
- GUI 的 QtLogHandler 挂在 LOG 上，但 GUI 模式没有调用 basicConfig 设置 logger 级别。
- logger 默认 WARNING 过滤 INFO，因此 LOG.info 日志全部被拦截。
- CLI 模式 basicConfig 位于 app_gui.py:482，GUI 模式需要单独设置级别。

## 解决方案
- 在 QtLogHandler 挂载处设置 LOG.setLevel(logging.INFO)。
- 保留 CLI basicConfig 的逻辑，只补上 GUI 模式的 logger 级别设置。
- 修复后重跑 selftest，检查日志面板是否包含阵容锁定、TRIGGER 和[模拟GSI]。

## 验证与归属
- 日志面板包含阵容锁定、TRIGGER/金币、TRIGGER/升级以及多处[模拟GSI]。
- TRIGGER/金币证据为金币 1401 达到 1400；TRIGGER/升级证据为等级 5→6。
- 所属项目：Dota2Helper；涉及文件：app_gui.py、gsi_server 相关代码；验证日期：2026-12-03。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "gui_log_level",
  "source_extraction_id": "81f65101dce24876929124d99e2e797b",
  "version": 1,
  "memory_type": "entities"
}
-->