# 租赁H5 request.js

`D:\repository\苏州市区租赁一件事H5\src\api\request.js` 是租赁备案 H5 的请求封装，负责 token 请求头与 401 登录态清理（2026-12-12 查证）。

## 请求处理
- `request` 的 `success` 回调仅在 `res.statusCode === 200` 且（`body.code === 200` 或 `body.code === undefined`）时 resolve：有 `body.data` 则返回它，否则返回 body。
- 401 处理：`res.statusCode === 401` 或 `body.code === 401`，且 URL 不含 `/user/login`、`/user/captcha` 时，调用 `useIdentityStore().setLogin({})` 清空登录态并 `uni.reLaunch({ url: '/pages/login/index' })`，避免登录/验证码接口自身触发死循环；随后 toast `body.msg || '请求失败'` 并 reject。
- 其他失败分支 toast `body.msg || '请求失败'` 并 reject(body)；`fail` 分支 toast `'网络异常'` 并 reject(err)。

## 附件上传
- `uploadFile({ url, filePath, formData = {}, header = {} })` 用 `uni.uploadFile`，`name: 'file'`，header 合并 `authHeader()` 与自定义 header；后端返回 `JsonResult<AppendixVo>`，`data.appendixId` 为附件主键。
- 注释注明后端 TokenConstants：header=`Authorization`、prefix=`Bearer`，与 request 一致；上传成功判定同样为 statusCode 200 且 code 200/undefined。

## 位置
- 文件属于租赁备案 H5 前端仓库，与后端 `common-gateway` 的 TokenConstants 约定保持一致。

<!-- MEMORY_FIELDS
{
  "category": "租赁H5前端",
  "name": "request_js",
  "source_extraction_id": "22254cda27f8497f9c73a47881758030",
  "version": 1,
  "memory_type": "entities"
}
-->