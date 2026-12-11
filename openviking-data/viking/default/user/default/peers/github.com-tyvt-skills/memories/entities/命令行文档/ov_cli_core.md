# ov CLI 核心命令（记录）
`ov` CLI 提供文件系统、检索与观察器能力。

## 文件系统
- `ov ls`/`list`、`ov tree`、`ov mkdir`、`ov rm`/`del`/`delete`、`ov cp`、`ov mv`/`rename` 用于目录与文件操作。
- `ov stat`、`ov attrs`、`ov acl` 分别查看状态、属性和访问控制。
- `ov get` 将文件下载到本地路径。

## 检索与上下文
- `ov find` 做语义检索，`ov search` 做上下文感知检索（实验性）。
- `ov grep` 做内容模式搜索，`ov glob` 做文件 glob 搜索。
- `ov abstract` 对应 Level 0，`ov overview` 对应 Level 1，`ov read` 对应 Level 2 文件内容。

## 观察器
- `ov observer models` 检查 VLM、embedding 和 rerank 模型状态，`ov observer queue` 检查队列状态。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "命令行文档",
  "name": "ov_cli_core",
  "source_extraction_id": "c6d962f3ab2c47b094defedfd3afcb9b",
  "version": 1,
  "memory_type": "entities"
}
-->