# HANDOFF-CHAIN bug_root_cause消费层与小批提取 hop15 交接文档
这是 bug_root_cause 消费层与小批提取任务的九节链式交接文档第 15 跳，当前处于阈值触发的 schedule 接续状态，验收尚未达成。

## 链元数据
- 路径为 D:/plan/skills/HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop15-20261210-1841.md，chain_id=bug_root_cause消费层与小批提取，hop=15。
- 完成判定为 7 条 bug_root_cause 写入、MCP glob 子树节点数 ≥20、find vs rerank 重跑且 find 改善。
- 工作区为 D:/repository/skills；文件锚点为 scripts/memory-pipeline/extract_decisions.py 与 changed_files_ab.py；前序为 hop14 交接文档。

## 当前状态
- MCP glob 子树为 23 个节点（≥20，已达标）；探针 `_probe-hop15.md` 仍为 resource is busy。
- 首条待写 URI 返回 NOT_FOUND；ov task list 未见 reindex 行，存在大量 content_write pending。
- changed_files_ab 未重跑（锁未清）；build 未执行（OV 链路）；验收未达成。

## 剩余事项
- 实写 7 条 bug_root_cause（URI 同 hop13）：-H5-c27be0a2、-H5-ca03a468、-H5/zhi2-mobile-admin-h5-c-unlimited-43cac42c、-C/zhi2-mobile-shimin-1ffe880b、-C--3dee5abd、-V3--c57b437e、-V3-87b10c4e。
- 解锁后运行 extract_decisions.py --cat bug_root_cause --limit 7 --wait 并对子树 reindex。
- 写入后重跑 changed_files_ab.py 四锚点 find vs rerank，确认 find 改善。
- 下一会话先读本文件 §2/§4 并回报 hop=16；若探针仍 busy，则 ≤30 秒排 hop17。

## 约束与已知坑
- 锁未清时禁止非 dry-run extract；reindex 期间子树存在 write 锁。
- fallback-grep 默认开启；全量/retrofit 搁置。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tech_doc",
  "name": "bug_root_cause_handoff_hop15",
  "source_extraction_id": "9473fde3e50a4447acac7af710481fd5",
  "version": 1,
  "memory_type": "entities"
}
-->