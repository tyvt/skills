# xishan-owner-h5 Auth And Helpers
The auth and helper layer explains browser login behavior, API mocking constraints, and pagination utilities in the Xishan owner H5 project.

## Browser Auth
- Election list requires Lingxi/WeCom SSO login and the deployment panel has no test account; browser auto-login lacks OAuth parameters.
- Login state persists via `uni.setStorageSync('user', ...)`.
- Agent-browser `network route` custom response bodies can mock APIs to bypass login validation component rendering; agent-browser can screenshot via cmd.exe, but a11y snapshots hang on uni-app pages and standalone CLI runs can hang because of residual daemons.

## Password Login
- `src/pages/login/index.vue` password login calls `justLogin` (`src/api/security.ts`: POST `/security/ctAuth/justLogin`) with `encryptPwd(form.password)` from `@/utils/formatter.js`.
- It requires `data.accessToken`; otherwise it logs `[Auth] V2登录接口(/security/ctAuth/justLogin)未返回accessToken` and rejects `V2 token missing`.
- After a token is returned, it calls `userStore.setToken`, `await userStore.getUserInfo()`, and `uni.redirectTo({url: '/pages/index/home'})`; dev mode pre-fills phone/password from `VITE_DEV_PHONE`/`VITE_DEV_PASSWORD`.

## Pagination Helper
- `src/hooks/useLoadMore.js` exports `useLoadMore(listFunction, type='pad')` with list/total/status/pageParams (`pageNum:0`, `pageSize:10`).
- `getList()` binds pageParams, increments pageNum, reads `res.total` and `res.rows || res.data`; `pad` appends otherwise prepends.
- `refresh()` clears/resets; auto-load uses `uni.createIntersectionObserver` on MP-WEIXIN or `IntersectionObserver` on H5 against `.load-more`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited",
  "category": "project_infrastructure",
  "name": "auth_helpers",
  "source_extraction_id": "fc9e45ccda38450abdf9467aa5d12bec",
  "version": 1,
  "memory_type": "entities"
}
-->