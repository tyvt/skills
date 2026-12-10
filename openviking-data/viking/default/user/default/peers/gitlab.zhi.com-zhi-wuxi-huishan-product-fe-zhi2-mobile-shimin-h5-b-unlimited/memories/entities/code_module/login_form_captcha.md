# login form captcha（实体记录）


# login_form_captcha
登录表单验证码组件处理物业手持 H5 登录页的图形验证码刷新与校验输入。

## ImgCode 组件
- `src/components/ImgCode/index.vue` 导入 `getPicture`，在刷新时调用它，触发 `update:modelValue`、`getCode`、`enabled-change` 和 `confirm`，`placeholder` 默认为 `请输入图形验证码`、`maxlength` 默认为 8，加载时显示 `加载中`，无图片时显示 `点击刷新`。
- 登录表单将 `captchaEnabled` 初始化为 true。

## 验证码 API
- 2026-12-07，`GET /v2.0/code` 经 nginx/1.27.0 返回 HTTP 200，带 `x-proxy-url: http://172.10.1.2:8080/v2.0/code`，JSON 中 `code` 为 200、`msg` 为 `操作成功`、`captchaOnOff` 为 true；验证码图片和 uuid 值是瞬时的。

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