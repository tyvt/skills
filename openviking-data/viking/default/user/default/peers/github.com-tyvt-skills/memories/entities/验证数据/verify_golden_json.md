# verify/golden.json（v2 判据黄金用例）
verify/golden.json 位于 skill-ab-bench，记录 v2 判据回归和区分力黄金用例。

## 黄金回归
- 2026-12-11 新建 golden.json：16 例，覆盖所有 check types 及空值、引号陷阱、近邻负例、经 want 表达的 json_type。
- 2026-12-12 基线检查 golden 16/16 pass，并确认 G16-all-pass-false-any 的 got/expect 均为 True。
- 2026-12-12 为 CR 审核 P1-1 更新 golden.json，新增判据区分力对照案例。
- 新增案例中 G17-cr-positive-concise-pass 通过、G18-cr-positive-recap-fail 失败、G19-cr-near-negative-template-fail 失败、G20-cr-near-negative-plain-pass 通过，最终 GOLDEN 20/20 pass。

## 区分力结论
- 结果证明判据能区分精简正文通过、过程复述失败、套模板失败、纯文本通过。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "验证数据",
  "name": "verify_golden_json",
  "source_extraction_id": "4b8672054dd644a2acd7a5b7d8224665",
  "version": 1,
  "memory_type": "entities"
}
-->