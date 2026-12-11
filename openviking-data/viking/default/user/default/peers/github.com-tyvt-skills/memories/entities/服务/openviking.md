# OpenViking
OpenViking 是 github.com-tyvt-skills 记忆流水线使用的检索与记忆服务，相关 CLI 与 reindex 状态会影响消费层验收。

## CLI 与已知缺陷
- ov CLI 位于 `C:/Program Files/Python310/Scripts/ov.exe`。
- 用户 2026-12-11 陈述：后台 reindex 使用裸 asyncio.create_task，无引用保存或超时，重启后可能变僵尸并永久阻塞同 URI 后续操作。
- 官方修复在 PR #3513；当前版本是否包含该修复无法确认。

## 2026-12-11 状态
- health 正常；`bug_root_cause/estate-manage/` 子树 ov reindex 请求超时。
- 任务中曾有 -G 的 admin_reindex，已 cancelled（manual zombie clear）；`bug_root_cause/-G` 树上已有 4 条记忆。
- 队列中仍有大量 content_write pending（含历史僵尸任务），不宜大批量 `--wait` 写入；单次 ov write 返回 CONFLICT/busy 时按偏好记忆整批 defer，不要边写边 reindex。
- 2026-12-11 已停止 bug_root_cause/-G 后台 reindex 轮询 job pwsh-3b1f714ef61a4308；reindex 与 JSON 修复验收无关，如需清锁按 hop200 流程。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "服务",
  "name": "openviking",
  "source_extraction_id": "afa60056817a4265993edac1b932f133",
  "version": 1,
  "memory_type": "entities"
}
-->