# uni-app H5 子路径 base 修复
Shimin H5 应用（Su Zhufang，`shimin-h5`）在 `https://szf.szzfcjj.cn/shimin/` 子路径部署下失败，因为构建后的 `index.html` shell 资源使用了域名根目录绝对路径；在 `src/manifest.json` 中添加 `h5.router.base: "./"` 后修复。

## 根本原因
- 页面在 `/shimin/` 加载，但 shell 资源请求 `https://szf.szzfcjj.cn/assets/uni.*.css`（缺少 `/shimin/` 前缀），导致 404
- 构建后的 `index.html` 会将 `<link href="/assets/...">`、`<script src="/js/...">`、`<link href="/css/...">` 输出为根绝对路径，在子路径下会 404，并使页面卡在加载动画上
- 之前 JS 层面的 `resolveAssetUrl` 相对路径重写从未执行，因为页面在 JS 运行之前就已经挂掉
- 已部署的 build-commit `dbee504`（当前版本，并非旧版本）否定了 `UNI_H5_BASE='./'` 被注入构建流水线的说法
- uni 插件从 `manifest.json -> h5.router.base`（`config/index.js`）解析 base；`src/manifest.json:8` 中没有 `router.base`，因此默认值为空并生成了绝对路径

## 修复
- 在 `src/manifest.json:8` 的 `h5` 节点中添加了 `router.base: "./"`
- 未更改 `vite.config.ts`（交接说明中声明 `base:''` 不在范围内）、dev proxy 或 MP 分支
- 已验证 `base='./'` 会使构建后的 HTML 输出 `./assets`、`./js`、`./css`，这些路径在 `/shimin/` 下可以正确解析

## 验证与提交
- 重新构建通过；在 `http://127.0.0.1:8199/shimin/` 的临时静态服务器上进行真机截图（本地 nginx 只提供根目录服务），显示登录页面渲染正常、所有静态资源返回 200、没有加载卡住
- `/shimin/api/v2.0/*` 出现 404 是因为临时服务器没有 API proxy（环境限制）；favicon 404 是此前就存在的问题
- 提交 `dbee504..d4408d3` 已推送到 `main-suzhufang`，仅包含 `src/manifest.json`
- 待处理：线上 build-commit 仍是 `dbee504`；CI/deploy 必须先拉取 `d4408d3` 并重新部署，线上 `/shimin/` 才会生效

<!-- MEMORY_FIELDS
{
  "category": "bug_fix",
  "name": "subpath_base_fix",
  "source_extraction_id": "2c34655a46e741af83e31fcdc4ab1241",
  "version": 1,
  "memory_type": "entities"
}
-->