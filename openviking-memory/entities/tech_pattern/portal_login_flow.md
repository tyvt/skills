# Portal SSO Auth Flow（记录）
The 物业手持B端 and 苏住房防汛C端 projects share ticket-based portal SSO and route-guard patterns.

## Route Guard
- `物业手持B端/src/hooks/useAuthPage.js`: `useAuthPage()` registers an `onShow` hook that calls `uni.reLaunch` to `LOGIN_PAGE` (`/pages/login/index`) when `userStore.token` is absent.
- 18 pages call `useAuthPage()`: announcement/detail, announcement/index, cashier/bill-detail, cashier/index, cashier/payment, cashier/result, complex-select/index, home/index, knowledge/detail, knowledge/index, message/detail, message/index, organization/detail, organization/index, profile/index, profile/personal-info, statistics/index, workbench/index.

## Portal Ticket SSO
- `物业手持B端/src/utils/ticketAuth.js` was migrated from 苏住房防汛C端 `src/utils/request.ts`.
- It parses `ticket` from URL search or uni-app H5 hash query (decodeURIComponent with fallback) and strips it with `history.replaceState` without adding history or triggering route changes.
- `savePortalReturnUrl()` stores the return URL under key `portal-return-url`, preferring the `returnUrl` URL param and falling back to `document.referrer`.
- Trusted portal host suffixes are `zhishusz.com` and `zhi.com`; only http(s) URLs on these domains are stored, to prevent open redirects.

## C-End Navigation And Logout
- `苏住房防汛C端/src/composables/usePortalNav.ts` centralizes routes: `login: '/pages/login/index'`, mine, home, workbench, `setting: '/pages/portal/setting/index'`, profile, list, detail, webview.
- `PORTAL_TABS` are 政策法规, 新闻公告, 流程指南, 在线课堂, 常见问题, 经典案例 with `TAB_CODES` 1, 6, 2, 3, 4, 5.
- `苏住房防汛C端/src/stores/flood.ts`: `logout()` clears token and login user; login merges avatar and phone from `/v2.0/system/user/getInfo` without blocking login on failure.
- The mine page shows `user.name`, `登录名：{{ user.loginName }}`, and a logout button.

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "portal_login_flow",
  "source_extraction_id": "65f3181a038e45e6a47d39a05f687732",
  "version": 1,
  "memory_type": "entities"
}
-->