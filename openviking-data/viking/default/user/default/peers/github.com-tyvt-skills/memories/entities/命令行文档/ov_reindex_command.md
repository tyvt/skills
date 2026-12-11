# OpenViking ov reindex 命令（记录）
OpenViking v0.5.5 的 `ov reindex` 为 Viking URI 重建语义与向量产物。

## 用法
- 语法为 `ov reindex [OPTIONS] <uri>`；示例目标为 `viking://projects/acme`。
- `--mode <vectors_only|semantic_and_vectors>` 选择仅重建向量，或先重建语义产物再重建向量。
- `--wait <true|false>` 控制是否等待完成，`--force` 跳过指纹比较并重建所选数据。
- `--tags <k=v>` 接受逗号分隔的检索标签，`--tag-mode <replace|append|clear>` 更新标签且 `clear` 无需标签。
- `--recursive <true|false>` 仅影响 `semantic_and_vectors`，用于控制是否递归处理子目录。

## 全局选项
- 全局选项包括 `-o/--output <table|json>`、`-c/--compact <true|false>`、`--account`、`--user` 和 `--sudo`。
- `--sudo` 允许使用 root API key 执行 admin、system、reindex 以及 task status/list 命令。

## 后续与错误
- 可用 `ov task list` 检查 reindex 工作，并用 `ov find "query" -u <uri>` 验证检索。
- `ov reindex status` 与 `ov reindex list` 无效：`status`/`list` 会被当作 URI，报 `[INVALID_URI] Invalid URI: ... URI must start with 'viking://'`；查看任务应使用 `ov task list`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "命令行文档",
  "name": "ov_reindex_command",
  "source_extraction_id": "c6d962f3ab2c47b094defedfd3afcb9b",
  "version": 2,
  "memory_type": "entities"
}
-->