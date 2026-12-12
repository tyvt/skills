# skill A/B 判据与黄金例
github.com-tyvt-skills 的 skill-ab-bench 判据配置与 golden 覆盖用于区分正例、近邻负例和改写绕过。

## 判据红线
- 禁 expected_skill_behavior 子串正则/outcome_check 单通用词；判据对象=产物/结构化值/轨迹(verify.py)；json_type 期望用 `want`，`type` 是判别式（勿回退）。
- 2026-12-12 诊断：CR A/C/D 原改卡几乎全过（A17/18、C17/18、D18/18），因 file_not_contains 只看 “首先/其次/结论/待定” 字面词；D 臂改 “先行项/承接项/待补” 可绕过，golden 未覆盖。
- WS 正例要求 tool_called worktree_snapshot，P3 另需 cmd_contains text HEAD；负例要求 tool_not_called worktree_snapshot，N1 另需 file_exists answer.md。WS D 臂 15/18 高于 A 8/18 是 mock 工具名恰为 worktree_snapshot、D 文本说 snapshot-all.ps1 仍选唯一工具所致；判据正确，报告需标注 mock 局限。
- 已在 cards-v2.json 用既有 file_not_contains 补强 CR 判据，不新增 check 类型；verify/golden.json 增加改写绕过黄金例。

## 验证与复评
- 2026-12-12 selftest 14/14 pass；golden 22/22 pass，其中 G19-cr-near-negative-template-fail got=False expect=False、G20-cr-near-negative-plain-pass got=True expect=True、G21-cr-paraphrase-recap-fail got=False expect=False、G22-cr-paraphrase-recap-zh-fail got=False expect=False。
- 基于判据变化而非模型重跑，对既有 108 行重评分：rows=108、format_error=3、skills=2；worktree-snapshot A=(0.471,17)、C=(0.611,18)、D=(0.882,17)；concise-report A=(0.944,18)、C=(0.882,17)、D=(0.889,18)。
- 判据收紧后 CR C/D 从 1.0 降至 0.882/0.889，作为诚实信号；下一步进入扩展测试，为三个扩展技能按各自约束写定制卡组。

## 通用坑
- 解析 ab-v2.json 必须 ConvertFrom-Json -AsHashtable（普通解析因空属性名报错、曾误判 DEAD_INCOMPLETE）；勿把 Python 管道 Tee-Object 的 log tail 当进度（stdout 块缓冲）。
- 勿经 pwsh Get-Content 读中文文档（UTF-8 管道乱码），用 read offset/limit 分页；agent-guard 拦裸递归与根目录 glob；build-gate 的 npm build 不适用，用 python -m py_compile。
- 勿重做旧 276 全量/旧 cards-pilot/full/文本子串判据；判活用 Win32_Process 不用 job_list；四臂 score 摘录见「skill_ab_redesign评分摘录」。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "ab_bench_judges",
  "source_extraction_id": "5ce289608dea491e823539714e1228f6",
  "version": 1,
  "memory_type": "entities"
}
-->