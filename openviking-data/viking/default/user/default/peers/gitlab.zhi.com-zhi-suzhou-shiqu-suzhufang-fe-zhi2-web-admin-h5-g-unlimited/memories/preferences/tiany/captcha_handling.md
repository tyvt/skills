
- 通过 solve-captcha.mjs 使用本地 magpie 视觉网关（`http://127.0.0.1:3425/v1/chat/completions`，模型 `auto/deepseek-v4.1-flash`）对图片验证码做 OCR；不使用 `auto/hy3`，因为它无法读取图片。
- 在可能的情况下，倾向于使用 HTTP 层登录（`captcha-login.mjs`：获取验证码、识别、登录、校验 token），而不是 agent-browser 填表。
- 在需要把验证码输入到字段的 uni-app 页面上，使用 `type` 而非 `fill`，以便 v-model 响应。
- 网关密钥 `MAGPIE_GATEWAY_KEY` 默认为 `magpie`。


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