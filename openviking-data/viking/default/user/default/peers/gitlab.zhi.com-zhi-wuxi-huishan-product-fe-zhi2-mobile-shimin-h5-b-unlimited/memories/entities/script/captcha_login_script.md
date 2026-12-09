# captcha-login.mjs
`D:\repository\skills\captcha-recognizer\scripts\captcha-login.mjs` is a closed-loop captcha-login helper for the Huishan property handheld H5 backend.

## Workflow
- Reads the code API as JSON, extracts an image field with `pickImageField()`, and uses `uuid` or `uuidStr` with a non-empty base64 image.
- Solves the captcha by passing base64 through `solveFromBase64()` on stdin without writing a file; empty answers or solve failures trigger a new image attempt.
- Posts login JSON with `username`, AES-encrypted `password`, `code`, and `uuid`, then extracts a token from the response; headers are `Content-Type: application/json`, `Accept: application/json`, and `User-Agent: Mozilla/5.0`.
- `logoutOnce()` emulates logical DELETE by POST with `Authorization: Bearer <token>` and `zs-method: delete`.

## Execution And Limits
- `main()` parses `--base`, `--user`, and password from `CAPTCHA_PASSWORD` or `--password`, loops `cfg.rounds`, optionally logs out, redacts token plaintext, prints JSON or lines, and exits 2 when any round fails.
- The generic HTTP flow omits the frontend's required `sign`, `nonce`, `timestamp`, and `zhi-project-id` headers.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "script",
  "name": "captcha_login_script",
  "source_extraction_id": "30c00044c7634214b9a43c8954ce37d9",
  "version": 1,
  "memory_type": "entities"
}
-->