# 多仓库记忆提取管道 hop67 交接
这是 github.com-tyvt-skills 记录的多仓库记忆提取管道 hop67 判活、抽查与交接状态。

## 链元信息与目标
- github.com-tyvt-skills 的逐仓决策记忆全量补提链于 2026-12-11 22:02 推进至 hop67；chain_id=多仓库记忆提取管道，hop=66→67；无 maxHops、禁标最后一跳，终止只看 written=0 收敛，与跳数无关。
- 依据交接文档 D:\plan\skills\HANDOFF-CHAIN-多仓库记忆提取管道-hop66-20261211-2200.md（52 行），按第9节接续 hop66；触发来源为定时提醒 schedule-f77390e8-dd1a-4b00-a083-7511dc56c2e0（2026-12-11T13:58:49Z）。
- 原目标「直接开始分仓库批量跑」：每批20–30条走正常 write 接口、不加 ov wait=true，脚本 --wait 为实际写入开关；验收=逐仓全量提取、每批抽查召回通过、消费层不退化。
- 本跳纯判活+抽查+交接：未改仓库代码、未起新写进程、未提交、未新建过程文件到项目目录。

## 本跳判活与抽查
- 判活 22:02:13：guard 26068、loop 36516、writer 25360（ppid=26068）存活；writer cmd=`extract_decisions.py --cat bug_fix,bug_root_cause,config,deploy_env --wait --limit 25`，与 hop52–66 同一 writer，未并发第二写进程。
- loop state 22:01:53：status=phase1-wait-prior、counts=2630（hop66 为 2605，+25 一批）、心跳新鲜；guard state next-running、nextPid=25360。
- ov dedup key 由 hop66 config:2ecaa9a4f6062f66 换为 deploy_env:7e2c7295e06bd5fa，明确前进；pipeline bytes 299314→302486（+3172）、mtime 22:00:13。
- 召回抽查通过：agent_recall_rerank.py 查询 zhi2-web-admin bug_fix 决策 → find_count=12、grep_expand=8、rerank rank14→1，与 hop16–66 基线一致。
- recall_diagnose 已补跑：4 锚点 data-property/delete-id/zs-table/decision-range 全 OK_NARROW，消费层未退化。

## 未完成、交接与红线
- 未完成项非空且 written=0 未收敛；hop68 继续判活+续跑，每批后抽查1–2条，召不回先查 write 路径再查 scope。
- 终止判定：status=converged + 抽查通过即链路终止、不排程；未收敛触顶则交接 hop68（target=new、无 maxHops、30s 内启动、prompt 仅四项）。
- 排程 schedule_create：DTSTART 取当前本地时刻+约15s（Asia/Shanghai，Get-Date 现算现用，≤30s），RRULE:FREQ=DAILY;COUNT=1，一次性投递。
- 红线：不据 counts 单字段持平判卡死；严禁并发第二个写进程；OpenViking 检索失败即换、不重试同形态。
- 禁重跑：hop18 limit 语义与失败 sha 3f7afb4a…、hop19–66 判活口径与抽查方法、已跑过的 recall_diagnose。


<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop67交接",
  "source_extraction_id": "140485bcd83e46528c897b8e882aafd7",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->