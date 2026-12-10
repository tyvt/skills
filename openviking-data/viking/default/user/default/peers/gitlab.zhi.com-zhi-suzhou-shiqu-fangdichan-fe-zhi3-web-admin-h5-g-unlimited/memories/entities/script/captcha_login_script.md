# Captcha Login Script（记录）
`D:\repository\skills\captcha-recognizer\scripts\captcha-login.mjs` automates repeated captcha login and optional logout rounds for a configured frontend.

## Login Flow
- `loginOnce(cfg)` loops up to `cfg.maxAttempts`, fetches `cfg.base + cfg.codePath`, requires a JSON content type, picks the captcha image field, converts it to base64, and reads `uuid` or `uuidStr`.
- `solveFromBase64(b64)` spawns `SOLVER` with `process.execPath`, sends base64 on stdin with `--json`, uses a 120000 ms timeout, inherits `process.env`, and parses the last JSON stdout line for `answer`.
- The login POST goes to `cfg.base + cfg.loginPath` with `username: cfg.user`, AES-encrypted password from `cfg.aes`, `code: answer`, and `uuid`; headers include JSON content type, JSON Accept, and `User-Agent: Mozilla/5.0`.
- `extractToken(body)` treats `data.accessToken` as the JWT/Bearer token first, then falls back to `data.access_token`, `data.token`, `access_token`, `accessToken`, or `token`; success returns attempt, answer, tokenLen, token, raw response, and errors, while no-token responses are retried.

## Logout And CLI
- `logoutOnce(cfg, token)` posts to `cfg.base + cfg.logoutPath` with Authorization `[REDACTED] ` + token and `zs-method: delete`, because logical DELETE is sent as POST by the request interceptor; success is `res.ok` or JSON `code: 200`.
- `main()` parses `process.argv.slice(2)`, requires `--base`, `--user`, and `CAPTCHA_PASSWORD`/`--password`, runs `cfg.rounds`, optionally logs out, and deletes `item.login.token` before output.
- JSON mode prints `{ total, ok, rate, rounds }`; text mode prints per-round OK/FAIL, attempt count, duration, and errors plus `success ok/rounds`; the process exits with code 2 if any round fails.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "script",
  "name": "captcha_login_script",
  "source_extraction_id": "bd00b68faf754600acbed1b09bf7d831",
  "version": 1,
  "memory_type": "entities"
}
-->