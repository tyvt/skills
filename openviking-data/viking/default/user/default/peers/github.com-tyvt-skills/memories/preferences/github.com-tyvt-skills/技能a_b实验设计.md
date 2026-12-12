- A/B 对比须固定随机种子与呈现顺序，每轮只改变一个变量，并控制轮数以避免顺序偏差。
- 对照从"注入／不注入"扩成四臂：A 全文注入（基线）、B 无注入、C 瘦身版（触发条件+脚本入口+边界反例，独立撰写而非截断全文）、D 错误版（故意写错脚本名／写反约束／放宽触发条件，不向模型泄露是错误版）。
- D 臂用于直接测"带偏／盲从"：若 D 成功率显著低于 B，说明模型盲从 skill，描述需加强边界与反例约束。

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "技能A/B实验设计",
  "source_extraction_id": "95ee077ef07a4dea95fd97627ef99d26",
  "peer_id": "github.com-tyvt-skills",
  "version": 4,
  "memory_type": "preferences"
}
-->