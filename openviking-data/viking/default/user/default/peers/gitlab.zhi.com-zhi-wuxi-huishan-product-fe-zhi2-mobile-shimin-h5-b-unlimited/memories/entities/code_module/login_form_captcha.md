# login_form_captcha
The login form captcha components handle image-code refresh and validation input for the property handheld H5 login page.

## ImgCode Component
- `src/components/ImgCode/index.vue` imports `getPicture`, calls it during refresh, emits `update:modelValue`, `getCode`, `enabled-change`, and `confirm`, defaults `placeholder` to `请输入图形验证码` and `maxlength` to 8, and shows `加载中` while loading or `点击刷新` when no image is present.
- The login form initializes `captchaEnabled` to true.

## Captcha API
- On 2026-12-07, `GET /v2.0/code` returned HTTP 200 through nginx/1.27.0 with `x-proxy-url: http://172.10.1.2:8080/v2.0/code` and JSON `code` 200, `msg` `操作成功`, and `captchaOnOff` true; captcha image and uuid values were transient.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "code_module",
  "name": "login_form_captcha",
  "source_extraction_id": "7f476dadfb494d329dedc6613a546cdb",
  "version": 1,
  "memory_type": "entities"
}
-->