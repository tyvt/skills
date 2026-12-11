# run-openviking-snapshots.ps1
用于停止 OpenViking、串行运行三个快照脚本并提交与推送结果的 PowerShell runner。
## 执行流程
- 路径为 `D:\repository\skills\scripts\run-openviking-snapshots.ps1`。
- 先根据运行情况停止 OpenViking，随后依次调用数据、记忆、迁移归档三个 Node 快照脚本。
- 三个脚本共享 `--commit --reason $Reason`，当 `-Push` 为真时追加 `--push`。
- 任一脚本返回非零码时记录 `FAILED` 并抛出异常。
## 日志与恢复
- `Invoke-Snapshot` 将脚本所有输出重定向到 `$LogDir\$tag.out`，逐行写入日志后删除临时文件，并记录 `EXIT`。
- 若快照前 OpenViking 正在运行，`finally` 块会调用 `Start-OpenVikingIfDown` 恢复服务。
- `Start-OpenVikingIfDown` 用最小窗口启动 `openviking-server`，并等待端口 1933 监听；未恢复时记录错误。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "脚本",
  "name": "OpenViking 快照运行器",
  "source_extraction_id": "d2d7ff6910fc41e2a200b0fdca34807f",
  "version": 1,
  "memory_type": "entities"
}
-->