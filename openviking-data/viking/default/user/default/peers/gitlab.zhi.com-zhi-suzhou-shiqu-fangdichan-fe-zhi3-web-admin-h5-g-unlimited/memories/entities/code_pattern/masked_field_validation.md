
# 脱敏字段校验
zhi3-web-admin 中处理后端值已用星号脱敏的表单字段的约定。

## 约定
- 含 `*` 的字段值视为已脱敏，对其跳过严格正则校验。
- 这可避免 API 返回诸如 `136****5155` 的脱敏值时保存被阻断。

## 代码证据
- `zhi2-web-admin/src/formatters/index.js:17` 对含 `*` 的值原样返回，视为已脱敏。
- `zhi2-web-admin/src/utils/maskPersonName.js:11` 对含 `*` 的值原样返回，视为后端已脱敏。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "code_pattern",
  "name": "masked_field_validation",
  "source_extraction_id": "c7e99ea4e51d4eecbc2c6b19863c8ed3",
  "version": 1,
  "memory_type": "entities"
}
-->