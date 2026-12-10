# OpenViking CLI（ov）（记录）


# OpenViking CLI（ov）
`ov` CLI 是 OpenViking v0.5.5 的命令行界面——一个面向 AI agent 的上下文数据库，供运行在 MCP 之外的流水线和审计脚本使用。

## 核心命令
- 配置与状态命令：config、health、status、language、tui。
- 导入与管理命令：add-resource、add-skill、skills、mcps。
- 检索命令：find、search、grep、glob、abstract、overview、read。
- 文件系统命令：ls、tree、mkdir、rm、cp、mv、stat、attrs、acl、get、write、set-tags。

## add-resource
- `ov add-resource` 把本地文件、文件夹、URL、仓库或整站导入 OpenViking，可用 `--wait` 等待完成。
- 目标位置用 `--to`、`--parent` 或 `--parent-auto-create` 指定；`--to` 不能与 `--parent` 组合，`--parent-auto-create` 也不能与二者组合。
- 过滤选项包括 `--include`、`--exclude`、`--ignore-dirs`、`--strict` 和 `--no-directly-upload-media`。
- 元数据与模式选项包括 `--tags`、`--tag-mode`、`--manifest`、`--add-type`、`--reason`、`--instruction`、`--processing-mode` 和 `--watch-interval`。
- 流水线和审计脚本通过子进程调用 `ov`，并用 `--output json` 解析结果。

## 使用约束
- 脚本使用 `ov` CLI，因为 OpenViking SDK 顶层模块没有导出所需的 API。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tool",
  "name": "openviking_cli",
  "source_extraction_id": "307c7ca2935f49a9b053087dd3cab12b",
  "version": 1,
  "memory_type": "entities"
}
-->