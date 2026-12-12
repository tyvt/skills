# 多仓库记忆提取管道
多仓库记忆提取管道是一个通过连续跳次与交接文档推进的长期任务，目标是逐仓批量提取决策记忆，chain_id 为「多仓库记忆提取管道」。

## 目标与约束
- 完成判定为 written=0 收敛（loop status=converged）、每批抽查召回通过且消费层无退化。
- 用户要求每批 20–30 条走正常 write 接口、不加 ov wait=true；脚本 --wait 才是实际执行写入开关。
- P0 约束：不设 maxHops、禁标「最后一跳」，终止只看未完成项清空；触顶且未完成项非空则交接下一跳（target=new，30s 内启动）。

## 关键位置
- 工作目录 D:\repository\skills\scripts\memory-pipeline；extract_decisions.py 为写入主程序，--limit 25 是每仓上限；成功写入走 ov CLI（timeout=120）。
- agent_recall_rerank.py 用于召回抽查，recall_diagnose.py 用于消费层诊断。
- 状态文件（loop/guard）与 watchdog/日志等过程产物一律落 $env:TEMP，不在工作区残留。

## 判活与抽查口径
- 判活只认 total 增长 + writer/ov 子进程存活，不认 stdout/瞬时 mtime（stdout 缓冲致 STALL 假阳性）；严禁并发起第二个写进程。
- 召回抽查用 agent_recall_rerank.py "<repo> <cat> 决策" --json，基线 find_count=12、grep_expand=8、rerank 14→1。
- 召不回先查 write 路径（extract_decisions.py:228）再查 scope（--scope/NARROW_SCOPE），不先怀疑索引；recall_diagnose 每 3–5 批一次，四探针应全 OK_NARROW。

## 遗留项
- 失败 sha 3f7afb4afcee2f4ca2c6a2a60a75feb2eb1b3c0e 被 cn_password 规则拦为 skipped，除非显式要求入库才另议脱敏改写，当前不动。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "项目",
  "name": "multi_repo_pipeline",
  "source_extraction_id": "a8d09afed30c41249921fc443d14b6f1",
  "version": 1,
  "memory_type": "entities"
}
-->