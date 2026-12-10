# captcha-recognizer（实体记录）
A captcha-based login automation skill maintained in the github.com-tyvt-skills workspace.

## Description
- Automates login with captcha recognition through the `captcha-login.mjs` script.
- Includes a `node --test` unit suite and a `SKILL.md` usage document.
- The project directory is `captcha-recognizer/` on the `main` branch.

## Login Flow
- Captcha image fetch must use `Accept: */*`; `Accept: application/json` makes the gateway return 404.
- The login POST requires `Content-Type: application/json`.

## Logout Flow
- Logout calls POST `/api/v2.0/security/auth/logout`, tunneled with a `zs-method: delete` header because the frontend rewrites delete to POST.
- It sends `Authorization: Bearer <accessToken>`; the token is the JWT `data.accessToken`, not the 36-character UUID `data.token`.
- This matches the 苏住房G frontend interceptor at `zhi2-web-admin/src/utils/request.js:183-189`.

## Known Pitfalls
- Documentation examples use `127.0.0.1` instead of `localhost` to avoid IPv6-related 404s.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "software_project",
  "name": "captcha_recognizer",
  "source_extraction_id": "e0498d30eff54441b069ce187af363da",
  "version": 1,
  "memory_type": "entities"
}
-->