# login_navigation
The login navigation flow in zhi2-mobile-shimin-h5-b-unlimited routes users after login or ticket exchange.

## Routes And Endpoints
- On 2026-12-07 the local browser showed the login page at `#/pages/login/index`; `src/api/index.js:120` referenced `/pages/login/index`, `src/api/security.js:71` posted `/security/ctAuth/loginOrSign`, and `src/api/security.js:99` posted `/security/ctAuth/wechat/login`.

## Target Selection
- `prepareLoginTarget` maps missing or `G` terminalType to `home` when `userStore.restoredSelectedProject` exists, otherwise `complex`; `B` fetches `complexPage({pageNum:1,pageSize:1,bizState:'2'})`, sets the first row as the project, and errors with `当前账号暂无可用小区` if none.
- `navigateToTarget` switches to `/pages/home/index` or reLaunches `/pages/complex-select/index?from=login`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "auth_flow",
  "name": "login_navigation",
  "source_extraction_id": "7f476dadfb494d329dedc6613a546cdb",
  "version": 1,
  "memory_type": "entities"
}
-->