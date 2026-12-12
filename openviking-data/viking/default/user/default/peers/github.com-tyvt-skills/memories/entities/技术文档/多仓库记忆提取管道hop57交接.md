# 多仓库记忆提取管道 hop57 交接
github.com-tyvt-skills 的多仓库记忆提取管道链 2026-12-11 第57跳抽查召回进行中。

## 接续元信息与待办
- chain_id=多仓库记忆提取管道，hop=57，接续 hop56 交接文档（48行）；不设 maxHops、禁标最后一跳。
- 原始目标「直接开始分仓库批量跑」；验收=written=0（status=converged）+每批抽查召回通过+消费层不退化。
- 第6节待办三项：判活+续跑至 written=0、每批抽查召回、失败 sha 3f7afb4afcee2f4ca2c6a2a60a75feb2eb1b3c0e（cn_password 拦 skipped）当前不动。
- 禁重跑第3节：hop18 --limit 25 每仓上限语义与失败 sha 定论、hop19–56 判活口径与抽查方法。

## hop57 判活结论
- 判活时点 2026-12-11 21:27:45：loop state status=phase1-wait-prior、heartbeat=21:27:22、counts=2398（与 hop56 持平）。
- 进程全存活：guard 26068（ppid=30296）、loop 36516（ppid=25692）、writer 25360（ppid=26068，跑 extract_decisions.py --cat bug_fix,bug_root_cause,config,deploy_env --wait --limit 25），未起第二写进程。
- ov.exe dedup 子进程 26424（ppid=25360）跑 dedup_key:deploy_env:1fd33db2670f8285 --limit 3，链 26424→16172→20904 同 key；key 由 hop56 的 bug_fix:9248848d… 换为 deploy_env:1fd33db2…，证明 writer 跨分类推进、非挂起。
- pipeline state extract_state.json mtime=21:24:51、bytes=274056（与 hop56 持平，处于 dedup 检查期）；按红线不据 counts 单字段/瞬时 mtime 判卡死。
- 结论：链路健康、持续推进、非卡死、非收敛；phase1-wait-prior 等 priorGuard+writer 退出符合预期。

## 抽查口径与工具坑
- 每批抽查 agent_recall_rerank.py "<repo> <cat> 决策" --json（脚本在 D:\repository\skills\scripts\memory-pipeline\），基线 find_count=12、rerank 14→1；recall_diagnose 每3–5批（hop53 刚跑过，hop54/55/56 未跑，累计不足暂跳过）。
- 召不回先查 write 路径 extract_decisions.py:228 再查 scope（--scope/NARROW_SCOPE），不先怀疑索引；守候脚本 mempipe-hop15-guard.ps1 与 mempipe-hop16-loop.ps1。
- 判活/进程输出两次被 token-guard 截断（logRef=a55ec0a…、91b2bb3c…），改紧凑格式只抓必需字段，用 p0_log_read 窄读（2000字符/40行）。
- 下一跳排程：schedule_create，DTSTART 当前本地时刻+约15秒（Asia/Shanghai，Get-Date 现算现用，≤30s），RRULE:FREQ=DAILY;COUNT=1，target=new、无 maxHops；prompt 仅四项——交接文档路径、读第9节、chain 元信息（禁带 maxHops）、一句目标。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop57交接",
  "source_extraction_id": "e1b301e771e04e45a421d14a61291612",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->