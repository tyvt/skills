# 多仓库记忆提取管道 hop18 交接
github.com-tyvt-skills 的多仓库记忆提取管道链 2026-12-11 第十八跳交接文档，因 hop17 成本触顶 151k（>150k）续接；循环守候脚本已落盘后台运行，本文档无逐字编号第 9 节，「未完成」节即接续任务。

## 链元信息与完成判定
- chain_id=多仓库记忆提取管道，hop=18，maxHops=不设（AGENTS.md P0：禁设 maxHops、禁标末跳），终止只看第 4 节未完成项清空。
- 完成判定＝逐仓决策记忆全量提取完成（written=0 收敛、loop status=converged），每批抽查召回通过且 recall_diagnose 消费层无退化。
- 原始目标用户原话「直接开始分仓库批量跑」；节奏：每批 20–30 条走正常 write、不加 ov wait=true（脚本 --wait 是实际写入开关），每批 agent_recall_rerank.py 抽查 1–2 条 find -o json，recall_diagnose 每 3–5 批，召不回先查 write 路径再查 scope。
- 工作目录 D:\repository\skills\scripts\memory-pipeline，成功写入走 ov CLI（timeout=120）；本链仅续跑数据写入、不改代码、无需再问提交；用户明确不在工作区留过程产物。
- 工具坑：file_reader（auto/hy4flash-free）无法读本地文件；orchestrate op:tool 无执行能力、不重试同形态；精确已知路径直接用 pwsh Get-Content、截断尾部用 p0_log_read 窄读。

## 循环守候脚本（hop17 落盘，闭合断链缺口）
- $env:TEMP\mempipe-hop16-loop.ps1（后台 PID 36516，pwsh -NoProfile -File 脱离会话）：阶段1 轮询等 prior 守候 26068 退出且无 extract_decisions.py 写进程（严禁并发）→ 阶段2 循环 Start-Process python extract_decisions.py --cat bug_fix,bug_root_cause,config,deploy_env --wait --limit 25（cwd=scripts\memory-pipeline，stdout/err 落 $env:TEMP\mempipe-hop16-loop-batch.out/.err）。
- 每 30s 心跳写 $env:TEMP\mempipe-hop16-loop.state.json；每轮比对 Counts=done_sha.Count+category_done.Count，after<=before（written=0）即 status=converged 并 exit。
- 修正：初版误写 $pipe='D:\repository\skills\memory-pipeline'（漏 scripts\）致 counts=0 假读；已改为 ...\scripts\memory-pipeline、给 Counts 加 Test-Path 早退 -1；ParseFile 校验 SYNTAX_OK；删旧 state 后重启。

## 进度与判活（2026-12-11）
- hop16 落守候脚本 $env:TEMP\mempipe-hop15-guard.ps1（PID 26068）为单批接力（等 4328 退出起一批即退出）；hop16 召回抽查命中 12 条、rerank 14→1。
- hop1/2：extract_decisions.py:228 ov write 不带 ov wait；首批 estate-manage/common-flowable 写 15 条、find 命中 87%；中文口令脱敏+硬失败三态容错提交 06521b275（2 files 43+/13-），改前/改后 py_compile+selftest exit=0。
- hop3–hop16 逐跳回报目标待办、未重跑已完成项；category_done 922→1016→1046→1105。
- 19:33:41 判活：写进程 4328 ALIVE（17:17:57 起）、守候 26068 ALIVE（waiting-4328）、循环守候 36516 ALIVE（phase1-wait-prior）、loop state counts=1655、pipeline done_sha=466/category_done=1189/total=1655；阶段1 等 26068+4328 退出后才起批，符合预期、无并发。

## 未完成接续任务
- 判活+续跑至 written=0：以 loop state status/lastHeartbeat/counts+进程+pipeline state mtime 判活；stdout 缓冲致 STALL 假阳性，勿据 stdout 判卡死；预期 4328 退出→26068 起一批退出→36516 phase1 放行→phase2 循环 round N，收敛时 status=converged。
- 每批抽查召回：agent_recall_rerank.py "<repo> <cat> 决策" --json 查 find_count/rank。
- 失败 sha 3f7afb4afcee2f4ca2c6a2a60a75feb2eb1b3c0e 由 check() 的 cn_password 规则拦为 skipped，当前不动，除非显式要入库才另议脱敏改写。
- 终止：status=converged（written=0）+抽查通过→第 4 节清空、回报链路终止、不排程；再次触顶且未完成项非空→交接 hop19（新会话 target=new）。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop18交接",
  "source_extraction_id": "6578f75946cc463eb0743b4e77faa32e",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->