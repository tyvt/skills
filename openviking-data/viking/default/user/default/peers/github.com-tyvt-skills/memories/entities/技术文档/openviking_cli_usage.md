# OpenViking CLI 排障记录（记录）
这是 github.com-tyvt-skills 关于 OpenViking v0.5.5 在 bug_root_cause 记忆操作中观察到的 CLI 排障记录。

## 重索引问题
- `ov reindex <uri> --mode semantic_and_vectors --wait true` 可能因操作超过配置超时而以 `Request Timeout` 结束；可用 `ov config` 或 `ov config show` 增大超时。
- 对已有 reindex 进行中的 URI 再重建会返回 `[CONFLICT] ... already has a reindex in progress`。
- `openviking.storage.queuefs.reindex_processor` 可能在取消的 reindex 锁无法交接时记录 `[Reindex] Failed to release cancelled lock handoff: handoff recovery required: token_unavailable`。

## 等待参数
- `ov wait` 不接受 URI 参数；执行 `ov wait viking://... --timeout 120` 会因 `Unexpected argument` 失败。

## 权限与配置
- `ov task list --sudo -o json` 因 `~/.openviking/ovcli.conf` 缺少 `root_api_key` 而失败。
- 使用 `--sudo` 前可用 `ov config` 或 `ov config show` 检查并编辑当前配置。

## 卡住任务
- 当 `admin_reindex` 任务带 `isLocked=true` 且以 running、stage=queued 状态持续数分钟，可先标记为 `cancelled`，删除锁文件（如 `.exact.ovlock.bug_root_cause.cdd59f408479c797`）。
- 重试写入前需用 `ov health` 确认 HEALTH_OK 且 `isLocked=false`。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "openviking_cli_usage",
  "source_extraction_id": "c6d962f3ab2c47b094defedfd3afcb9b",
  "peer_id": "github.com-tyvt-skills",
  "version": 3,
  "memory_type": "entities"
}
-->