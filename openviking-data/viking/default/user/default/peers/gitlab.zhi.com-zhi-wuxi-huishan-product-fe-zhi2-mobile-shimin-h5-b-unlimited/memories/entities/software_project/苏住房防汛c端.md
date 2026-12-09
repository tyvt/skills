# 苏住房防汛C端
A Vue/TypeScript consumer-facing web app for housing flood-control services.

## Description
- Source located at `D:\repository\苏住房防汛C端`; runs locally at `http://localhost:8153/#/`
- Uses Vue composables such as `src/composables/usePortalNav.ts`
- Auth storage helpers live in `src/utils/authStorage.ts` (`authStorageSet`, `authStorageGet`, `authStorageRemove`)
- Request and auth logic lives in `src/utils/request.ts`

## Authentication
- Auth token key is `flood-token-v1` (`TOKEN_KEY`); managed by `setToken`, `getToken`, and `clearToken`
- Login user key is `flood-login-user-v1` (`LOGIN_USER_KEY`); stored as JSON via `authStorageSet(LOGIN_USER_KEY, JSON.stringify(user))`
- Login user is read via `authStorageGet(LOGIN_USER_KEY)` and removed by `clearLoginUser`
- `usePortalNav.ts` stores a trusted portal return URL under `PORTAL_RETURN_URL_KEY` when `trusted` is true

## Login UI
- The app at port 8153 shows a login page with 用户登录 and 机构登录 options, textboxes, a 刷新验证码 captcha refresh button, and a 登录 button


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "software_project",
  "name": "苏住房防汛C端",
  "source_extraction_id": "075ec43db3d944f6949803cab6257fa0",
  "version": 1,
  "memory_type": "entities"
}
-->