# 多仓库记忆提取扩仓 hop27 接续
这是 github.com-tyvt-skills 在多仓库记忆提取管道扩仓链（mempipe-expand-batch3）接收 hop26 交接、只读监听 runner 存活、成本触顶后准备交接 hop28 的记录。

## 目标与进度
- 用户原始目标（2026-12-12 09:47）：总结仓库批量抽取已完成与可做项；随后「按你的建议做吧」采纳 P0：对零覆盖仓扩仓补提，优先门户/苏住房/园区/太仓系，复用现成命令、单写进程、每批抽查；验收＝零覆盖仓在 OV 产出记忆文件且抽查召回可用。
- chain_id=多仓库记忆提取管道扩仓，本跳 hop27（接 hop26 交接文档）；不设 maxHops，终止只看第 4 节清空，skill 模板 maxHops=10 不适用。
- 第 6 节清单实为 55 仓（文案常写「54」，以逐字清单为准，runner 按 55）；batch2（12 仓 writtenTotal=222）已结案勿重跑。
- hop1–25 继承：split 修复 commit 446f0c6eb+push（HTTP/1.1）、selftest/dry-run 全绿、plan v24（approved_sha256=520f0bd0…c40a3eb5a）已过 gate 勿重送审、园区+租赁 12 仓 written=190、盘点 140 仓、hop15–26 runner 跨会话存活与有界监听取证。
- 本跳末 state：phase=dry/status=running/repo=昆山市民/idx=31/total=55/heartbeatAt=2026-12-12T14:43:15.0024900+08:00/writtenTotal=0；done-dry=31、done-run=1；昆山G 慢 dedup 自 14:33:14 触发 600s 兜底（约 14:43:14，exit=-99/written=0）后推进到昆山市民。

## 存活监听与取证
- 会话初 job_list 显示无后台 job，hop26 watchdog（pwsh-0d05d0183f054474）已随会话消失，probe 文件已被清理。
- 父 pwsh PID 10472（命令行运行 $env:TEMP\mempipe-expand-batch3.ps1）+ 子 python PID 4924（--only 昆山市民 --dry-run）存活；PowerShell 计算属性报 ParserError 后拆成两条简单命令查得。
- 按 §4.1「存活则禁止另起并行写进程」：本跳未重跑、未另起写进程，仅挂只读 watchdog。
- 新建只读探针 C:\Users\Administrator\AppData\Local\Temp\mempipe-hop27-probe.ps1 与后台 job pwsh-f98acb80672744c0；TICK 1–8（14:44:00—14:47:31）均 parentAlive=True/childAlive=True/done-dry=31/done-run=1，watchdog 完成 exit 0。
- 昆山市民 dry 日志 mempipe-b3-d-31.out/.err 自 14:43:15 起 0 行、heartbeat 冻结约 4 分钟，属慢 dedup 签名（600s 窗口约至 14:53:15），非挂死；8 tick 后仍未越过 idx=31。

## 约束、坑与下跳
- runner 根目录 D:\repository\skills；runner 存活则只挂 watchdog + 半分钟 job_output 监听（job_list 核实旧 job 先停再起），父 pwsh PID 10472 已死则 pwsh -File $env:TEMP\mempipe-expand-batch3.ps1 幂等续跑（读 done-dry/done-run 跳过已完成）。Phase A dry 约 1–2.5 分/仓，Phase B 对 keep 仓 --wait 落库。
- 坑：push 用 git -c http.version=HTTP/1.1 push origin main 且提交限定单文件；plan v24 已过 gate 勿重送审；explore 被拦改用 pwsh Get-Content -LiteralPath -Encoding UTF8 直读勿重试；write 首落地先 todo_write；job_output 换不同 timeout（35s→65s→20s）；03:00 起 python 27560（ov-server）/java 属其它会话勿杀；build-gate 误报注明「未执行+原因」。
- 下跳 hop28：先报目标与第 4 节待办、查 state+存活 python、job_list 核验旧 watchdog；触顶或跑完一段按 session-handoff 交接 hop27→hop28（chain_id 不变、不写 maxHops），DTSTART 用 Get-Date 现算 +10~20 秒，target=new。
- 收尾清理：$env:TEMP 下 mempipe-expand-batch1.*/batch2.*/batch3.*、mempipe-b[23]-*.out/.err、mempipe-hop*.log/.ps1/.out/.err（含本跳 mempipe-hop27-probe.ps1）、mempipe-hop6-probe.*、dsh-spill-*；停所有 watchdog job（非前端项目，无验证图）。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "多仓库记忆提取扩仓hop27",
  "source_extraction_id": "6eab1dab9db04b739b7e2ad67de88493",
  "version": 1,
  "memory_type": "entities"
}
-->