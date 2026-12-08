# Summary
On 2026-12-08, real detail-tab data were verified: `detail?applyId=WXSQ20260813000001&stage=Y` showed budget total 49,986.08 yuan (repair 48,736.08 plus audit 1,250.00), and `detail?applyId=WXSQ20260317000002&stage=J` showed settlement total 16,853.58 yuan; both screenshots passed magpie self-check and present/inline checks, `selectMaintenanceApplyDetail` and `selectMyShareScopeDetail` returned 200, and project pid=64236 pcode `BAPLMA00697708903` had associated applyNo `WXSQ20260317000002`.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...java:212-234`，常量 `FlowableConstants.java:79` / `DataConstants.java:23`）→ **全库 0 行命中**，`listProjectApply` 对任何 projectId 都返回 `[]`。
18 | 3. **详情tab 预算/决算真实数据已证实可用（用真实 applyNo 直进详情）**：
19 |    - ②Y：`detail?applyId=WXSQ20260813000001&stage=Y` → “预算总费用 **49,986.08 元**”（维修费 48,736.08 + 审计费 1,250.00），截图 `$TEMP/zt1497-detail-y-verify-20261208-172723.png`。
20 |    - ③J：`detail?applyId=WXSQ20260317000002&stage=J` → “决算总费用 **16,853.58 元**”，截图 `$TEMP/zt1497-detail-j-verify-20261208-172723.png`。
21 |    - 两图 magpie 自检有效非空、present+内嵌完成；`selectMaintenanceApplyDetail` 与 `selectMyShareScopeDetail` 均 200。
22 |    - 有 J 数据的项目/申请示例（达梦直查）：`MAINTENANCE_PROJECT` pid=64236 pcode=`BAPLMA00697708903` amtJ=16853.58 → 关联 applyNo=`WXSQ20260317000002`。...

<!-- MEMORY_FIELDS
{
  "event_name": "detail_data_validation",
  "goal": "verify detail tab data",
  "summary": "On 2026-12-08, real detail-tab data were verified: `detail?applyId=WXSQ20260813000001&stage=Y` showed budget total 49,986.08 yuan (repair 48,736.08 plus audit 1,250.00), and `detail?applyId=WXSQ20260317000002&stage=J` showed settlement total 16,853.58 yuan; both screenshots passed magpie self-check and present/inline checks, `selectMaintenanceApplyDetail` and `selectMyShareScopeDetail` returned 200, and project pid=64236 pcode `BAPLMA00697708903` had associated applyNo `WXSQ20260317000002`.",
  "ranges": "18-22",
  "source_extraction_id": "607894f853b14917bfb3efb737db2f55",
  "version": 1,
  "memory_type": "events"
}
-->