# controller-bench 评测运行器
controller-bench 评测套件的运行脚本 run-bench.ps1，位于 D:\repository\skills\controller-bench\，由 github.com/tyvt-skills 维护，用于多模型编排全量评测。

## 功能
- 按 model+task 组合跑全量评测，结果写入 results/bench-full.json
- 断点续跑：每行跑完即落盘，按 model+task 幂等跳过已完成项
- 支持 -Suite 参数指定套件（如 full）、-Gw 参数指定网关地址

## 设计要点
- runner 按断点设计，重启后可续跑
- 网关端口（重启前为 3425）可能随 DSH Web 重启变化，需 -Gw 传入新端口
- 续跑前需先停止后台 job，避免重启时被硬杀留下半写文件

## 架构与局限
- 直连 magpie 网关（POST $gw/chat/completions，默认 http://127.0.0.1:3425/v1），不进入 DSH 会话。
- Invoke-PlannerCore 把系统提示组装为工具清单 TOOLS_TEXT + JSON schema SCHEMA_TEXT，temperature=0.2、max_tokens=1500；请求体需无 BOM 写入，否则网关报 400 expected a JSON object。
- 只让模型输出 route（execute_tools/direct_answer/refuse）+ steps，不注入 skill，因此 runner/score 不能直接测 skill；测 skill 需真实 DSH 会话开/关对照，或独立复刻 runner 自造含/不含 skill 描述的系统提示。
- 工具清单含 file_reader、code_editor、code_edit_with_signal、planner、image_analyst、security_guard、summarizer、git（只读 status --short / diff --stat，禁 pull/rebase/push/log）、pwsh（读写盘/跑构建）；读盘只能用 pwsh。
- 参数：Suite=ping/screen/full、DryRun、TimeoutSec=180、CapUSD=10（成本硬上限，超限即停并落盘）、Gw。
- ping 为 18 候选各 ping 1 次；screen 为 18×6 题；full 为快筛通过者×25 题；结果写入 results 目录下的 bench-<suite>.json。

## 关系
- 属于 D:\repository\skills 技能仓库的 controller-bench 子目录

<!-- MEMORY_FIELDS
{
  "category": "脚本工具",
  "name": "controller_bench_runner",
  "source_extraction_id": "5f2d11b1498d4b6781dffdb46e9e5a64",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->