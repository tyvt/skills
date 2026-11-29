---
audit_status: invalid
last_checked: 2026-11-29T19:19:21+08:00
verdict_note: buildUploadGatewayHeader与blobToBase64源码0命中（仅dump），gateway.js仅见multipart/form-data，关键改动不可核验
---
- 不要手动设置 `Content-Type: multipart/form-data` 请求头，因为这会省略浏览器自动生成的 boundary，导致上传失败。
- 在 gateway.js 中：移除 `blobToBase64` 并使用 `formData.append` 进行直接二进制发送；`biz_content` 应仅包含业务参数；添加 `buildUploadGatewayHeader` 以保留必要的请求头（例如：`zs-authorization`）并移除冗余的请求头。
- 在 httpInstance.js 中：停止传递额外的请求头，并优先通过 `formData.token` 进行身份验证。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->