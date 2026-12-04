# FDC V3 Backend And Login

Technical setup discovered for real-machine verification and HTTP login against the fdc-v3 admin V3 build.

## Gateways
- The dead local backend gateway was `127.0.0.1:8080`; a customer-test gateway `58.210.252.230:9001` requires `Host 58.210.252.230`.
- The nginx generator derives the `Host` header from the gateway URI host, so repointing fdc-v3 uat automatically produces the required Host.
- Production gateway `https://fdc.zfcjj.suzhou.gov.cn:8089/sys/fdc/prod-api/` serves v2 only and returns 404 for `/api/v3.0/code`, so it cannot support V3 login.
- The real V3 backend came from `.env`: `http://unlimited.g.h5.admin.web.v3.fangdichan.shiqu.suzhou.dev.zhi.com` with base `/api/v3.0`; `/api/v3.0/code` returned 200 with a base64 JPEG captcha.

## Login Flow
- V3 uses `/api/v3.0/code` and `/api/v3.0/security/auth/userLogin`, not the v2 paths that `captcha-login.mjs` defaults to.
- The dev `/api/v3.0/code` response includes `captcha` (the answer), `uuid`, and the image together.
- V3 uses a custom `encryptPassword`, not the G-end AES key used by the captcha-login script.
- Auth token key is `Admin-Token` (243-character token); `getInfo` returned admin with `*:*:*` permissions.
- The login page stores the token in sessionStorage; setting the token alone is not enough because the route guard removes it unless the app's own login flow also sets the Vuex state.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "tech_doc",
  "name": "fdc_v3_login",
  "source_extraction_id": "689f2b1ba6d249378e2c13cc52610881",
  "version": 1,
  "memory_type": "entities"
}
-->