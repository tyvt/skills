- 判据改为「任务成败 + 行为轨迹」：弃用 `outcome_check` / `expected_skill_behavior` 子串命中（旧判据只测"模型是否复述 SKILL.md 里的词"，无法回答 skill 是否实际帮助）。
- 每卡挂可执行验收脚本校验模型产物（文件/JSON/命令序列/结构化答案）返回 pass/fail + 证据，并对已知输出做回归测试防止新偏差。
- verify 判据对象是产物、结构化值或轨迹，不是回答自由文本，勿退回文本子串。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "技能A/B判据与验收",
  "source_extraction_id": "95ee077ef07a4dea95fd97627ef99d26",
  "version": 1,
  "memory_type": "preferences"
}
-->