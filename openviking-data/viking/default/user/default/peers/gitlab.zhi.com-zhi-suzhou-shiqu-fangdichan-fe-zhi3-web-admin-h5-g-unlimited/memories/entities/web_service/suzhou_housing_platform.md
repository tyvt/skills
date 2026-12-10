# Suzhou Housing Platform（记录）
The Suzhou Real Estate Comprehensive Service Platform is a commercial housing web service with a captcha endpoint used for scripted login automation.

## Description
- The platform is known in Chinese as 苏州市房地产综合服务平台（商品房）.
- It is a target for automated login that solves image captchas.

## Captcha Endpoint
- The endpoint `/api/v3.0/code` returns `{ code, data: base64 image, captchaOnOff: true, uuid }`.
- The returned `data` field contains a base64 captcha image, and `uuid` identifies the same captcha challenge.
- The captcha is an arithmetic image such as `a+b=?`, and login requires the arithmetic result plus the `uuid`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "web_service",
  "name": "suzhou_housing_platform",
  "source_extraction_id": "23f5b88726b547d3ba668456ab3224a4",
  "version": 1,
  "memory_type": "entities"
}
-->