# captcha recognizer（实体记录）


# captcha_recognizer

技术记忆（captcha_recognizer）。

# solve-captcha.mjs
`solve-captcha.mjs` is a captcha OCR helper script in the `skills/captcha-recognizer` workspace that recognizes arithmetic and alphanumeric login captchas.

## Location And Purpose
- Path: `D:\repository\skills\captcha-recognizer\scripts\solve-captcha.mjs`.
- Recognizes image captchas that are usually arithmetic problems (for example `5+4=?`, `12-3=?`, `6*7=?`) or pure alphanumeric text.
- Prints only the final numeric answer for arithmetic (no equation, spaces, or explanation) and returns alphanumeric characters verbatim with case preserved.

## Usage
- `node solve-captcha.mjs <image path|->` reads from a file or stdin (base64 or raw binary via pipe).
- `node solve-captcha.mjs <image path> --json` outputs `{"answer":"4","raw":"4"}`.
- `echo <base64> | node solve-captcha.mjs -` reads base64 from stdin, optionally with a `data:` prefix.
- Exit code 0 means success with the answer printed; exit code 1 means failure.

## Environment Variables
- `CAPTCHA_VISION_MODEL` defaults to `auto/deepseek-v4.1-flash` and must support image input; `auto/hy3` must not be used because hy3 does not support image recognition.
- `CAPTCHA_GATEWAY_URL` defaults to `http://127.0.0.1:3425/v1/chat/completions`.
- `MAGPIE_GATEWAY_KEY` defaults to `magpie`.

## Options
- `--vote=K` runs K independent recognitions and takes the majority (default 1; when greater than 1, temperature 0.3 adds diversity).
- `--upscale=N` samples N times with prompts emphasizing enlarged detail (default 1), combined with vote.
- `--model=NAME` overrides the default vision model.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "script_tool",
  "name": "captcha_recognizer",
  "source_extraction_id": "9e76f6c5cee04372988709fd4f9689ee",
  "version": 1,
  "memory_type": "entities"
}
-->