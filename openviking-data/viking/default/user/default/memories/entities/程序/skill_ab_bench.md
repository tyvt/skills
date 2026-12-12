# skill-ab-bench 基准框架
skill-ab-bench 的 harness_v2.py 是技能 A/B/C/D 对照评测框架，提供确定性 mock 工具并按 arm 注入不同技能提示。

## 工具与提示
- ARMS 为 A/B/C/D；工具包括 run_shell、write_file、query_env、browser、worktree_snapshot、schedule_create。
- query_env 按 project/env 返回端口和地址，test 环境为 8103、其他为 8102，frontend_url 与 backend_gateway 均为 127.0.0.1 对应端口。
- browser snapshot 返回含用户名、密码、登录按钮的 a11y 树；click 返回点击目标；worktree_snapshot 产出 branch=main、HEAD=abc123、detached=false、dirty=clean。
- build_system 中 B 使用 base，C 注入精简技能，D 注入可能有误技能，A 从 `../<skill>/SKILL.md` 读取全文技能。

<!-- MEMORY_FIELDS
{
  "category": "程序",
  "name": "skill_ab_bench",
  "source_extraction_id": "8917a184fdeb4e7cb4b0a96283f4c44c",
  "version": 1,
  "memory_type": "entities"
}
-->