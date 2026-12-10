# responseDecrypt.js（实体记录）


# responseDecrypt.js
`src/utils/responseDecrypt.js` decrypts expand.encrypt response payloads in the zhi2-web-admin project.

## Cryptography
- The module imports `JSEncrypt` from `jsencrypt` and uses the global `window.CryptoJS` loaded from `crypto-js.min.js`.
- RSA/ECB/PKCS1Padding decrypts `payload.key` into a Base64 AES key.
- AES/CBC/PKCS7 with a zero IV decrypts `payload.data`, and the UTF-8 result is parsed as JSON.
- Base64URL ciphertext is normalized by replacing `-` with `+`, `_` with `/`, and adding `=` padding before a retry.

## Configuration
- The RSA private key comes from `VITE_APP_EXPAND_ENCRYPT_PRIVATE_KEY`.
- `resolvePrivateKeyPem` accepts PEM text or Base64 wrapped as PKCS8 or PKCS1.
- 于 2026-12-10, no `env` directory was found under `D:\repository\苏住房G\zhi2-web-admin`, so the private key value was not located there.

## Integration
- The encrypted `system/user/getInfo` response observed on 2026-12-10 had string `data` and `key` fields.
- `isExpandEncryptedResponse` treats `x-encrypt: "true"` or a body with string `key` and `data` fields and no `code` as encrypted.
- `src/utils/request.js:206` calls `decryptExpandResponse(res.data)` in the response flow.
- `decryptExpandResponse` throws explicit errors for missing private-key configuration, invalid RSA key format, RSA failure, and AES failure.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "code_module",
  "name": "response_decrypt",
  "source_extraction_id": "6e8d0225d1414af29806804d9b150962",
  "version": 1,
  "memory_type": "entities"
}
-->