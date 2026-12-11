# bug_root_cause消费层与小批提取 hop50 交接
这是 github.com-tyvt-skills 的 bug_root_cause 消费层与小批提取链路在 hop50 的队列、glob、extract 执行失败与 changed_files_ab 结果记录。

## 交接元信息
- chain_id=bug_root_cause消费层与小批提取；hop49 接续、hop=50 执行，新会话按 hop=51 接续；busy 禁止假定 extract 写入成功。
- 完成判定：7 条写入 + glob≥20 + find 改善（verify_failed=0；changed_files_ab）。
- hop49 交接证据：ContentWrite pending 8802、Reindex in progress 1、TOTAL pending 8824；glob=17；extract 未执行（队列 busy + reindex 占用）。

## 队列与 glob
- hop50 `ov observer queue` (healthy)：Embedding 28→25/2、Semantic 0/3、AddResource 0/2、ContentWrite 8794→8788 pending/8（processed 609→615，total 9411）、SessionCommit 0/1→0/0（processed 7456→7457，requeued 7349）、Semantic-Nodes 2640→2638/8（processed 460→462）；errors 0。
- TOTAL pending 8822→8813，in progress 16→17，processed 10744→10770。
- MCP glob `bug_root_cause` 达 23 个 `.md`（≥20，首次达标），覆盖 `-/`、`-2-0/`、`-G/`、`-V3/`、`estate-manage/` 子树及 `删除_ID_不匹配.md`。

## 执行与结果
- hop50 `ov reindex viking://user/default/memories/entities/bug_root_cause` 仍返回 `[CONFLICT] already has a reindex in progress`（exit code 1）。
- 执行 `extract_decisions.py --cat bug_root_cause --limit 7 --wait`（后台 pwsh-e8acc7589dfc4f0a，LOG=%TEMP%\extract-hop50-20261210-200801.log）：各仓库 written=0 skipped=0，首条 URI `-H5-c27be0a2` 重试 3 次后仍报 OpenViking API Error 并抛 RuntimeError，status completed exit code 0。
- `changed_files_ab.py` 结果：improved=0、worse=0、same=1、anchor_not_in_pool=3；delete-id 锚点 base#1/rerank#1，data-property/zs-table/decision-range 未进入 pool=12；rerank sort_key=baseline_rank-4*path_bonus，ov find 不支持 frontmatter。

## 待办与排程
- 7 条写入未确认、verify_failed 未达标、find 改善未实现；待 reindex 解锁后重跑 extract、子树 reindex、changed_files_ab 与 find/rerank。
- 新会话先读 §2/§4、回报目标与待办；仍 busy 则加载 session-handoff 并 ≤30 秒排 hop51。
- 文件锚点：`scripts/memory-pipeline/extract_decisions.py`、`changed_files_ab.py`；`ov.exe=C:\Program Files\Python310\Scripts\ov.exe`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "brc_handoff_hop50",
  "source_extraction_id": "61f2539755a648678263ecb31a288e3e",
  "version": 1,
  "memory_type": "entities"
}
-->