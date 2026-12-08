# response_decrypt.ts
A TypeScript utility module in the C-end H5 repository that decrypts expand.encrypt response payloads.

## Description
- The implementation follows the server `ResponseEncryptAdvice` convention and was ported from G-end `zhi2-web-admin/src/utils/responseDecrypt.js`.
- The module is located at `src/utils/responseDecrypt.ts` in `D:\repository\苏住房防汛C端`.

## Cryptography
- RSA/ECB/PKCS1Padding decrypts the AES key, and AES/CBC/PKCS5Padding with a zero IV decrypts the response body.
- The embedded default private key can be overridden with `VITE_APP_EXPAND_ENCRYPT_PRIVATE_KEY`.
- Base64URL ciphertext is normalized by replacing `-` with `+`, `_` with `/`, and adding `=` padding before retrying RSA decryption.

## Detection
- `isExpandEncryptedResponse` marks a response as encrypted when header `x-encrypt` is `true` or the body has string `key` and `data` fields and no `code`.
- `decryptExpandResponse` requires string `key` and `data`, parses decrypted UTF-8 text as JSON, and throws explicit errors for missing key configuration, invalid structure, RSA failure, or AES failure.

## C-end Difference
- The C-end version uses ESM imports of `crypto-js` and `jsencrypt` instead of relying on the `index.html` global `CryptoJS`.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "code_module",
  "name": "response_decrypt",
  "source_extraction_id": "4943415a663f41a1852f633e5a08c0bb",
  "version": 1,
  "memory_type": "entities"
}
-->