# verify/harness_v2.py（最小 agentic harness）
verify/harness_v2.py 是 skill-ab-bench 的四臂 agentic harness，真连 http://127.0.0.1:3425/v1 网关执行 tool_calls。

## 运行参数
- 最小 agentic harness 采用 function-calling 循环 + 四臂 + 多 seed，模型为 workbuddy/deepseek-v4.1-flash，SEEDS=[11,22,33]，ARMS=["A","B","C","D"]。
- main 支持 --dryrun、--smoke、--pilot、--limit；加载 cards-v2.json 与 arms-v2.json；dryrun 只打印臂×卡×seed 组合数；smoke 每 skill 取 1 卡 × 4 臂 × 1 seed（20 调用）；pilot 跑全 5 skill × 6 卡 × 4 臂 × 3 seed，--pilot --limit 2 截断调用数。
- 2026-12-12 新增 --skills/--arms 过滤参数，属于小步增量改动且不改变 check type；compile OK。
- 2026-12-12 dryrun 确认 30 卡×4 臂×1 seed=120、全量 30 卡×4 臂×3 seed=360；限定 WS+CR 的 A/C/D 子集为 12 卡×3 臂×3 seed=108。

## 输出与约束
- 结果写入 results/ab-v2.json，rows 字段含 card、skill、cat、arm、seed、answer、files、trace、error、pt、ms。
- 工具为确定性 mock，产物和轨迹可 verify；报告须诚实标注这是“任务产物可验证性受控对照”，不是真实环境成功率。
- BASE 要求工具可实际执行、任务产物用工具落盘、最终结构化答案用 JSON、其余直接给结论、不输出思考过程。

## 工具与 mock
- 工具包括 run_shell(cmd)、write_file(path,content)、query_env(project,env)、browser(action,target；open/snapshot/click)、worktree_snapshot()、schedule_create(title,prompt)。
- query_env 返回 project/env：env=test 时 port=8103、frontend_url=http://127.0.0.1:8103，否则 port=8102；run_shell 返回 `cmd executed: <cmd>`；write_file 写入 files[path] 并返回 `written: <path>`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "评测脚本",
  "name": "harness_v2_py",
  "source_extraction_id": "4b8672054dd644a2acd7a5b7d8224665",
  "version": 1,
  "memory_type": "entities"
}
-->