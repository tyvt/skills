# recall_diagnose.py
scripts/memory-pipeline/recall_diagnose.py 用于按锚点检查 JSON find 召回池与重排结果。

## 用法与门控
- 常用命令为 `python recall_diagnose.py --json`；可将新 URI 加入 recall_anchors.json 后再跑。
- decision-range 在 narrow_n=15 时约 #16 被截断，之后已调高默认 narrow_n。
- find 池缺失时核对 grep 是否标记 FIND_GAP；宽池加 grep-expand 对 zs 类有效。

## 验收结果
- 2026-12-11 最终 A/B：glob=24，improved=2、worse=0、same=2、anchor_not_in_pool=0。
- 最终 A/B 中 data-property 与 delete-id 均 #1，zs-table 25→22，decision-range 16→9。
- session-b31bcac4 回归 rc 0、pool 15、rank 1，improved=1、worse=0、same=3、anchor_not_in_pool=0，四个锚点全部归位，decision-range base#16→rerank#1。
- decision-range 的 grep 与索引排查完成，当时记为 INDEX_GAP，后更正为文本解析问题；相关改动已 push。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "脚本",
  "name": "recall_diagnose",
  "source_extraction_id": "afa60056817a4265993edac1b932f133",
  "version": 1,
  "memory_type": "entities"
}
-->