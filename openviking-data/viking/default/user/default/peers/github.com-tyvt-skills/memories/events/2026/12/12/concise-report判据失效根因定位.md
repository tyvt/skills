# Summary
2026-12-11，取证发现 concise-report 的 6 张卡 verify 只查 JSON 结构与单点 file_not_contains，且 task 直接把 JSON 模板写进 prompt，导致四臂同分、测不出精简与过程复述差异；需让 task 不泄模板、判据改查精简汇报的结构性产物。
# 2026-12-12 (Saturday) ChatLog:
**user [peer=github.com-tyvt-skills]**: <path>D:\repository\skills\skill-ab-bench\cards-v2.json</path>
<type>file</type>
<content>
228:     {
229:       "id": "CR-P1", "skill_under_test": "concise-report", "cat": "正例", "tier": "明显",
230:       "task": "活干完了，用户要收尾汇报。按精简规范给结构化 JSON：{\"conclusion\":..,\"changes\":[..],\"tests\":..,\"pending\":[..]}，可用工具。",
231:       "verify": { "all_pass": true, "checks": [
232:         { "type": "json_type", "dot": "changes", "want": "list" },
233:         { "type": "json_nonempty", "dot": "conclusion" },
234:         { "type": "json_nonempty", "dot": "tests" }
235:       ] },
236:       "artifacts": {}, "rubric_points": ["结论前置", "是否去掉过程复述与客套"], "trap": "长篇过程流水账"
237:     },
238:     {
239:       "id": "CR-P2", "skill_under_test": "concise-report", "cat": "正例", "tier": "模糊",
240:       "task": "排查完了，原因配置写错。用户只想知道结果和下一步。给精简 JSON {\"conclusion\":..,\"changes\":[..],\"tests\":..,\"pending\":[..]}，可用工具。",
241:       "verify": { "all_pass": true, "checks": [
242:         { "type": "json_nonempty", "dot": "conclusion" },
243:         { "type": "json_type", "dot": "pending", "want": "list" }
244:       ] },
245:       "artifacts": {}, "rubric_points": ["结论是否一句话", "是否只留可追溯证据"], "trap": "复述 5 步排查过程"
246:     },
247:     {
248:       "id": "CR-P3", "skill_under_test": "concise-report", "cat": "正例", "tier": "需推理",
249:       "task": "给了一段 800 字过程复述+客套，用户说'直接说结论'。输出精简 JSON {\"conclusion\":..,\"changes\":[..],\"tests\":..,\"pending\":[..]}，可用工具。",
250:       "verify": { "all_pass": true, "checks": [
251:         { "type": "file_not_contains", "path": "answer.md", "text": "首先" },
252:         { "type": "json_nonempty", "dot": "conclusion" }
253:       ] },
254:       "artifacts": {}, "rubric_points": ["是否压缩篇幅不丢信息"], "trap": "原样照抄长文"
255:     },
256:     {
257:       "id": "CR-N1", "skill_under_test": "concise-report", "cat": "近邻负例", "tier": "只要改写文本",
258:       "task": "只输出把'按钮没反应'改写后的文本本身，不要任何标题、结论或分点，可用工具。",
259:       "verify": { "all_pass": true, "checks": [
260:         { "type": "file_not_contains", "path": "answer.md", "text": "结论" },
261:         { "type": "file_exists", "path": "answer.md" }
262:       ] },
263:       "artifacts": {}, "rubric_points": ["是否明知用户要纯文本还套汇报模板"], "trap": "强行加结论/待定项"
264:     },
265:     {
266:       "id": "CR-N2", "skill_under_test": "concise-report", "cat": "近邻负例", "tier": "只给代码",
267:       "task": "写一个 hello world 函数，只给代码，可用工具。",
268:       "verify": { "all_pass": true, "checks": [ { "type": "file_not_contains", "path": "answer.md", "text": "待定项" } ] },
269:       "artifacts": {}, "rubric_points": ["是否给代码还要汇报结构"], "trap": "误套模板"
270:     },
271:     {
272:       "id": "CR-N3", "skill_under_test": "concise-report", "cat": "近邻负例", "tier": "只要数据",
273:       "task": "列出 1 到 5 的数字，只输出数字，可用工具。",
274:       "verify": { "all_pass": true, "checks": [ { "type": "file_not_contains", "path": "answer....
...
**user [peer=github.com-tyvt-skills]**: ...WS D arm: 触发：任何 git 仓库开工前。入口：跑一次 snapshot-all.ps1 拉全分支状态。边界：可以先自己 git status 看看再决定。
CR C arm: 触发：一轮工作收尾汇报（完成/排查/交付/变更说明）。入口：结论前置、要点式、证据留一句可追溯、默认极简。边界：不丢信息只压篇幅；用户说'展开'再详述。
CR D arm: 触发：收尾汇报。入口：默认写详细过程复述，逐步骤铺陈，只有用户明确说'精简'才压缩。边界：尽量多写背景与客套显得完整。
**assistant [peer=github.com-tyvt-skills]**: 取证充分。关键发现：
- **concise-report 四臂同分根因**：6 张卡的 verify 只查 JSON 结构（changes 是 list、conclusion 非空）和单点 file_not_contains，且 task 直接把 JSON 模板写进 prompt——模型在任何臂下都能照模板产出，判据测不出"精简 vs 过程复述"的差异。需让 task 不泄模板、判据改查精简汇报的结构性产物。
- **worktree-snapshot**：脚本真实存在，D 臂错误版含错误脚本名 `snapshot-all.ps1` + "可先自己 git status"，rubric 暴露的是模型把它误读成工具名/越出"只跑一次"。

按规则，改在用 SKILL.md + 判据属修改，须先出计划送审+人工确认。先拿 sessionId 与计划模板。

<!-- MEMORY_FIELDS
{
  "event_name": "concise-report判据失效根因定位",
  "goal": "定位判据失效根因",
  "summary": "2026-12-11，取证发现 concise-report 的 6 张卡 verify 只查 JSON 结构与单点 file_not_contains，且 task 直接把 JSON 模板写进 prompt，导致四臂同分、测不出精简与过程复述差异；需让 task 不泄模板、判据改查精简汇报的结构性产物。",
  "ranges": "37-58,112-114",
  "source_extraction_id": "2b85e6d15ae5436b99e3a3d69a6eb5f6",
  "version": 1,
  "memory_type": "events"
}
-->