- 带偏检测=对每张卡做 A 与 B 输出 diff，标记 A 组“新增但任务不需要”的行为，统计“多余行为率”。
- 描述准确性检测=另一 LLM 做 rubric 评分（1-5 分+理由，核对输出是否遵守 skill 意图／有无误解约束），并与任务成败脚本交叉验证；不要用同一模型既生成又评分。
- 触发边界检测=专门做“近邻负例”（看起来该用、实际不该用，如“帮我看看环境”但非部署场景）。
- 坑：别把“B 组全 0”当铁证（可能是卡没暗示该行为，须配“B 组明确被要求仍失败”的卡）；置信区间必须报，避免重演阈值拍脑袋；D 臂错误版须系统性覆盖脚本名写错／约束写反／触发过宽三类。
- 执行顺序：先修评分链路（outcome_check 改可执行验收脚本、删 expected_skill_behavior、加回归测试确认无新偏差）→重建卡集（每卡写任务描述、验收脚本、关键产物结构、可选 rubric 点）→四臂实验（每卡多种子 3-5 次，记录成败／产物／tool_call／token／时延）→分析产出→对“需修描述”的 skill 按 D 臂暴露的问题改 SKILL.md 后只跑该 skill 的 A/C/D 三臂验证。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "技能A/B评测检测与执行",
  "source_extraction_id": "4513bc5735094e8f8b68715c74e8ebbe",
  "version": 1,
  "memory_type": "preferences"
}
-->