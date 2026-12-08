# auth_api_signing
The authentication API and request-signing helpers define login requests, profile/token endpoints, password encryption, and signed headers.

## Authentication Requests
- `src/api/security.js:18-19` exports `userLogin(data)` as `api.post('/security/auth/userLogin', data)`.
- Passwords are encrypted in `src/utils/passwordEncrypt.js` with CryptoJS AES/CBC/PKCS7 using key `A-16-Byte-keyValA-16-Byte-keyVal` and IV `A-16-Byte-String`, and empty passwords return an empty string.

## Signing And Helpers
- `src/utils/sign.js` builds a Java-style sorted parameter string and signs it with `CryptoJS.HmacSHA256(query, 'WEXL6R2P7S3Q9T4V8Y1U5Z0OAICBHDGE').toString(CryptoJS.enc.Base64)`; `getHeader` sets `timestamp` and `nonce` to the first 10 characters of `Date.now()` and returns those plus `sign`.
- `src/api/security.js` also exports `queryUser` (`GET /security/ctAuth/profile` with custom headers), `avatarUpload` (`api.file('/security/ctUser/avatar')`), and `portalTokenByTicket` (`GET /security/auth/portal/token`, with `silent` and `noAuth`).

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "api_module",
  "name": "auth_api_signing",
  "source_extraction_id": "7f476dadfb494d329dedc6613a546cdb",
  "version": 1,
  "memory_type": "entities"
}
-->