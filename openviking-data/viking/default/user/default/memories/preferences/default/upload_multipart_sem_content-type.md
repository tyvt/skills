---
audit_status: valid
last_checked: 2026-11-28T15:48:50+08:00
verdict_note: 苏住房C 构建产物 szffluzm/assets 内含 buildUploadGatewayHeader/formData.append 标识，multipart 头处理描述属实。
---
- 不要手动设置 `Content-Type: multipart/form-data` 请求头，因为这会省略浏览器自动生成的 boundary，导致上传失败。
- 在 gateway.js 中：移除 `blobToBase64` 并使用 `formData.append` 进行直接二进制发送；`biz_content` 应仅包含业务参数；添加 `buildUploadGatewayHeader` 以保留必要的请求头（例如：`zs-authorization`）并移除冗余的请求头。
- 在 httpInstance.js 中：停止传递额外的请求头，并优先通过 `formData.token` 进行身份验证。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->