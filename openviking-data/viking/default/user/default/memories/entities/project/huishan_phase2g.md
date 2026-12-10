# Huishan Phase II G zhi2-web-admin（记录）


# Huishan Phase II G zhi2-web-admin
Wuxi Huishan Phase 2G (Product 2.0) is a property-service platform admin frontend; defects are tracked and written back in Zentao.

## Repository
- GitLab project is `gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-web-admin-h5-g-unlimited`; local path is `D:\repository\惠山二期G\zhi2-web-admin`; branch is `develop/v2.6.2-huishan`; validation on 2026-11-29T18:43:07+08:00 confirmed repository/branch consistency.
- Plans and handoffs live in `D:\plan\惠山二期G`, including `.plan/task2393.md`.

## Routes And Code
- Menu routes were dynamically generated: 18 static routes and no parking; dynamic routes were in Vuex `state.permission.originalRoutes`; clicking "More Functions" showed no dialog; collapsing the sidebar did not reveal business menus.
- Parking-space list component was `benefit/parkingSpace/index`, with real path `/ShFund/xqgll/business/parking/parkingSpace`; `router.push` was bounced to `#/index` by the route guard, while opening the real hash path worked; earlier `#/benefit/parkingSpace` was wrong.
- Fund allot list path was `/benefit/pubAllotNotice`, detail path was `/{id}?formMode=view`; direct detail entry was bounced to `#/index`; dev `getRouters` returned 500, so dist static routes were used; dev had state=0008/9999 revocable documents such as `2077233286180032514`; the list API needed a token and the dev-slot account worked.

## Work Items
- After defect fixes, write back to Zentao; handled items include bug 6939 (hide the "Approval" button in the parking toolbar), task 2768 (maintenance vote URL), and bug 6972 (required bank-branch validation, fixed/verified/提交ted on 2026-11-25).
- Detailed work for bug 6950 is in entity `bug_6950_cancel_request_method`; bug 6677 is in `bug_6677_position`; task 2908 is in `zentao_2908_account_unfreeze`.
- Zentao task 3229 (list-field custom display) is detailed in entity `task_3229`; its implementation and writeback context were split out on 2026-12-09, and build/push completion was recorded as separate events.


<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "huishan_phase2g",
  "source_extraction_id": "4ae9e5502a994dd1b4145b772a69ab33",
  "version": 1,
  "memory_type": "entities"
}
-->