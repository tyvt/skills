# definição da chave de deduplicação（记录）
Em 2026-12-10, a revisão definiu que decisões devem ser deduplicadas pela normalização semântica de `topic+conclusion` via `ov search`; hashes de função devem apenas anotar padrões de código repetidos e não servir como chave de fusão.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: <path>D:\plan\skills\session-96956cc5-1e10-46cd-bfef-7a76b20aadd6.md</path>
<type>file</type>
<content>
20: - F4 已有抽检闭环 `memory_audit.py`（select→核对→apply→stats）+ VALID/INVALID 二态 + 24h 冷却。来源：AGENTS.md「记忆时效性验证与优化」节；记忆 `记忆审计写回与去重.md`。
21: - F5 决策去重键应为「主题+结论」语义归一；AST 函数哈希仅适合标注代码重复，不能作为决策合并键。来源：本轮评审结论。
22: - 已确认（人工确认轮）：管道落点＝当前 skills 仓库 `D:\repository\skills`；托管平台＝多平台混合，需抽象统一事件格式；目标仓库清单由 `config.yaml` 提供（Phase0 试点时补齐 1 个仓库即可启动）。
23:
24: ## 三、实施方案
25: | 步骤 | 落点 | 改动 | 验证 |
26: |---|---|---|---|
27: | 1 Phase0 试点 | `<PIPELINE_ROOT>/config.yaml` + `write_memory.py` | 建仓库清单/平台/中英关键词表；用 `write` 写 1 条带 frontmatter 决策记忆；接脱敏层与抽检 | 该条可被 `search` 检索到且 frontmatter 合规 |
28: | 2 Phase1 资源管道 | `<PIPELINE_ROOT>/import_repos.py` | 批量 `add_resource`，定义 `to` 精确 URI 与内容更新策略（全量重导 vs 增量） | 随机抽 1 仓库代码可检索 |
29: | 3 Phase2 一次性提取 | `<PIPELINE_ROOT>/extract_decisions.py` | `git log` + PR/issue 正文抓取；中英关键词召回→LLM 提炼带 `source_repo/commit_sha` 决策记忆；`search` 语义查重；函数哈希仅标注重复模式；单仓试点调规则后批量 | 抽检 20 条 VALID 率达标 |
30: | 4 Phase3 增量管道 | `<PIPELINE_ROOT>/webhook.py` | 平台级 webhook 为主；`commit_sha` 幂等键；`decision_id` 版本链（`supersedes`）；短窗 debounce 合并；增量走确定性 `write` 不触发会话抽取 | 重复投递不产生新记忆 |
31:
32: ## 四、验证计划
33: - 单测：管道脚本 selftest（幂等、去重、脱敏三项）。
34: - 抽检：`memory_audit.py` select→逐条代码证据核对→apply→stats。
35: - 验收口径：试点仓库资源可检索；写入记忆可被语义召回；抽检 VALID 率达标；重复投递零新增。
36: - 未执行项如实标注；本计划仅为管道建设，不改现有记忆正文语义、不自动 commit git。

(End of file - total 36 lines)
</content>

<!-- MEMORY_FIELDS
{
  "event_name": "definição da chave de deduplicação",
  "goal": "definir deduplicação",
  "summary": "Em 2026-12-10, a revisão definiu que decisões devem ser deduplicadas pela normalização semântica de `topic+conclusion` via `ov search`; hashes de função devem apenas anotar padrões de código repetidos e não servir como chave de fusão.",
  "ranges": "73-85",
  "source_extraction_id": "36d67574f727438a922beac88cf9f2b4",
  "version": 1,
  "memory_type": "events"
}
-->