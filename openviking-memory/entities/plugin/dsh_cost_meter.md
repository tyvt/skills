# 记录 dsh-cost-meter（实体记录）

---
audit_status: valid
last_checked: 2026-11-29T13:22:54+08:00
verdict_note: C-/Users/Administrator/.dsh/cost-meter/lib/index.js 实机含 perStepUncachedBudget、bareReasoningBudget、cacheReadTokens，阈值与规则一致。
---
# dsh-cost-meter
DSH 本地插件，在会话内按阈值注入实时成本提醒，把降本规则变成运行时行为。

## 阈值与公式（as of 2026-11-11）
- perStepUncachedBudget 10,000（原 15k，2026-11-10 降本审计下调）；bareReasoningBudget 1,500；perStepOutputBudget 3,000；累计等效三档 sessionEquivEarly/Mid/Budget = 150,000 / 1,000,000 / 8,000,000
- equivOf = cacheRead×0.1 + uncached + output×4，倍率待校准

## 规则（as of 2026-11-11）
- A：单步 reasoning>1500 且无 tool call，注入「停止推演，先调一次工具取事实」；连续第 2 个纯推理步（bareReasoningEscalate）升格为「下一步第一件事必须是工具调用」，对应审计 P0#1
- maxReasoningTokens 硬上限不可行：reasoningEffort 在 turn 开始固定，pre-step 只能 enter/reject，无法中途降档
- B：单步 output>3000（含 reasoning，不论有无 tool call），注入「上一步已超预算，下一步第一件事必须是工具调用，禁止并列 Option 1/2/3」；仅当本 turn 已触发 A 才加此句，否则只报 output 数字
- C（perStepLookup）：连续 2 步未命中 >10k，下一步必须是一条 SQL、窄读或模块内 grep
- closing-check：turn 结束有 git commit 但无 token-optimizer 记录，注入「收尾自查未做：本轮有提交，未见 token-optimizer 记录」（不写「必须跑」）

## 改动与部署
- 2026-11-14 B 批（本地提交 08c1cea7）：撤销 inspectSize 导出（B1）；大未命中时整读/整 grep/整 dump 走 tools.guard 白名单拦截（B2）
- 2026-11-10 A1 改 lib/index.js：三键全 0 且无 cacheReadTokens 时仅 absentSteps；新增 15 万/100 万累计档
- 2026-11-11 fired 改为按 turn 计数且仅对上一步生效，修复会话级只提醒一次导致 Step12 被吞；同日新增 perStepLookup 与 bareReasoningEscalate，selftest 全绿并同步安装副本，提交 db769807（仅提交未推送）
- 源码在 C:\Users\Administrator\.dsh\cost-meter\lib\index.js（亦 dsh/cost-meter/lib/index.js），profile 以 file:../../cost-meter 引用；node_modules\dsh-cost-meter 是安装结果（非链接），改源码勿改安装目录，需重启 Web 生效
- 与 token_optimizer 技能同源成本数据；零依赖 host 插件，扩展 dsh-context 成本可视化意图

<!-- MEMORY_FIELDS
{
  "category": "plugin",
  "name": "dsh_cost_meter",
  "source_extraction_id": "2e355ca30e9245848a45bcbd7d5e1a88",
  "version": 13,
  "memory_type": "entities"
}
-->