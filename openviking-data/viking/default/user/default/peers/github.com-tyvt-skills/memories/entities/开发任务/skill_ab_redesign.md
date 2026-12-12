# Skill A/B 评测重构（skill-ab-redesign）
这是 github.com-tyvt-skills 的 skill-ab-redesign 评测链任务，目标是用任务成败、行为轨迹与四臂对照替代文本命中式判据。

## 目标与完成判定
- 原始目标：判据改为任务成败（可 verify）+行为轨迹并禁用子串正则；A/B 改多版本对照；每 skill bespoke 场景、多种子、报 CI、四选一结论挂数据；报告诚实标注 harness 工具为确定性 mock 的受控对照并标注执行环境局限。
- 完成判定：5 skill pilot 的 REPORT-v2（四臂成功率 + CI + 每 skill 四选一结论挂数据）+ 仅本地提交，或用户明示叫停；终止只看第4节清空和第9节目标，不设最大跳数。
- 三项已确认不得推翻：env=最小 agentic harness（真连网关，tool_calls 可行）、scope=先跑5 skill pilot、commit=仅本地不推送。
- 不改在用 23 个 SKILL.md/junction/preset；改 SKILL.md 须单独确认，不重启 DSH。

## 判据与场景设计
- 判据红线：禁用 expected_skill_behavior 子串正则/outcome_check 单通用词；判据对象=产物/结构化值/轨迹（verify.py），json_type 期望值用 `want`，`type` 是判别式。
- 每卡挂可执行验收脚本校验文件/JSON/命令序列/结构化答案，返回 pass/fail + 证据，并对已知输出回归；verify 对象为产物文件/answer 结构化值/工具调用轨迹，而非自由文本。
- 四臂：A 全文 / B 空 / C 瘦身（触发+入口+边界独立写）/ D 错误版（脚本名错/约束反/触发过宽，每 skill 一类）。
- 5 skill：worktree-snapshot / session-handoff / deploy-env / agent-browser / concise-report；场景按各 skill 实际问题 bespoke 设计，非统一模板。
- 每 skill 四选一结论（保留全文/瘦身为 C/需修描述指出句/建议删除）须挂数据。

## 聚合与定稿命令
- 聚合命令：`cd D:\repository\skills\skill-ab-bench; pwsh score-v2.ps1 -Results results\ab-v2.json -Out results\ab-v2-score.json`；产格式错误和每 skill 每臂 n/pass/rate/ci95(Wilson)/avg_pt/avg_ms + a_minus_c_pt。
- rubric：`python verify/rubric_score.py` 读 `verify_rate_pilot`，A臂90行由 cursor/grok-4.7 打1–5分+理由，产 `results/rubric-v2.json`。
- 定稿 `REPORT-v2.md`：替换第26-27行第五节「未产出」及第1/3行标题状态，填四臂成功率+CI95、多余行为率、A−C token差、rubric分和四选一结论；判定参考 A≈C且高保留全文或瘦身为C，A≫C/B/D保留全文，A高但rubric误解约束需修描述，四臂低且rubric实建议删除；收尾清产物、停后台、仅本地 git commit 不推送。
- 坑：job_list 看不到跨会话进程，必须用 Win32_Process；后台 Python stdout 缓冲无中间输出不等于卡死；限流用 `-Pilot -Limit N` 但分批 dump 会覆盖，优先单进程；中文交接文档用 read offset/limit，勿整读或经 pwsh Get-Content。

## 已批准方案与产物
- 计划 `D:\plan\skills\session-5b962bbf-be0c-42f2-a4cf-3d5a9314ef43.md` 已批准，approved_sha256=6f6d9c3603cf6bddde85a0af3619d33561a5169ebe92a5872823bccdae91dd70。
- hop3 产物：cards-v2 为 5 skill×6卡=30，arms-v2 为四臂；verify.py selftest14/14、golden16/16；score_v2.py/harness_v2.py/rubric_score.py 通过；smoke2调用全链路跑通。
- 全量 pilot 由 hop4 启动；hop5/6/7 复核存活，hop8 于 2026-12-11 成本触顶交接 hop9，rubric 降级为 8 条有效行（仅 WS，avg=3.75），详见相关事件；当前状态见 `skill_ab_hop7` 及后续。
- 卡集/四臂/评分/harness/rubric 的详细完成情况以 2026-12-11 REPORT-v2.md 相关事件为准；计划/交接/审批/哈希锚点见「skill-ab-redesign 计划与交接」实体，脚本与产物见「skill-ab-bench 代码仓库」实体。

<!-- MEMORY_FIELDS
{
  "category": "开发任务",
  "name": "skill_ab_redesign",
  "source_extraction_id": "84dedd41323a44778d653715a77d925d",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_ids": [
    "41144d9c0ed543569d864bf26f2d4d3b",
    "600bfe19309d4bd5a266d744d9ffe749"
  ],
  "version": 6,
  "memory_type": "entities"
}
-->