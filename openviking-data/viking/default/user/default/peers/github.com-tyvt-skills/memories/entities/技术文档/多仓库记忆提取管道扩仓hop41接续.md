# 多仓库记忆提取管道扩仓 hop41 接续
github.com-tyvt-skills 的扩仓链于 2026-12-12 承接 hop40 交接文档开始 hop41，开局无后台 job，准备判活续跑 batch3。

## 链与继承
- chain_id=多仓库记忆提取管道扩仓，hop=40→41；不设 maxHops，终止只看第 4 节未完成项清空。
- 原始目标：对零覆盖仓扩仓补提，先做门户/苏住房/园区/太仓系，复用现成命令、单写进程、每批抽查；验收＝零覆盖仓 OV 产出记忆＋抽查召回可用。
- 不重做第 3 节已完成项（batch2 结案、dry-run 取证、runner 构建、hop17–40 存活与监听取证、idx51→54 推进取证）。

## 开局状态与待办
- 开局 job_list 无后台 job（hop40 watchdog pwsh-abc436e3ff19420f 已 WATCH_DONE 随会话消失）。
- hop40 末 state=running/phase=dry/idx=54/repo=靖江商品房V0/hb=16:06:17/done-dry=54/done-run=1/writtenTotal=0。
- 第 4 节待办：续跑 batch3（55 候选仓）；Phase A dry 已到最后一仓 idx54/55，即将转 Phase B 对 keep 仓 --wait 落库，落库后需 OV 召回抽查验收。

## 判活与接续
- 判存活看父 pwsh PID 10472 加子进程命令行 `--only <repo> --dry-run`（子按仓 respawn、PID 会变，hop40 末子 python 34076）；存活则先停旧再挂 watchdog + 半分钟 job_output 监听，不重跑、不另起写进程。
- 若父 PID 10472 不在则幂等续跑 `pwsh -File $env:TEMP\mempipe-expand-batch3.ps1`。
- 再次触顶或跑完一段按 session-handoff 交接 hop41→42（chain_id 不变、不写 maxHops、DTSTART 用 (Get-Date).AddSeconds(15) 现算、target=new）。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "多仓库记忆提取管道扩仓hop41接续",
  "source_extraction_id": "f4ac8f7b3ba34a0f9f6f1aba1330bc7e",
  "version": 1,
  "memory_type": "entities"
}
-->