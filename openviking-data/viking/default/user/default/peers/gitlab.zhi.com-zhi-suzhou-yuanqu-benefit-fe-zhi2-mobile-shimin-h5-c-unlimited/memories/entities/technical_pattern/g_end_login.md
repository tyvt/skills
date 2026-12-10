# G-End Login Encryption and APIs（记录）
The G-end login flow for the shimin-h5 (园区V2H5) H5 app uses AES password encryption and HTTP-level captcha endpoints.

## Password Encryption
- Algorithm: AES-CBC with PKCS7 padding.
- Key: `A-16-Byte-keyValA-16-Byte-keyVal`; IV: `A-16-Byte-String`.
- `passwordEncrypt-Dg0aUKjQ.js` exports function `e`, which calls `window.CryptoJS.AES.encrypt(...).toString()` on the password.
- Python fallback uses `Crypto.Cipher.AES` after spawning Node failed with `OSError: [WinError 1455] page file too small`.

## Login APIs
- Account login: `POST /security/auth/userLogin` with `username`, encrypted `password`, `code`, `uuid`.
- Phone login: `POST /security/auth/loginByPhone` with `phone`, `code`; company login: `POST /security/auth/companyLogin`.
- Phone lookup: `POST /security/auth/getPhoneByLogin` with `username` and encrypted `password`.
- SMS code: `POST /msg/sms/sendVerificationCode` with `phone`, picCaptcha `code`, `source: "SMS_LOGIN"`.

## Captcha Handling
- Image captcha: `GET /code` returns `data` (base64 image) and `uuid`.
- The downloaded image is JPEG data despite a `.gif` temp filename.
- The `captcha-recognizer` skill uses local magpie gateway `http://127.0.0.1:3425/v1/chat/completions`, model `auto/deepseek-v4.1-flash` (not `auto/hy3`), and supports arithmetic and text captchas.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "technical_pattern",
  "name": "g_end_login",
  "source_extraction_id": "7137f33a7a784bb5b5cda7ea439d3a98",
  "version": 1,
  "memory_type": "entities"
}
-->