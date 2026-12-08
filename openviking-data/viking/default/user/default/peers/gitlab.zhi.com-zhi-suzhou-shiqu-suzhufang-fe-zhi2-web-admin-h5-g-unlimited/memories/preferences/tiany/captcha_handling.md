- Uses the local magpie vision gateway (`http://127.0.0.1:3425/v1/chat/completions`, model `auto/deepseek-v4.1-flash`) through `solve-captcha.mjs` to OCR image captchas; avoids `auto/hy3` because it cannot read images.
- Prefers HTTP-level login via `captcha-login.mjs` (fetch captcha, recognize, login, verify token) over agent-browser form filling when possible.
- On uni-app pages that need a captcha typed into a field, uses `type` rather than `fill` so v-model reacts.
- The gateway key `MAGPIE_GATEWAY_KEY` defaults to `magpie`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "user": "tiany",
  "topic": "captcha_handling",
  "source_extraction_id": "56b476afd81847f5bfbcc4e007039af5",
  "version": 1,
  "memory_type": "preferences"
}
-->