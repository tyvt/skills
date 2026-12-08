# user_store
The user store persists session and selected-project state for the property handheld H5 app.

## Persistence
- The user store persists to uni storage key `user` via `$subscribe`.
- `last-selected-projects` stores the last project per user keyed by `id:<userId>` or `username:<userName>` and restores it on login.
- Fields include avatar, token, userId, username, nickname, phone, securePhone, roles, permissions, organizationId/Name, terminalType, projectId/Name, selectedComplex, and hasPassword.

## Login Session
- `identityLastFour` is the last 4 characters of `idNumber`/`idCard`/`idCardNo`/.../`certNo` for watermarks.
- Login initializes `checkingTicket` from `peekUrlTicket()`, saves the portal return URL before ticket exchange, strips one-time tickets, ignores failed exchanges, sends encrypted password plus conditional `code`/`uuid`, requires `accessToken` or `token`, stores the session, loads user info/profile with profile failure non-blocking, routes after a 300 ms toast, and on failure clears session/code, refreshes captcha, and shows known messages or `网络异常，请稍后重试`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "state_store",
  "name": "user_store",
  "source_extraction_id": "7f476dadfb494d329dedc6613a546cdb",
  "version": 1,
  "memory_type": "entities"
}
-->