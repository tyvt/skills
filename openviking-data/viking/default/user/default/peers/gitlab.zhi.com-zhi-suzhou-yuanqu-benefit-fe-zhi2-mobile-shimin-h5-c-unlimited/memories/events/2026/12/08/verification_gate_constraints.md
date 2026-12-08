# Summary
On 2026-12-08, the handoff set hard constraints: for Zentao tasks, the user's verification-gate confirmation means commit/push and Zentao write-back proceed by default with no further question about the submission method; the frontend gate order must be screenshot self-check, embedded display, user confirmation, commit/push, Zentao image write-back, then artifact cleanup.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...32 | - 前端验证门顺序硬约束：出图自检 → 内嵌展示 → 用户确认 → 提交推送 → 禅道附图 → 最后删产物。
33 | - 计划 `D:/plan/园区V2H5/zt1497-msgurl-select-apply-20261208-1115.md` 已 approved/human_confirmed（approved_sha256 `a52cb1b4c87ab69bb44e287f7fbceb7b4036a26de82d018bdea0da64b646d077`），勿重读全文/plan_review。
34 |
35 | ## 文件锚点
36 | - 已改：`园区V2H5/src/api/index.js:60`（array 纳入加签）、`src/api/index.js:165-170`（数组 body 透传）。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...30 | - 用户 hop16 明确要求本地启动 property 服务测试，不得跳过；hop15「先修复 500 再提交」仍生效，两处前端修复已完成。
31 | - 禅道任务免二次问：用户验证门确认通过＝默认提交推送 + 回写，禁再弹提交方式询问。
32 | - 前端验证门顺序硬约束：出图自检 → 内嵌展示 → 用户确认 → 提交推送 → 禅道附图 → 最后删产物。
33 | - 计划 `D:/plan/园区V2H5/zt1497-msgurl-select-apply-20261208-1115.md` 已 approved/human_confirmed（approved_sha256 `a52cb1b4c87ab69bb44e287f7fbceb7b4036a26de82d018bdea0da64b646d077`），勿重读全文/plan_review。...

<!-- MEMORY_FIELDS
{
  "event_name": "verification_gate_constraints",
  "goal": "record verification gate rules",
  "summary": "On 2026-12-08, the handoff set hard constraints: for Zentao tasks, the user's verification-gate confirmation means commit/push and Zentao write-back proceed by default with no further question about the submission method; the frontend gate order must be screenshot self-check, embedded display, user confirmation, commit/push, Zentao image write-back, then artifact cleanup.",
  "ranges": "23-24,59-60",
  "source_extraction_id": "e5615bf70e654ae184accc5aa0c3b504",
  "version": 1,
  "memory_type": "events"
}
-->