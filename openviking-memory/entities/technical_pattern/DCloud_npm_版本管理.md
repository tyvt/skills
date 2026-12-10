# DCloud npm 版本管理
这是在从 npm 解析 DCloud 的 uni-app 工具链最新稳定版本时一个可复用的易踩坑点。

## 版本事实
- @dcloudio/vite-plugin-uni 的 npm `latest` 标签返回 3.0.0-alpha-3000020210521001，这是一个 2021 年的 alpha 版本，且不再维护。
- DCloud 真正的稳定版本使用带日期戳的版本号，例如 3.0.0-30xxx，因此不能将 `latest` 标签视为稳定版本。
- 要查找当前稳定版本，应检查完整版本列表，而不是依赖 `latest` 标签。

## 兼容性检查
- 版本兼容性取决于 DCloud 的三件套：uni-app、vite-plugin-uni 和 vite，以及匹配的 Vue 版本。
- 过时的 2021 alpha 声明了对 vite ^2.3.0 和 @vue/* ^3.1.0-beta.3 的 peerDependencies，这对当前稳定版本来说已经过时。

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "dcloud_npm_versioning",
  "source_extraction_id": "dfb7d57034304d24adb731b3f72e453e",
  "version": 1,
  "memory_type": "entities"
}
-->