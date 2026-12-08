# Summary
On 2026-12-08, the handoff recorded a P0 verification gate: real-device verification, screenshots, embedded evidence, and user confirmation were required before submission, push, or ZenTao writeback, and the ZenTao comment had to include screenshots.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...md P0，链路终止只看第 4 节清空，与跳数无关，禁标最后一跳）。
36 | - `完成判定`=预算/决算公告点击→选申请→跳详情对应 tab + 已读 UI 生效 + 后端/前端 build 通过 + 用户确认后提交回写禅道附图。
37 | - 计划已 approved/human_confirmed，用户三项已确认，**禁止再问**；禅道任务验证通过即默认提交推送+回写，禁止二次问。
38 | - 前端验证门 P0：实机截图+内嵌+用户确认前禁止提交/推送/回写；回写 comment 必须附图。
39 | - G 端前端零改；概算深链逐字不变；relBusinessCode 不作 projectId（预算/决算用 relBusinessId）；公共 NoticeList 禁改。
40 | - **落点决策（hop2 已定，勿反复权衡）**：approved 计划第 3 步对外落点=`zhi2-autonomy` 的 `PublicityOwnerController`/`PublicityOwnerServiceImpl`，内部用 Feign 取数。保持落点免重新 plan_review+用户确认。推荐 5 步（VO 字段按事实 8 修正）：
41 |   1. `zhi2-maintenance-api` 新增共享 VO（如 `api/maintenance/domain/OwnerProjectApplyVo`）：字段**用原始名** maintenanceApplyNo/applyName 或 maintenanceName/sortName/facilityName/displayState/applyTime；...

<!-- MEMORY_FIELDS
{
  "event_name": "verification_gate_set",
  "goal": "Set verification gate",
  "summary": "On 2026-12-08, the handoff recorded a P0 verification gate: real-device verification, screenshots, embedded evidence, and user confirmation were required before submission, push, or ZenTao writeback, and the ZenTao comment had to include screenshots.",
  "ranges": "68-72",
  "source_extraction_id": "632e910d388f4c1baa9abe6513848abd",
  "version": 1,
  "memory_type": "events"
}
-->