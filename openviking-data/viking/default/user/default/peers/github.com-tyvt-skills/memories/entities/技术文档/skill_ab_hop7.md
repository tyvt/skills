# skill A/B 评测重构 hop7 接续
这是 github.com-tyvt-skills 在 skill-ab-redesign 链接收 hop7 交接并进入 hop8、核查全量 pilot 状态并等待收敛的技术文档记录；项目目标、判据和命令见 `skill_ab_redesign`。

## 交接元信息
- 文件 `D:\plan\skills\HANDOFF-CHAIN-skill-ab-redesign-hop7-20261211-173136.md` 共58行；chain_id=skill-ab-redesign，本文件由 hop7 写入，下一跳 hop8；prompt 用 hop=8。
- 触发：cost-meter 本会话等效成本155k（>150k，含 cache 重读）+ reasoning-watchdog output5k无工具调用；处于步骤边界，pilot 为独立 OS 进程。
- hop7 监控 job `pwsh-30649c56118342f8` 每30s心跳、deadline18:10、随本会话结束终止；新会话须自行用 Win32_Process 复核，勿依赖该 job。

## 当前核查状态
- 交接文档已推进到 hop7：`HANDOFF-CHAIN-skill-ab-redesign-hop1-20261211-1647.md`、`HANDOFF-CHAIN-skill-ab-redesign-hop2-20261211-1652.md`、`HANDOFF-CHAIN-skill-ab-redesign-hop3-20261211-1702.md`、`HANDOFF-CHAIN-skill-ab-redesign-hop4-20261211-1707.md`、`HANDOFF-CHAIN-skill-ab-redesign-hop5-20261211-171219.md`、`HANDOFF-CHAIN-skill-ab-redesign-hop6-20261211-171630.md`、`HANDOFF-CHAIN-skill-ab-redesign-hop7-20261211-173136.md`；hop5/hop6 已运行并再次触顶交接。
- hop7 17:31:36 复核 PID17052 存活、ab-v2.json rows.Count=2（smoke，dump-at-end未落盘）；2026-12-11 18:14:52 全量 pilot 落盘完成：输出到 `D:\repository\skills\skill-ab-bench\results\ab-v2.json`，约 1.2MB（1,239,230 字节、rawLen 953892），Python 读得 ROWS=360、ERRS=75、SKILLS=agent-browser/concise-report/deploy-env/session-handoff/worktree-snapshot、ARMS=A,B,C,D、SEEDS=11,22,33；harness 进程全部退出，步骤1完成，转入步骤2分数聚合（score-v2.ps1 + rubric_score.py）。
- 命令预览为 cards=30 arms=4 seeds=3 total=360、wrote rows=360、status completed / exit code 0；预览称 err=None，但后续 Python 统计为 75 个 error，需以统计为准。
- PowerShell ConvertFrom-Json 对 1.2MB `ab-v2.json` 报 PARSE_ERR（空属性名会报「The provided JSON includes a property whose name is an empty string」，需加 -AsHashtable；本次因此把已落盘误报为 PILOT_DEAD_INCOMPLETE，须先核对文件 mtime/字节数再下结论）；`ab-v2-score.json` 仍是 17:01:16 的 573 字节旧 smoke 聚合（keys=format_error,skills），`rubric-v2.json` 缺失；`REPORT-v2.md` 第26-27行第五节仍为「未产出」，尚未写四臂成功率/CI/结论。
- `REPORT-v2.md` 与 `results/ab-v2.json` 尚未被 git 跟踪；git status 另有多项已修改与未跟踪文件，收尾需清产物并仅本地 commit（不推送）。

## 下一跳处理
- 第一优先：以当前 ROWS=360 进入聚合，不再重启/重跑已完成的 pilot；若需复核后台进程用 `Get-CimInstance Win32_Process -Filter "Name='python.exe'"` 查 PID17052，勿依赖 job_list。
- （pilot 已完成，原待判定逻辑留存）原第一优先：进程在且 ROWS<360 则后台+watchdog每30s等，禁前台静默直跑和重启；进程死且 ROWS<360 才 `pwsh run-ab-v2.ps1 -Pilot` 后台重启；估算17:05:06启动、约17:44落盘。
- 按 `skill_ab_redesign` 的聚合、rubric、定稿与提交流程推进；收尾前确认第五节从「未产出」改为每 skill 四选一结论挂数据。
- 环境：网关 http://127.0.0.1:3425/v1、模型 workbuddy/deepseek-v4.1-flash；harness 每行最多 6 轮 HTTP、单次 timeout=120，网关实测 HTTP200/1.1s；低 CPU（0.4s/42min）是阻塞 I/O 正常表现，进程存活+stdout 缓冲+dump-at-end 时勿重启。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "skill_ab_hop7",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_ids": [
    "41144d9c0ed543569d864bf26f2d4d3b",
    "600bfe19309d4bd5a266d744d9ffe749"
  ],
  "source_extraction_id": "344edfb0ea134de19fbc4a952bebfc65",
  "version": 2,
  "memory_type": "entities"
}
-->