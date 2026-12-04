# 无锡锡山市民端 H5（zhi0-mobile-shimin-h5-c-unlimited）
无锡锡山 C 端手持 H5 项目，分支 `main-feature-v2`，代码同时含 V0（`src/pages_owner/`）与 V2（`src/pages_ownerV2/`）两套页面。

## 接口与目录
- C 端 V0 开发域名 `http://unlimited.c.h5.shimin.mobile.v0.wuguan.xishan.wuxi.dev.zhi.com`。
- V0 文件上传接口 `/version/1/app/FileUpload` 返回 405；V2 文件上传接口为 `/api/v2.0/file/file/upload`。
- 签字组件：V2 在 `src/pages_ownerV2/decision/components/StepSign.vue`，V0 在 `@/pages_owner/decision/components/StepSign.vue`（走 `@/apiV1/auth`）。
- V2 选举表单 `src/pages_ownerV2/elect/form.vue` 与兄弟页 `src/pages_ownerV2/decision/form.vue` 同构。

## 工程约定
- 独立仓库，无 submodule；未配置 ESLint，`npm run build` 为主要检查且需 exit 0（2026-12-03 确认）。
- 2026-12-03 bug7248 提交 `15f7056`（`main-feature-v2`），修复 V2 选举签字误用 V0 上传接口。

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "zhi0_mobile_shimin",
  "source_extraction_id": "d234d43e74c6497a920facf80c9bfa1c",
  "version": 1,
  "memory_type": "entities"
}
-->