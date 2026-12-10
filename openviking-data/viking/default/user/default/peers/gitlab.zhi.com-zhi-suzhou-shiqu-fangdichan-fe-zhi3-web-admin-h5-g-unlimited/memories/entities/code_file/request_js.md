# Request Utility（记录）
`src/utils/request.js` is the zhi2-web-admin axios request utility that handles authentication dialogs, null normalization, and conditional encryption.

## Imports And Guards
- It imports axios, router, Element UI MessageBox, `getType`, store, `decryptExpandResponse`/`isExpandEncryptedResponse`, `SECURITY_CONFIG`/`isSecurityWhitelisted`, `encryptRequest`, `decryptResponse`/`SecurityError`, `initServerKey`/`isKeyReady`, `normalizeV3ApiUrl`, and `coerceRequestBodyIds`/`parseJsonWithSafeIds`/`serializeJsonRequestBody`.
- `isMessageDialogOpen` prevents overlapping dialogs; `showErrorDialog(message, title='异常提示')` shows a non-dismissible error MessageBox with a single 关闭 button.
- `showAuthDialog()` shows `登录状态已过期，请重新登录` with `重新登录`; confirmation dispatches `FedLogOut` and routes to `/login`.

## Data And Crypto
- `convertNullToUndefined(params)` recursively changes object properties whose `getType` is `'null'` to `undefined`.
- `needCrypto(config)` returns false when `SECURITY_CONFIG.CRYPTO_ENABLED` is false, `config.skipCrypto` is true, or `isSecurityWhitelisted(config.url)` is true.
- The observed file also references `config.baseURL`/`this.baseURL` around lines 150, 160, and 228.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "code_file",
  "name": "request_js",
  "source_extraction_id": "bd00b68faf754600acbed1b09bf7d831",
  "version": 1,
  "memory_type": "entities"
}
-->