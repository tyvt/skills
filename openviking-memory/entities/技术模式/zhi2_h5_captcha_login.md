# 苏住房防汛C端H5图形验证码登录流程
苏住房防汛C端H5 在真实接口短信/图形验证码登录中的验证码获取、三重校验和图片判读要点。

## 强制验证码流程
- portal/appLogin/captcha 返回 uuid + 4 位图片，页面挂载即拉取且强制图形验证码。
- 后续依次传 phone、证件号后几位（idNumberSuffix）和 SMS 验证码。
- 登录为短信三重校验；用户曾提供 SMS 码 123456，但缺 phone 与 idNumberSuffix 无法登录，原无头表单流程无法拿 token，助手无法直接拉真实数据。

## 验证码判读
- 2026-11-24 图形验证码仍强制，算式示例为「9-0=?」(9)、「7+6=?」(13)、「4+5=?」(9)。
- 图片常较小模糊，需裁剪放大精读。


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "zhi2_h5_captcha_login",
  "source_extraction_id": "89f3eedec5ed47c1a1896b089223549b",
  "version": 11,
  "memory_type": "entities"
}
-->