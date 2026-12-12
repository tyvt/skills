# 多仓库记忆提取管道扩仓 hop42 接续
github.com-tyvt-skills 的扩仓链于 2026-12-12 承接 hop41 交接文档开始 hop42，开局 job_list 无后台 job，准备判活续跑 batch3 并观察 Phase A dry 转 Phase B 落库。

## 链与继承
- chain_id=多仓库记忆提取管道扩仓，hop=41→42；不设 maxHops，终止只看第 4 节未完成项清空。
- 原始目标：对零覆盖仓扩仓补提，先做门户/苏住房/园区/太仓系，复用现成命令、单写进程、每批抽查；验收＝零覆盖仓 OV 产出记忆＋抽查召回可用。
- 不重做第 3 节已完成项（hop1–41、batch2 结案、dry-run 取证、runner 构建、idx51→55 推进取证）。

## hop41 收尾状态
- hop41 末 state=running/phase=dry/idx=55/repo=靖江物管/hb=16:09:41/done-dry=55/done-run=1/writtenTotal=0；Phase A dry 已到最后一仓（idx55/55），即将转 Phase B。
- hop41 watchdog pwsh-428c38e7bd4a4cac 监听 TICK1–8：TICK2（16:09:49）idx54 靖江商品房V0→idx55 靖江物管、done-dry 54→55、hb→16:09:41、子 respawn `--only 靖江物管`。
- 期间子 34076 退出→14080 活跃、dedup 新 key `deploy_env:54d39a23d731da45`→非假死；WATCH_DONE exit 0。

## 待办与接续
- 第 4 节待办：续跑 batch3（55 候选仓）；Phase B 对 keep 仓 `--wait` 落库（done-run=1、writtenTotal=0），落库后做 OV 召回抽查验收。
- 判存活看父 pwsh PID 10472 加子进程命令行 `--only <repo> --dry-run`（hop41 末子 14080，子按仓 respawn、PID 会变）；存活则不重跑、不另起写进程，只挂 watchdog + 半分钟 job_output 监听（先 job_list 停旧再起新）。
- 若父 PID 10472 不在则幂等续跑 `pwsh -File $env:TEMP\mempipe-expand-batch3.ps1`；再次触顶按 session-handoff 交接 hop42→43（chain_id 不变、不写 maxHops、(Get-Date).AddSeconds(15) 现算、target=new）。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "多仓库记忆提取管道扩仓hop42接续",
  "source_extraction_id": "e1e3c1d1c0a94ae5bd246e13b2e08f18",
  "version": 1,
  "memory_type": "entities"
}
-->