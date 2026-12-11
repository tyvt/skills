# bug_root_cause消费层与小批提取 hop150 交接
这是 github.com-tyvt-skills 在 2026-12-10 的 bug_root_cause 消费层与小批提取链路第 150 跳交接；读取 hop149 后回报目标与待办，观测队列仍忙，未执行 extract，并准备排定 hop151。

## 交接元信息
- chain_id=bug_root_cause消费层与小批提取；hop=150；接续 hop149；不设 maxHops。
- 原始目标为 20–30 条 bug_root_cause 小批；完成判定为 7 条写入 + glob≥20 + find 改善（verify_failed=0；changed_files_ab improved>0）。
- 已加载 session-handoff 技能并准备排定 hop151；时间痕迹为 `20261210T225129`，交接文件时间痕迹为 `20261210-225114`。

## 队列与 glob
- 本次会话 `ov status`：Status=Connected (Healthy)、Pending=8028、In progress=16、Errors=0；Server=http://127.0.0.1:1933。
- `ov observer queue`：Embedding 18/2/processed 4737/total 4757；Semantic 0/3；AddResource 0/2；Reindex 0/1；ContentWrite 8010/8/processed 1393/total 9411；SessionCommit 0/0/processed 7491/requeued 7349；Semantic-Nodes 2370/8/processed 730/total 3108；TOTAL 8028/16/processed 13621/requeued 7349/total 21665。
- MCP glob `viking://user/default/memories/entities/bug_root_cause/` 找到 18 个 `.md` 文件，覆盖 `-/`、`-2-0/`、`-G/`、`-V3/`、`estate-manage/` 子树及 `删除_ID_不匹配.md`。
- hop149 文档曾记录 glob=23 个节点（17 个 `.md` + 6 个目录条目）；本次文件数 18 低于完成判定中的 glob≥20。

## 执行结果与待办
- 因 Reindex in_progress=1 且 ContentWrite pending≈8010，判定队列仍忙，未执行 `extract_decisions.py`、`ov reindex` 或 `changed_files_ab.py`。
- 验证状态：written=0（本链累计仍未达 7）；improved 未测；verify_failed 未达标；build 未执行（本跳仅观测与交接，无源码改动）。
- 待 ContentWrite 显著下降且 Reindex in_progress=0 后，运行 `extract_decisions.py --wait --limit 7 --cat bug_root_cause`，再做子树 reindex 与 `changed_files_ab.py`。
- 新会话第一步：读交接并回报 §2 原始目标与 §4 未完成；仍 busy 则继续写下一跳交接并按 ≤30 秒排程。

## 约束与锚点
- 先 observer/`ov status` 再 extract；队列忙或 Reindex_in_progress>0 禁止 extract。
- entities bug_root_cause 用 MCP glob/read，勿当本地路径 shell 直读；勿重跑 141 全量或 405 retrofit。
- 探索应先派 dsh-explore 只读子代理；文件锚点：`scripts/memory-pipeline/extract_decisions.py:223-241、:356-360`、`scripts/memory-pipeline/changed_files_ab.py`；工作区 `D:\repository\skills`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "brc_handoff_hop150",
  "source_extraction_id": "ad6d9df2d56b470da9dd01f098d21474",
  "version": 1,
  "memory_type": "entities"
}
-->