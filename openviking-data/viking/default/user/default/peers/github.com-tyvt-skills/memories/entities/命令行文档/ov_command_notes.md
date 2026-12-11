# OpenViking ov 命令补充笔记
记录 `ov` CLI 中 `ov task` 之外的命令选项与已知无效用法。

## ov reindex
- `ov reindex` 支持 `--mode vectors_only|semantic_and_vectors`、`--wait`、`--force`、`--sudo`。

## 无效命令
- `ov auth whoami` 不是有效命令，报 Unknown command: auth；CLI 建议使用 `ov auth health`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "命令行文档",
  "name": "ov_command_notes",
  "source_extraction_id": "97b3526e7fb646cc8b0e9c5fefb67b87",
  "version": 1,
  "memory_type": "entities"
}
-->