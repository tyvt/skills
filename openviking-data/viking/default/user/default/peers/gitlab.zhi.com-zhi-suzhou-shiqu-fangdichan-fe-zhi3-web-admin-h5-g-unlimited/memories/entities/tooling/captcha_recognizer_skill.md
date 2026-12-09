# captcha-recognizer
A local skill for recognizing arithmetic and alphanumeric image captchas for automated login scripts.

## Purpose
- Recognizes arithmetic captchas such as `5+4=?`, `12-3=?`, and `6×7=?`, plus alphanumeric text captchas for Playwright/E2E script login.
- The core script is `scripts/solve-captcha.mjs`, which calls the local Magpie vision gateway and calculates arithmetic answers.
- For the 苏州市房地产综合服务平台（商品房）, `/api/v3.0/code` returns `code`, `data`, `captchaOnOff: true`, and `uuid`; `data` is a base64 image, the captcha is arithmetic `a+b=?`, and login needs the result plus `uuid`.

## Configuration
- The skill base directory is `C:\Users\Administrator\.dsh\skills\captcha-recognizer`.
- The Magpie vision gateway is `http://127.0.0.1:3425/v1/chat/completions` with model `auto/deepseek-v4.1-flash`; do not use `auto/hy3` because it does not support image recognition.
- The API key is `MAGPIE_GATEWAY_KEY`, defaulting to `magpie`; Node 18 or newer is required.
- Environment variables include `CAPTCHA_VISION_MODEL` and `CAPTCHA_GATEWAY_URL`.

## Usage
- `scripts/solve-captcha.mjs` accepts an image file path, stdin base64, `--json`, `--vote=K`, `--upscale=N`, and `--model=NAME`; default noise resistance is `--vote=3 --upscale=2`.
- `--json` reports `answer`, `raw`, and `confidence`, where `high` means an arithmetic answer was calculated, `medium` means a plain result or text, and `low` means an implausible value.
- `scripts/captcha-login.mjs` wraps captcha fetch, recognition, login, token validation, and exit into one command; HTTP-level login is preferred over agent-browser form filling.
- For uni-app pages that require a captcha input, use typing rather than filling because `v-model` does not respond to fill.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "tooling",
  "name": "captcha_recognizer_skill",
  "source_extraction_id": "b3e36ba7308c4021934199d3e807c229",
  "version": 1,
  "memory_type": "entities"
}
-->