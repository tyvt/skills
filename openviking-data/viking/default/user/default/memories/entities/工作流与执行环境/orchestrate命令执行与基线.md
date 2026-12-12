# orchestrate命令执行与构建基线
DSH 中构建、lint 与结构化命令执行的门禁、流程和基线要求。

## 执行方式
- 构建/lint 必须走 `orchestrate` 的 `op:"full"`，流程为 `generate_command→security_guard→_run_pwsh`。
- `op:"tool"` 只做文本处理，不跑 pwsh、命令、构建或读盘。
- 结构化执行要求绝对 workdir、安全 program/args；shell 元字符须走授权流程。
- 临时产物不写入项目树。

## 基线
- 实施前基线要求 `PY_EXIT=0`、`NODE_EXIT=0` 且无预先错误。
- estate-manage Java 编译基线为 `mvn.cmd -pl zhi2-autonomy/zhi2-autonomy-server -am install -DskipTests`，不是 npm。
- 仅改 `D:\plan` 下计划文档且不动项目代码时，可在实施前建立构建基线。


<!-- MEMORY_FIELDS
{
  "category": "工作流与执行环境",
  "name": "orchestrate命令执行与基线",
  "source_extraction_id": "83178cc22555457d8fec0fe1703f07e0",
  "version": 1,
  "memory_type": "entities"
}
-->