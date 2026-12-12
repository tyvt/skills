# cards-v2.json（技能 A/B v2 卡集）
cards-v2.json 位于 D:\repository\skills\skill-ab-bench，是 v2 实验的自定义卡集。

## 卡集构成
- 2026-12-11 新建 cards-v2.json：30 卡，5 个 skill 各 6 张（agent-browser、concise-report、deploy-env、session-handoff、worktree-snapshot），check type 均有效。
- 2026-12-12 基线检查确认 cards JSON 有效、卡数为 30。

## 近邻负例
- concise-report 的近邻负例卡 CR-N1/CR-N2/CR-N3 tier 分别为只改写文本／只给代码／只要数据，用于测试“误套模板”陷阱。
- CR-N1 要求仅输出把“按钮没反应”改写后的文本，不要标题/结论/分点；CR-N2 要求只给 hello world 函数代码；CR-N3 要求只列 1-5 数字。
- verify 检查 answer.md 分别不含“结论”“待定项”“测试情况”，CR-N1 还要求 answer.md 存在。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "评测数据",
  "name": "cards_v2_json",
  "source_extraction_id": "4b8672054dd644a2acd7a5b7d8224665",
  "version": 1,
  "memory_type": "entities"
}
-->