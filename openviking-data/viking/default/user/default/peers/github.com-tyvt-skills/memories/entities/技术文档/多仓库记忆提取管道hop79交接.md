# 多仓库记忆提取管道 hop79 交接
github.com-tyvt-skills 的多仓库记忆提取管道链于 2026-12-11 14:30（管线本地 22:30）第79跳判活：链路健康但持续等待写入未收敛、writer 仍在写；召回抽查因裸名 scope 失败后定位正确 viking:// scope 并排程 hop80。

## 判活与目标
- 22:29：PID 26068、36516（pwsh）与 25360（python）存活，writer cmd=`extract_decisions.py --cat bug_fix,bug_root_cause,config,deploy_env --wait --limit 25`，仅1个主写进程。
- loop lastHeartbeat=2026-12-11 22:29:24、status=phase1-wait-prior、nextPid=null、counts=2779；guard lastHeartbeat=2026-12-11 22:29:07、status=next-running、nextPid=25360。
- `extract_state.json` mtime=2026-12-11 22:26:03、size=321132；实际在 `C:\Users\Administrator\AppData\Local\Temp\`，初查 pipeline 根下 missing。
- 用户原话「直接开始分仓库批量跑」：每批20–30条正常 write、不加 ov wait=true（脚本 `--wait` 是写入开关）；每批后 `agent_recall_rerank.py` 抽查1–2条 find -o json；召不回先查 write 路径再查 scope。
- 验收=逐仓决策记忆全量提取+抽查召回通过+消费层不退化；`recall_diagnose` 每3–5批；链路未收敛（written≠0），本跳不并发第二写进程、未改仓库代码、未提交。

## 抽查失败与定位
- 查询 `"bug_fix 乱码"`、`"决策 bug_fix"`、`"zhi2-web-admin bug fix"` 均 find_count=0、grep_expand_count=0、uris_top=[]。
- 根因是 scope 传成裸名 `zhi2-web-admin`，ov 报 INVALID_URI（URI 必须以 `viking://` 开头）；按流程先查 write 路径再查 scope，非索引问题。
- `memory_rerank_lib.py`：NARROW_SCOPE=`viking://user/default/memories/entities/bug_root_cause/`、WIDE_SCOPE=`viking://user/default/memories/entities/`；`agent_recall_rerank.py` 默认 narrow，`--wide` 切 entities scope。
- 正确默认 scope 下 `agent_recall_rerank.py --grep-expand --json "zhi2-web-admin bug_fix"` → find_count=14、grep_expand=8；勿用 `-u zhi2-web-admin`。
- 过程噪音：P0-2 要求先派 dsh-explore 只读子代理、主控只收≤30行带 offset/limit 局部读；agent-guard 拒绝扫 `D:\repository\skills` 和未指定/工作区根 grep；pwsh ParserError（`Unexpected token '}'`）；一次未加引号的参数拆开致 unrecognized arguments。

## 接续与排程
- 已排 hop80：DTSTART;TZID=Asia/Shanghai:20261211T223022、target=new；done_sha 列表继续累积（本会话回报被截断）。
- `recall_diagnose` 较 hop67 诊断后再写满3–5批时补跑（4锚点 OK_NARROW 口径）；已补跑于 hop60/62/65/67。
- 红线：不据 counts 单字段持平判卡死，严禁并发第二个写进程。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "多仓库记忆提取管道hop79交接",
  "source_extraction_id": "1634821a7a2b415bb4bf06e7d143e021",
  "peer_id": "github.com-tyvt-skills",
  "version": 3,
  "memory_type": "entities"
}
-->