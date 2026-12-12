# 多仓库记忆提取管道 hop26 交接
github.com-tyvt-skills 的该链 2026-12-11 第26跳判活健康、持续写入但未收敛，召回抽查通过并交接 hop27。

## 元信息与验收
- chain_id=多仓库记忆提取管道；hop=26→27；不设 maxHops、禁标最后一跳，终止只看第6节清空。
- 交接文档 `D:\plan\skills\HANDOFF-CHAIN-多仓库记忆提取管道-hop26-20261211-2005.md` 共51行；工作目录 `D:\repository\skills\scripts\memory-pipeline`。
- 原目标「直接开始分仓库批量跑」、逐仓决策记忆全量提取；验收=written=0（loop status=converged）+每批召回通过+消费层不退化。

## 未完成项/判活口径
- 续跑到 written=0：用 loop/guard state、writer 4328、ov.exe 子进程、pipeline mtime/total 判活并复用守候脚本；不据 stdout/瞬时 mtime 判卡死，禁并发第二写进程。
- 每批 `agent_recall_rerank.py "<repo> <cat> 决策" --json`；recall_diagnose 每3–5批；召不回先查 `extract_decisions.py:228` 写路径再查 scope，不先怀疑索引。
- 失败 sha `3f7afb4afcee2f4ca2c6a2a60a75feb2eb1b3c0e` 由 cn_password 拦为 skipped，当前不动。

## 本跳判活/抽查
- 20:05：loop 36516（心跳20:05:49）phase1-wait-prior、counts=1884；guard 26068（心跳20:05:34）waiting-4328；writer 4328（17:17:57起）及 guard/loop 存活。
- ov.exe 子进程5840/37224（20:05:56起）证明真实写入；phase1-wait-prior 等前序退出属预期、非故障。
- pipeline total=1884（done_sha=466/category_done=1418；extract_state.json mtime=20:02:32 持平），writer 未退出、未收敛。
- 召回通过：zhi2-web-admin bug_fix 决策 find_count=12、grep_expand=8、rerank 14→1，与 hop16/18/20–25 基线一致；输出落 `$env:TEMP\mempipe-hop26-recall.txt`。
- recall_diagnose 跳过：无新批次、累计约2批未达每3–5批；上次 hop22 四探针全 OK_NARROW。

## 续接/限制
- 禁重跑第3节：hop18 --limit 25 每仓上限语义、hop19–25 判活口径与抽查方法。
- 交接 hop27：target=new、无 maxHops、30秒内启动；schedule_create 用 DTSTART 当前+约15秒、RRULE:FREQ=DAILY;COUNT=1、一次性投递；prompt 仅交接文档路径、读第9节、chain 元信息（禁带 maxHops）和一句目标。
- 仅续跑数据、不改仓库代码、无需再问提交；过程产物落 `$env:TEMP`。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop26交接",
  "source_extraction_id": "90848c30ed9f4f47bffd26e63e739bd0",
  "peer_id": "github.com-tyvt-skills",
  "version": 6,
  "memory_type": "entities"
}
-->