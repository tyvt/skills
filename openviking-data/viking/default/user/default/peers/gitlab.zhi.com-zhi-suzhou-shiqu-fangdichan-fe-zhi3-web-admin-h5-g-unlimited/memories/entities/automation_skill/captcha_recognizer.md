# Captcha Recognizer
A local automation skill for recognizing arithmetic and alphanumeric image captchas for Playwright, E2E tests, and scripted login.

## Description
- The skill base directory is C:\Users\Administrator\.dsh\skills\captcha-recognizer.
- It recognizes arithmetic captchas such as `5+4=?`, `12-3=?`, and `6×7=?`, plus alphanumeric text captchas.
- `scripts/solve-captcha.mjs` calls the local magpie vision gateway and returns the solved answer.
- Arithmetic captchas are parsed and calculated automatically rather than relying only on raw OCR.

## Workflow
- `scripts/captcha-login.mjs` wraps captcha fetch, recognition, login, token validation, and exit in one command.
- The HTTP-level login flow fetches uuid and the base64 image from one `/code` response so they share the same source.
- Prefer HTTP-level login over agent-browser forms; for uni-app captcha fields use `type` rather than `fill` because v-model does not respond.
- Recognition can use stdin base64 to avoid writing images to disk and Windows/MSYS temp-path mismatches; empty or failed answers trigger a new captcha instead of an empty-submit attempt.
- `/code` image fields named `data`, `img`, or `image` are detected by `fetch-captcha.mjs:pickImageField`.

## Configuration
- The default vision gateway URL is `http://127.0.0.1:3425/v1/chat/completions`.
- `CAPTCHA_VISION_MODEL` defaults to `auto/deepseek-v4.1-flash`; `auto/hy3` must not be used because it does not support image recognition.
- `CAPTCHA_GATEWAY_URL` defaults to the local gateway URL, `MAGPIE_GATEWAY_KEY` defaults to `magpie`, and Node 18 or newer is required for built-in fetch.
- `scripts/solve-captcha.mjs` supports `--vote=K` (default 3, majority vote with temperature 0.3 for K>1 and confidence-priority tie breaks), `--upscale=N` (default 2; raises vote to at least N), `--model=NAME`, `--json`, and stdin input via `-`.
- `--json` reports `answer`, `raw`, and `confidence`, where `high` means self-calculated from an expression, `medium` means a pure result or text, and `low` means an implausible value with a possibly empty answer; success exits 0 and failure exits 1 with the reason on stderr.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "automation_skill",
  "name": "captcha_recognizer",
  "source_extraction_id": "23f5b88726b547d3ba668456ab3224a4",
  "version": 1,
  "memory_type": "entities"
}
-->