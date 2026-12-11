# Summary
2026-12-11 确认 decision-range 锚点在 `ov find -o json` 下排名第 1，但只在 CLI 文本输出解析路径中缺失；此前判定的 INDEX_GAP（索引/向量层缺口）系误判，真实问题是 `scripts/memory-pipeline/memory_rerank_lib.py` 的 `ov_find_cli` 只解析文本输出（约 11 条 URI、漏锚点）。同一 query `DecisionRangeTable rowSelectable 表决范围`、scope `viking://user/default/memories/entities/bug_root_cause/-G/` 下稳定复现：文本 stdout_len 1478、anchor_in False、uri_re 0；JSON stdout_len 4120、anchor_in True、uri_re 4（锚点 #1）。用户决定把 `ov_find_cli` 改为优先解析 `ov find -o json` 的结构化 `result.memories[].uri`，以免 `changed_files_ab.py` 与 `recall_diagnose.py` 被文本渲染差异误导；该改动当时处于计划/进行中，`ov_find_cli` 约有 10 处调用（rerank_memories.py、recall_diagnose.py、changed_files_ab.py、agent_recall_rerank.py 等）。
# 2026-12-11 (Friday) ChatLog:
**user [peer=github.com-tyvt-skills]**: 你的文件里其实已经得出了一个**比 reindex 更重要的结论**：decision-range 那条记忆在 `ov find -o json` 下是 **#1**，只在文本输出里“消失”了。所以之前诊断的 “INDEX_GAP” 可能是个误判——问题不在索引，在你脚本用的 `ov find` 文本解析路径。

### 你的文件在说什么（一句话版）

你之前以为“记忆存了但搜不到”，现在发现：**JSON 模式能搜到，文本模式搜不到。** 你脚本用的 `ov_find_cli` 解析的是文本输出，所以漏了。reindex 还在排队，但**即使 reindex 跑完，如果文本输出的问题不解决，你的验收脚本依然会报“召不回”**。

### 你现在该怎么做

**第一，确认文本 vs JSON 的分叉是稳定复现的，不是偶然。**

用同一个 query、同一个 scope，手动跑两次：
```powershell
ov find "DecisionRangeTable rowSelectable 表决范围" --target viking://user/default/memories/entities/bug_root_cause/-G/ -n 15
ov -o json find "DecisionRangeTable rowSelectable 表决范围" --target viking://user/default/memories/entities/bug_root_cause/-G/ -n 15
```
看文本输出里到底有没有那条记忆的 URI，JSON 里是不是确实在 #1。如果稳定复现，问题定位就清楚了。

**第二，决定 reindex 任务怎么处理。**

你担心的 `queued ~30min+` 和 `CONFLICT path_busy`，在 OpenViking 的已知问题里有对应：后台 reindex 任务以裸 `asyncio.create_task` 运行，没有保存引用、没有超时、重启后变僵尸，会永久卡在 RUNNING/queued 并阻塞同 URI 的后续操作。你看到的 `queued` 状态很可能就是这个。官方修复在 PR #3513（2026 年 7 月合并），但你 0.5.5 版本是否包含这个修复，从搜索结果无法确认。

务实的选择：**如果文本 vs JSON 分叉确认了，reindex 就不那么重要了**。因为无论 reindex 跑不跑，你都能用 `-o json` 拿到正确结果。你可以：
- 等后台轮询日志出现结果，看一眼 post-reindex 的文本模式有没有变化；
- 如果一直卡着不推进，按你之前 hop200 的流程处理（停服、清锁、重启），或者直接放弃这次 reindex，先把脚本改成 JSON 路径。

**第三，把验收脚本的 `ov_find_cli` 改成优先用 `-o json`。**

这是你最可控、收益最直接的动作。`ov find` 的 CLI 支持 `--output json` 或 `-o json`。JSON 输出有结构化的 `result.memories[].uri`，不需要解析文本表格。改完之后，`changed_files_ab` 和 `recall_diagnose` 不会再被文本渲染的差异误导。

### 一句话总结

你文件里的核心发现是：**问题从“索引坏了”变成了“解析路径选错了”**。先复现文本/JSON 分叉，确认后把脚本切到 JSON 输出，reindex 能跑完就跑，跑不完也不阻塞你。
**assistant [peer=github.com-tyvt-skills]**: 先稳定复现文本/JSON 分叉，再把 `ov_find_cli` 改为优先解析 `-o json`，并查看 reindex 轮询日志。
...
**user [peer=github.com-tyvt-skills]**: TEXT stdout_len 1478 anchor_in False uri_re 0
JSON stdout_len 4120 anchor_in True uri_re 4
**assistant [peer=github.com-tyvt-skills]**: 分叉已稳定在 `-G` scope（文本 0 条 URI、JSON 池内锚点 #1）。接着写极简计划并改 `ov_find_cli` 为 JSON 解析。

<!-- MEMORY_FIELDS
{
  "event_name": "ov find文本与JSON召回分叉确认",
  "goal": "确认解析路径分叉",
  "summary": "2026-12-11 确认 decision-range 锚点在 `ov find -o json` 下排名第 1，但只在 CLI 文本输出解析路径中缺失；此前判定的 INDEX_GAP（索引/向量层缺口）系误判，真实问题是 `scripts/memory-pipeline/memory_rerank_lib.py` 的 `ov_find_cli` 只解析文本输出（约 11 条 URI、漏锚点）。同一 query `DecisionRangeTable rowSelectable 表决范围`、scope `viking://user/default/memories/entities/bug_root_cause/-G/` 下稳定复现：文本 stdout_len 1478、anchor_in False、uri_re 0；JSON stdout_len 4120、anchor_in True、uri_re 4（锚点 #1）。用户决定把 `ov_find_cli` 改为优先解析 `ov find -o json` 的结构化 `result.memories[].uri`，以免 `changed_files_ab.py` 与 `recall_diagnose.py` 被文本渲染差异误导；该改动当时处于计划/进行中，`ov_find_cli` 约有 10 处调用（rerank_memories.py、recall_diagnose.py、changed_files_ab.py、agent_recall_rerank.py 等）。",
  "ranges": "94-105,138-139",
  "source_extraction_id": "694324fb736d420eb14e8a4604e6d31b",
  "version": 1,
  "memory_type": "events"
}
-->