# Flood Monthly Report 验证 Runs
This card records dated verification results for the 苏住房防汛C端 monthly report form.

## 2026-12-08 Run
- On 2026-12-08, typecheck failed EXIT=2 after the group-title change, then the post-fix build passed EXIT=0.
- A targeted run at `http://127.0.0.1:8150/#/pages/monthly-report/form?id=2127432475395325954` showed title 物业管理信息月报填报, progress 0/1, and 暂无填报项.

## 2026-12-10 Run
- On 2026-12-10, a snapshot showed `D:/repository/苏住房防汛C端` on dev, dirty=0, HEAD `82ffcf954dd8`.
- A targeted run `form?id=2127432473382060033` in Chrome iPhone 12 Pro (390×844) showed title 物业管理信息月报填报 for 姑苏区 / 2026年12月.
- That run showed progress 0/15, section `01 基础信息`, 有编制/无编制 cards, required 本月新增, 备注 0/500, all fields empty, and no 暂存 success or draft-status feedback.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "verification",
  "name": "monthly_report_runs",
  "source_extraction_id": "0986387b88864528bc28e564b91679e1",
  "version": 1,
  "memory_type": "entities"
}
-->