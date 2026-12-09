# solve-captcha.mjs
A Node.js CAPTCHA OCR helper used to solve login captchas for the real estate platform.

## Configuration
- Calls the gateway at `http://127.0.0.1:3425/v1/chat/completions` with key `magpie`.
- Default vision model is `auto/deepseek-v4.1-flash`; notes warn not to use `auto/hy3` because hy3 does not support image recognition.
- Defaults to `--vote=3` and `--upscale=2` for noise resistance.

## Behavior
- Accepts an image path or stdin (base64 or raw bytes) and sends a data URI to the model.
- Handles arithmetic captchas by computing the result itself, and alphanumeric captchas by returning the token; normalizes answers.
- On 2026-12-09 it returned empty answers with exit code 0 despite valid captcha images (3011 bytes), while a direct curl request with a data URI image and model `auto/deepseek-v4.1-flash` returned the answer `5`.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "program",
  "name": "captcha_solver",
  "source_extraction_id": "096dc74fbfbf44c2b69595b435d525ed",
  "version": 1,
  "memory_type": "entities"
}
-->