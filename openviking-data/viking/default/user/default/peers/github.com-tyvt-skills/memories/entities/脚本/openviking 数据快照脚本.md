# snapshot-openviking-data.mjs
OpenViking 数据镜像快照脚本，负责复制 viking 与 vectordb 数据并校验记忆 md 文件完整性。
## 校验规则
- `validateMd` 将 0 字节 md 判定为 `empty`，将 NUL 字节超过 5% 判定为 `nul ...`，将不是以 `-->` 结尾且包含 `MEMORY_FIELDS` 的文件判定为 `truncated`。
- `shouldValidateMd` 只校验 `.md` 文件中路径以 `memories/` 开头或包含 `/memories/` 的文件，忽略点开头文件。
- 用户记忆目录中的无效 md 会汇总到 `bad`，输出 "ERR: 记忆 md 校验失败" 后 `process.exit(2)`。
- 第一个数据段源目录不存在时输出 "ERR: 用户 data 源不存在" 后 `process.exit(1)`。
## 镜像行为
- `mirrorTree` 复制源树文件到目标树，并删除目标中源树不存在的文件。
- 快照完成后写出 `syncedAt`、`reason`、`src` 等元数据，支持 `--commit` 与 `--push`。
## 已观察问题
- 2026-12-11 03:00 的运行中，源树共有 22962 个 md，其中 27 个空 md 触发 `empty` 校验失败。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "脚本",
  "name": "OpenViking 数据快照脚本",
  "source_extraction_id": "d2d7ff6910fc41e2a200b0fdca34807f",
  "version": 1,
  "memory_type": "entities"
}
-->