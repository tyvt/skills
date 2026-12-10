# auth api signing（实体记录）


# auth_api_signing
认证 API 与请求签名辅助函数定义登录请求、profile/token 端点、密码加密和签名请求头。

## 认证请求
- `src/api/security.js:18-19` 导出 `userLogin(data)` 为 `api.post('/security/auth/userLogin', data)`。
- 密码在 `src/utils/passwordEncrypt.js` 中用 CryptoJS AES/CBC/PKCS7 加密，密钥 `A-16-Byte-keyValA-16-Byte-keyVal`、IV `A-16-Byte-String`，空密码返回空字符串。

## 签名与辅助函数
- `src/utils/sign.js` 构造 Java 风格的排序参数串，并用 `CryptoJS.HmacSHA256(query, 'WEXL6R2P7S3Q9T4V8Y1U5Z0OAICBHDGE').toString(CryptoJS.enc.Base64)` 签名；`getHeader` 把 `timestamp` 和 `nonce` 设为 `Date.now()` 的前 10 个字符，并返回它们加上 `sign`。
- `src/api/security.js` 还导出 `queryUser`（`GET /security/ctAuth/profile`，带自定义头）、`avatarUpload`（`api.file('/security/ctUser/avatar')`）和 `portalTokenByTicket`（`GET /security/auth/portal/token`，带 `silent` 和 `noAuth`）。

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