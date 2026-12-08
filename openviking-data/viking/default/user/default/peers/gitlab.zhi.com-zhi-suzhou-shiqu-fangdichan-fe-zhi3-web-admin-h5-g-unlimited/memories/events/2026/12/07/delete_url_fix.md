# Summary
On 2026-12-07, after checking that `FundPlanChangeDetailController` maps `/prefund/changedetail` and exposes `POST /delete` for `List<Long> fundPlanChangeDetailIds`, `AppropriateTable.vue` was extended with a configurable delete URL so `planChange/detail.vue` uses `/prefund/changedetail/delete` instead of the hardcoded `delJhdetail` to `/prefund/planDetail/delete`, avoiding wrong-endpoint soft deletion of a colliding row.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: Let me verify a risk before finalizing: planChange reuses `delJhdetail` (hardcoded `/prefund/planDetail/delete`). Passing a real `fundPlanChangeDetailId` there could target the wrong endpoint. Let me check the backend changedetail controller.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产监测V3"; cwdSource="workingDirectory"]
22:import org.springframework.web.bind.annotation.PostMapping;
24:import org.springframework.web.bind.annotation.RequestMapping;
38:@RequestMapping("/prefund/changedetail")
39:public class FundPlanChangeDetailController extends BaseController {
46:    @PostMapping("/page")
53:    @PostMapping("/detail")
61:    @PostMapping("/add")
69:    @PostMapping("/update")
77:    @PostMapping("/delete")
78:    public JsonResult<Boolean> deleteByIds(@RequestBody List<Long> fundPlanChangeDetailIds) {
79:        return JsonResult.success(fundPlanChangeDetailService.deleteByIds(fundPlanChangeDetailIds));
85:    @PostMapping("/export")

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: The planChange page has its own `/prefund/changedetail/delete` endpoint, but `AppropriateTable` hardcodes `delJhdetail` → `/prefund/planDetail/delete`. Passing a real `fundPlanChangeDetailId` to the wrong endpoint could wrongly soft-delete a colliding row. Let me check for an existing changedetail delete API.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产监测V3"; cwdSource="workingDirectory"]
(no output)
[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: planChange reuses the table but its delete endpoint is `/prefund/changedetail/delete`, while the table hardcodes `/prefund/planDetail/delete`. Sending a real ID to the wrong endpoint risks deleting an unrelated row. Let me make the delete URL a prop so both pages delete correctly.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: The file D:\repository\苏州市房地产监测V3\zhi2-web-admin\src\views\supervision\unblock\plan\components\AppropriateTable.vue has been updated successfully.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: The file D:\repository\苏州市房地产监测V3\zhi2-web-admin\src\views\supervision\unblock\plan\components\AppropriateTable.vue has been updated successfully.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: The file D:\repository\苏州市房地产监测V3\zhi2-web-admin\src\views\supervision\unblock\plan\components\AppropriateTable.vue has been updated successfully.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: The file D:\repository\苏州市房地产监测V3\zhi2-web-admin\src\views\supervision\unblock\planChange\detail.vue has been updated successfully.

<!-- MEMORY_FIELDS
{
  "event_name": "delete_url_fix",
  "goal": "prevent wrong deletes",
  "summary": "On 2026-12-07, after checking that `FundPlanChangeDetailController` maps `/prefund/changedetail` and exposes `POST /delete` for `List<Long> fundPlanChangeDetailIds`, `AppropriateTable.vue` was extended with a configurable delete URL so `planChange/detail.vue` uses `/prefund/changedetail/delete` instead of the hardcoded `delJhdetail` to `/prefund/planDetail/delete`, avoiding wrong-endpoint soft deletion of a colliding row.",
  "ranges": "61-77",
  "source_extraction_id": "0e5be64a55224bdcab01edafc4f17a7c",
  "version": 1,
  "memory_type": "events"
}
-->