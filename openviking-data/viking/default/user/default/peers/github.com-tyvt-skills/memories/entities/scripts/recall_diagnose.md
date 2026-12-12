# recall_diagnose.py
scripts/memory-pipeline/recall_diagnose.py 是 memory-pipeline 中用于诊断召回锚点在 narrow 与 wide 作用域下排名与可读性的工具脚本。

## 用途
- 从 --anchors 指定的 JSON 读取锚点，对每个锚点调用 diagnose_one 得到 narrow/wide 排名与原因。
- payload 含 anchors 行与 scopes（narrow=NARROW_SCOPE、wide=WIDE_SCOPE）。

## 参数
- --anchors 默认 str(Path(__file__).with_name("recall_anchors.json"))。
- --narrow-n 默认 20、--wide-n 默认 30；--json（dest=as_json）控制 JSON 输出。

## 默认 grep 模式与输出
- _default_grep_patterns 用正则 `[a-zA-Z0-9_\u4e00-\u9fff]{3,}` 提取，大小写不敏感去重，最多返回 3 个。
- 诊断结果含 read_ok、text_grep_ok；文本输出形如 `[{id}] {label} narrow#{rank_narrow} wide#{rank_wide} — {reason}`。
- 每个锚点可用自定义 `grep_patterns`（entry.get("grep_patterns")），否则回退到 `_default_grep_patterns(q)`。
- grep_expand_for_anchor(scope, patterns, expect_uri) 在锚点位于 find 池时返回 "OK_NARROW"，原因文本 "anchor in bug_root_cause find pool"。

<!-- MEMORY_FIELDS
{
  "category": "scripts",
  "name": "recall_diagnose",
  "source_extraction_id": "bb6e7e787d7c4dfc83c4dd8720fa5be7",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->