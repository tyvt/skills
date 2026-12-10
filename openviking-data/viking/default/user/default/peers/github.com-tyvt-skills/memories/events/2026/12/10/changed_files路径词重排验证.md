# Summary
2026-12-10 完成 6 条带 changed_files 的 bug_root_cause 小样本 A/B：对比仅看标题与标题+changed_files 路径词重排，zs-table 表格底部空白案例排名从 #6 提升到 #2，其余锚点（RLockUtil、AppropriateTable 删除 ID、DecisionRangeTable、permission.js 登录）不变；结论是 changed_files 对标题/正文弱但路径词对得上的 case 有明显价值、但依赖消费层，ov find 无法自动消费该字段。产物 scripts/memory-pipeline/changed_files_ab.py 与 changed_files_ab_report.json 可复跑但未提交。
# 2026-12-10 (Thursday) ChatLog:
**assistant [peer=github.com-tyvt-skills]**: **结论：**在 `bug_root_cause` 小样本里，`changed_files` 对「标题/正文很弱、但路径词能对上」的 case 有明显价值（例如 zs-table **#6→#2**）；**不能指望只靠 `ov find` 自动吃到这个字段**（分类下新条目不进前 2 名、关键词检索不可用）。全量仍建议保留字段，优先用于 Agent 侧重排/二次过滤；**405 条 decision retrofit 应排在 bug_root_cause 全量验证之后，且仅补 ≤10 文件的条目。**

---

### 我做了什么（小规模 A/B）

1. **补样本**：在 4 类仓各写了少量 `bug_root_cause`（共 **6 条** 带 `changed_files`，verify_failed=0）。
2. **现实 `ov find`**：`entities/` 全库召回时，4 个锚点里 **3 个锚点根本不在 top12**；在 `bug_root_cause/` 子树下多数查询只返回 **2 条**（`.overview` + `删除_ID_不匹配`），**新写的 4 条语义检索几乎未露面** → 当前无法做「真实 find 排名」的严格 A/B。
3. **可控 A/B（6 条全集）**：用同一查询，对比「只看标题」vs「标题 + `changed_files` 路径词」的重排排名（模拟 CLI 不支持 frontmatter 过滤时的消费方式）。

| 查询（锚点） | 无 changed_files | 有 changed_files | 说明 |
|---|---:|---:|---|
| RLockUtil（data-property） | #1 | #1 | 标题已够 |
| AppropriateTable 删除 ID | #2 | #2 | 锚点正文富、无 `changed_files` |
| **zs-table 空白**（产品2.0） | **#6** | **#2** | **唯一明显抬升** |
| DecisionRangeTable | #1 | #1 | 标题已含组件名 |
| permission.js 登录（园区前端） | #1 | #1 | `changed_files` 多文件，路径词与查询仍对齐 |

产物：`scripts/memory-pipeline/changed_files_ab.py` + `changed_files_ab_report.json`（可复跑）；**未提交**（分析脚本，非管道主线）。

---

### 对「工具有没有让记忆变好」的判断

- **有价值，但场景窄、且依赖消费层**：对 **bug_root_cause**（少量修复文件）最强；`zs-table` 这类 **commit 标题泛、根因在具体组件路径** 时，`changed_files` 能明显拉开差距。
- **当前 OpenViking 检索链路的短板大于字段本身**：新写入的 `bug_root_cause` 在分类 `find` 里几乎都捞不到；`keywords` 搜索报 **不支持** → A/B 里「带/不带过滤」在 **CLI 层做不到**，只能事后按 frontmatter 重排或 Agent 读回再筛。
- **rename 解析**：仍值得保留（落库字段可信）；价值不在 rename 本身，而在 **路径可检索/可加权**。

---

### 接下来建议（按你给的优先级）

1. **先不要 405 decision retrofit**；先把 **bug_root_cause 全量（或先 30–50 条）提完**，并确认索引/概览是否更新（否则 find 测不出字段价值）。
2. **消费设计**（比继续堆提取更重要）：`find` 召回 N 条 → 读 frontmatter → 若查询含组件/类名则用 `changed_files` **重排或硬过滤**（脚本雏形已在 `changed_files_ab.py`）。
3. **若验证持续有效**：再开 retrofit，规则：**仅 `memory_type=bug_root_cause` 或 decision 且 `len(changed_files)≤10`**；大 decision 不补，避免噪音。
4. **你若要我再做一步**：写进 `session-<id>.md` 计划（纯分析/文档可不走 plan_review），或直接在管道旁加 `rerank_memories.py` 供 Agent 调用——你选一项即可。
**user [peer=github.com-tyvt-skills]**: 你的 A/B 结论是准确的，而且它暴露出的核心问题不在你的提取管道，而在 OpenViking 当前版本的检索链路。你接下来最该做的，不是继续堆提取量，也不是急着 retrofit，而是**先解决“新记忆检索不到”这个消费端瓶颈**，否则 `changed_files` 的价值永远无法在真实工作流中兑现。...

<!-- MEMORY_FIELDS
{
  "event_name": "changed_files路径词重排验证",
  "goal": "验证重排价值",
  "summary": "2026-12-10 完成 6 条带 changed_files 的 bug_root_cause 小样本 A/B：对比仅看标题与标题+changed_files 路径词重排，zs-table 表格底部空白案例排名从 #6 提升到 #2，其余锚点（RLockUtil、AppropriateTable 删除 ID、DecisionRangeTable、permission.js 登录）不变；结论是 changed_files 对标题/正文弱但路径词对得上的 case 有明显价值、但依赖消费层，ov find 无法自动消费该字段。产物 scripts/memory-pipeline/changed_files_ab.py 与 changed_files_ab_report.json 可复跑但未提交。",
  "ranges": "1-16",
  "source_extraction_id": "4c25876664e84aa69ad0027844493449",
  "version": 1,
  "memory_type": "events"
}
-->