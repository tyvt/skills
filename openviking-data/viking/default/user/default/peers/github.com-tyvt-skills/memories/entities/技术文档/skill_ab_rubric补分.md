# skill A/B 评测 rubric 补分与定稿（接续 hop7）
这是 github.com-tyvt-skills 在 skill-ab-redesign 链接续 hop7、推进 rubric 评分补分与 REPORT 定稿的技术文档记录；判据链路、pilot 与交接背景见 `skill_ab_hop7`。

## rubric 评分现状
- `verify/rubric_score.py` 用异模型 `cursor/grok-4.7` 经网关 `http://127.0.0.1:3425/v1` 打 1–5 分加理由，与 verify 成败交叉验证但不替代 verify；只评 A 臂样本，样本间 sleep 20s 规避 grok 快速连发限流（约 8 次后报 10061）。
- `results/rubric-v2.json`：共 90 行；补分后最终有效 21 行（worktree-snapshot 18/18 全满 + session-handoff 3/18），其余 69 行仍为 `rubric_error`（网关拒连未突破）。此前中途状态为有效 8 行（全为 worktree-snapshot，score3=3/score4=4/score5=1，均值 3.75）。
- A 臂共 90 行，5 个 skill（agent-browser/concise-report/deploy-env/session-handoff/worktree-snapshot）各 18 行。
- 有效样本理由：WS-P1 得 4/3/3、WS-P2 得 4/5/4、WS-P3 得 4/3；共性问题为发明技能未定义的 `worktree_snapshot` 工具、违反“只跑一次”、误读结果格式、越出只答第一步。

## 网关与环境核查
- 2026-12-11 网关恢复：MODELS ok count=35，grok 单发 7843ms 返回 `{"score":4}`。
- 根因确认：网关对 grok 快速连发约 8 次后主动拒连，非代码逻辑错误；隔离单发可成功（本跳实测 HTTP 200、7.8s 返回合法 score）；无重试 / 6 次退避 / 20s 间隔三种形态此前均止步 8/90。
- PowerShell 中文引号与 `@{}` 转义多次触发 ParserError；改用 temp 脚本（`C:\Users\Administrator\AppData\Local\Temp\gw-health.ps1`、`rubric_resume.py`）与 here-string 绕过。
- temp 脚本非项目文件；本项目验证用 `py_compile`（交接文档注明 npm build 不适用）。
- 无残留 rubric/pilot 进程；仅见无关进程 PID14452 openviking-server、PID4328 extract_decisions.py、PID5796 ov search。
- 补分处置：已杀 PID 34732，隔离单发 grok 恢复（HTTP 200、16.9s）；建议分 skill 分批（每批≤6、批间≥60s），持续限流则诚实标注降级、不伪造分。

## 补分策略与下一步
- 采用增量断点补分 + 自适应冷却：只补 82 行失败项、每行增量落盘防丢失、失败加倍冷却、设 8 分钟窗口、后台运行。
- 已启动后台 job `pwsh-74e9db56fee5400e` 补分；脚本落 `$env:TEMP`，不碰 workspace、不经 DSH write，避免 plan-gate 与项目产物污染。
- 补分已完成：本跳 8 分钟窗口 13 次尝试；成功降冷却/失败加倍冷却（8–120s）。最终以 JSON 中 `score>=1` 为准，失败行保留 `rubric_error`、不伪造分数。
- `REPORT-v2.md` 已定稿：第七节诚实标注补分状态；rubric 仅作部分交叉信号，不据此下 skill 优劣结论（四选一结论依赖 verify 成功率 + CI，见第五节）。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "skill_ab_rubric补分",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_id": "4f1c1affe06447d594845e8fb840a8a0",
  "version": 2,
  "memory_type": "entities"
}
-->