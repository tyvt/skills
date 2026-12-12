# extract_decisions 批次探针 dry-run 执行与交接（hop6）
这是 github.com-tyvt-skills 于 2026-12-12（本地 12:12–12:32，Asia/Shanghai）在 session-dda595d1 决策提取链 hop6 执行的只读 dry-run 探针批次；因成本超阈值按链路协议 doc §9 第3条打包交接 hop7。

## 探针与门禁
- 探针脚本 `C:\Users\Administrator\AppData\Local\Temp\mempipe-hop6-probe.ps1` 先创建，后因 PowerShell 语法 typo 更新成功；两次后台作业分别为 pwsh-94d159b26556404d（语法 typo）与 pwsh-d38e64ae20194309（修复后）。
- 会话开始先用 todo_write 外部化计划（gates 要求 file writes 前），todo 更新为 4 pending、1 in progress、1 completed。
- build-gate：该仓库为 Python memory-pipeline repo（无前端/npm build），batch 仅调用已有脚本、无代码改动；build/test baseline 记为「未执行（非前端项目，本跳不改代码）」。

## dry-run 逐仓结果
- 探针自 2026-12-12T12:12:53+08:00 起逐仓扫描 git history，均 exit=0：门户 written=370、门户H5 14、门户后端 9、苏住房C 335、苏住房G 924、苏住房后端 454、苏住房防汛C端 245、太仓G 115、太仓一网通办H5 28、太仓存量房 176、太仓物管 110。
- 太仓物管后端（PID 13536，创建于 12:32:31）dry-run 卡住约 9 分钟仅耗 3.65625s CPU，判定为阻塞而非计算，已干净 kill。

## 关键发现与交接
- 卡住根因：dry-run 的 dedup 会调用 `ov.exe ov search`（子进程 PID 25204：`ov.exe ov search dedup_key:bug_fix:6a9a274a959c1e4b --limit 3`），该调用可能 hang，导致太仓物管后端 stall。
- 成本达 154k > 150k 阈值，按 doc §9 第3条交接 hop7，并加载 handoff skill 打包 state。
- dedup 映射日志被 token-guard 截断（logRef=a03683ed1b0a429d866fb3b225b0e0c5）；本跳未改仓库生产代码、未起第二写进程。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "extract_decisions批次探针交接",
  "source_extraction_id": "d37e32eaa54147089db023a9c70c1f2a",
  "version": 1,
  "memory_type": "entities"
}
-->