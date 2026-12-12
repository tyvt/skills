# 租赁合同附件上传前端请求层与实施
story1546 C端 H5 附件上传的前端请求层现状与 2026-12-11 实施改造。

## 请求层现状
- `.env` 中 `VITE_BASE_API` 为空，`src/api/request.js:6` `BASE_URL=import.meta.env.VITE_BASE_API`，改造前 request.js 不挂 token（identity store 有 token 但请求未用）
- `src/api/leaseContract.js` 改造前无 uploadFile 封装；`src/stores/attachment.js` 的 files 元素当前仅 `{path}`，`toIds()` 取 `f.id||f.uuid`——上传后须把 `AppendixVo.id` 写入 files 元素才能随 `LeaseContractSaveDto.attachmentList` 提交
- 用户 2026-12-11 选"用这个端点接入（推荐）"：接 `/file/appendix/upload`，busCode=zlhtba，appendixConfigId 按配置码查
- 静态文案复查 clean：`src/pages/leaseContract/*.vue` grep 张三/李四/王五/测试/demo/示例/某某/花园/小区*栋无匹配，前端无硬编码 demo 假姓名/假地址

## 已实施改造（2026-12-11）
- `src/api/request.js` 加 token 注入（读 `identity.token`，identity.js 脱敏 token 行未改）+ `uploadFile` 封装
- 新建 `src/api/appendix.js`
- `src/pages/leaseContract/stepAnnex.vue` 加 appendix import、上传中禁用、真上传写 appendixId、失败回滚

## 关联记录
- 后端接口与配置见 `appendix_upload_backend`；附件提交页与存储约定见 `附件提交页与附件存储`。


<!-- MEMORY_FIELDS
{
  "category": "租赁H5前端实现",
  "name": "appendix_upload_frontend",
  "source_extraction_id": "bc6cca1039d6453bb031d86701d4a66d",
  "version": 1,
  "memory_type": "entities"
}
-->