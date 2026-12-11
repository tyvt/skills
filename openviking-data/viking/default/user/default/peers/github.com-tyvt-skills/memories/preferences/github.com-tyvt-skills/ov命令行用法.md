- `ov grep <pattern> -u <uri>`：pattern 为位置参数且必须放首位，目标 URI 用 -u/--uri 提供；`--pattern` 无效。
- `ov tree <uri> -l <levels> -n <count> -L <depth>`：URI 为位置参数且不支持 -u，例如 `ov tree <uri> -l 128 -n 20 -L 2`。
- `ov glob <pattern> -u/--uri <uri> -n <count>`：pattern 为位置参数且必须放首位，目标 URI 用 -u/--uri 提供；把 URI 作为第二个位置参数会报 `Unexpected argument`；`-s` 每项一行，`-o json` 返回 `{"ok":true,"result":{"matches":[...],"count":N}}`。
- `ov overview <directory-uri>` 读取目录 L1 概览并支持 `-o json` 机器可读输出。
- `ov reindex` 需要完整 `viking://` URI；像 `bug_root_cause/` 这样的相对路径会返回 `[INVALID_URI]`，子树已被 reindex 会返回 `[CONFLICT] already has a reindex in progress`。
- reindex 任务列表在 `ov reindex` 仍返回 `[CONFLICT]` 时可能不显示子树 reindex 锁。
- `ov status --verbose` 显示完整组件表；`ov observer queue` 与 `ov observer models` 检查队列与模型细节。
- reindex 冲突阻塞工作时，用 `ov task list`（可带 `--task-type reindex --status running`）、`ov task status <task-id>`/`ov task cancel <task-id>` 与 `ov wait` 检查或等待排队中的异步处理；`ov task list -o json` 可能返回空数组。
- 用 `C:\Program Files\Python310\Scripts\ov.exe` 直接执行 OpenViking 命令；`python.exe -m ov` 会报 `No module named ov`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "ov命令行用法",
  "source_extraction_id": "37c5c4ab22ff40068b042795e463e0bf",
  "version": 1,
  "memory_type": "preferences"
}
-->