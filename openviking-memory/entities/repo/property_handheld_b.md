# 物业手持B端
The 物业手持B端 repository at D:\repository\物业手持B端 is the property handheld B-end app served locally at http://localhost:8182/#/.

## Routes And Guards
- The tabBar routes were pages/home/index (首页), pages/workbench/index (工作台), pages/statistics/index (统计概览), pages/organization/index (组织架构), and pages/profile/index (我的).
- bug7390 covered 首页, 工作台, 统计概览, and 组织架构; current code showed all four called useAuthPage(), contradicting the handoff note that 首页 had no guard.
- useAuthPage() in src/hooks/useAuthPage.js registers onShow and calls redirectToLogin() when userStore.token is absent; LOGIN_PAGE is /pages/login/index.

## Redirect Logic
- redirectToLogin() in src/utils/ticketAuth.js consumes the one-time portal return URL via takePortalReturnUrl(), which removes the storage value and accepts only string URLs with http: or https: protocols.
- Because the portal return URL is consumed once, portal-source tests need to re-seed `portal-return-url` before each tab.
- Portal-sourced sessions redirect the whole page to buildPortalLoginUrl(), preserving origin/pathname and setting hash to #/pages/login-design/index.
- Direct-login sessions reLaunch to /pages/login/index.

## Protected Pages
- A 2026-12-09 scan found useAuthPage() in announcement/detail, announcement/index, cashier/bill-detail, cashier/index, cashier/payment, cashier/result, complex-select/index, home/index, knowledge/detail, knowledge/index, message/detail, message/index, organization/detail, organization/index, profile/index, profile/personal-info, statistics/index, and workbench/index.
- workbench/index also imported redirectToLogin and defined ensureLogin for explicit login-state checks.

<!-- MEMORY_FIELDS
{
  "category": "repo",
  "name": "property_handheld_b",
  "source_extraction_id": "e46197cd391b400e8846de6fc171201d",
  "version": 1,
  "memory_type": "entities"
}
-->