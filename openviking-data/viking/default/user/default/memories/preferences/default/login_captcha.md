# login captcha.md（实体记录）

- When CAPTCHA reading fails, especially for arithmetic images from 14:00-17:00, use the successful path: close the failed-login popup, immediately capture the base64 of `img[alt=验证码]`, use `read_image` visually, and fill the answer in the same attempt.
- Do not reuse the default credential reference `{{ov_privacy:default:viking://~/privacy/credential/deploy_env-fdc-v3-test-biz#/values/username}}`.


<!-- MEMORY_FIELDS
{
  "user": "default",
  "topic": "login_captcha",
  "source_extraction_id": "606edb3592324417acdd65ab0919ab89",
  "version": 1,
  "memory_type": "preferences"
}
-->