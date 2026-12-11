# recall_anchors.json
scripts/memory-pipeline/recall_anchors.json 保存召回诊断使用的锚点与 grep_patterns。

## 锚点
- 四个锚点为 data-property、delete-id、zs-table、decision-range。
- 2026-12-11 当前诊断输出中四个锚点 label 均为 OK_NARROW，read_ok 与 text_grep_ok 均为 true。

## decision-range 状态
- decision-range 初判为 INDEX_GAP：ov read/stat 可读、grep 命中提交 SHA 与 rowSelectable，但语义 find 未召回该 URI。
- 后续更正：在 `ov find -o json` 下 decision-range 排名第 1，仅是 CLI 文本输出缺失。
- recall_anchors.json 的 decision-range 注释修正被 edit-preflight 拦截，会话结束仍未更新，仍写 conclusion=INDEX_GAP、semantic_find_intent=miss，note 称 intent find 不在窄域 top25。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "配置",
  "name": "recall_anchors",
  "source_extraction_id": "afa60056817a4265993edac1b932f133",
  "version": 1,
  "memory_type": "entities"
}
-->