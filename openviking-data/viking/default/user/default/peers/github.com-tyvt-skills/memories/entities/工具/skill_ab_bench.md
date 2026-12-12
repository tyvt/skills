# skill-ab-bench（技能 A/B 评测工具）
github.com-tyvt-skills 维护的离线对照评测在册 DSH skill 效果的脚本工具与基准目录，位于 D:\repository\skills\skill-ab-bench，隶属 tyvt_skills 仓库；不碰在用 junction/preset/SKILL.md、不重启 DSH，与 controller-bench 同属评测基准类目录。

## 判据与分组
- v2 判据由 verify.py 的 check 判定：产物文件、结构化答案值、工具调用轨迹；旧 v1 为纯文本关键字段命中、每格 3 次、不跑真实磁盘命令的方向性信号，已弃用。
- 正例检验“该触发时是否用核心方法”且不泄露答案，反例检验“不该触发时是否克制”和误触发。
- A/B 分组差异是 system 是否注入 SKILL.md 正文；对每个 skill 给出有用/没用/拖累/提升空间的数据化判定。
- 旧 v1 中 A 组 prompt token 远高于 B 组（WS-P1 319 vs 64、TF-P1 2576 vs 57）证明注入生效；实测在册 23 个 junction skill 均有本地 SKILL.md，30 是 2026-12-11 历史口径且含已下架 skill。
- 插件内置 6 个 skill（openviking-memory / rule-search / skills / ov-experience-memory / ov-memory-doctor / diagnose-windows-sandbox-acl）不在 junction、无本地 SKILL.md，本框架无法注入，报告单列。

## 目录与实验状态
- 目录含 run-ab.ps1、score-ab.ps1、gen-cards.ps1、cards-full.json（46 卡/23 skill，每 skill 1 正例+1 反例）、cards-pilot.json、REPORT-pilot.md、cards-v2.json、arms-v2.json、verify/ 与 results/ 下产物。
- 原 A/B 全量实验：46 卡、repeat=3、276 组合（A=注入 skill，B=不注入），结果写入 results/ab-full.json。
- 2026-12-12 基线回归通过：cards JSON 有效且 30 卡、py_compile OK、selftest 14/14、golden 16/16。
- 全量计划 D:/plan/skills/session-6a7f4c8b-cf8f-42cb-9ce7-43b00e05ec23-full.md 已 approved，approved_sha256=fe79f32b3eed8415605a7f8a0c614cf14cec4d925a996d22db32682e5f08869c。
- REPORT-v2.md 已定稿为全量结果报告（5 skill × 360 调用，含四臂成功率+Wilson CI+token 差表、逐 skill 四选一结论与第七节 rubric 补分状态），共 60 行、7 节（执行环境定位／判据链路／卡集与四臂／Harness 与 Rubric／四臂结果与每 skill 结论／已知局限／rubric 补分状态）。
- 2026-12-12 扩展卡组已建：cards-v2.json 增至 48 卡（8 skill × 6），在 5 skill pilot 外新增 session-handoff、deploy-env、agent-browser 各 6 张 bespoke 卡共 18 张；arms-v2.json 覆盖 8 skill、4 臂。
- 2026-12-12 扩展 pilot 启动：18 卡 × 4 臂 × 3 seed = 216 组合，后台任务 pwsh-7fcc025583c54bcb，日志 results/pilot-expand.log，预计约 20 分钟。


<!-- MEMORY_FIELDS
{
  "category": "工具",
  "name": "skill_ab_bench",
  "source_extraction_id": "621e36d7dcf84e189534a900efd5174f",
  "peer_id": "github.com-tyvt-skills",
  "version": 13,
  "memory_type": "entities"
}
-->