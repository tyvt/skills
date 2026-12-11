# 数智页像素级 E2E
使用 `playwright.shuzhi.config.ts` 对本地参考 HTML 与 nginx 上 uni-app H5 数智页做元素截图与逐像素对比。

## 用途与站点
- 配合 `tests/e2e/shuzhi-visual.spec.ts` 与 `tests/e2e/shuzhi-permission.spec.ts`，把本地静态参考稿「数智分析.html」（file://）的 `<main>` 与 nginx 8095 上 uni-app H5 数智页注入的 `<main class="shuzhi-main">` 做元素截图与逐像素对比，要求 100% 还原，并补充结构、几何和关键文本断言。
- 站点由本地 nginx 8095 提供，baseURL 指向它；不启动任何 webServer / dev server。

## 视口与浏览器
- viewport 为 390×844，deviceScaleFactor=1；基准截图是 dsf=1，绝不能用 2。
- Playwright 1.64.1 默认浏览器路径不存在，必须写死 Chromium executablePath，可用环境变量 `PLAYWRIGHT_CHROMIUM_EXECUTABLE` 覆盖。
- 默认 executablePath 为 `C:/Users/Administrator/AppData/Local/ms-playwright/chromium-1243/chrome-win64/chrome.exe`。

## 配置
- `baseURL` 为 `process.env.E2E_BASE_URL || 'http://127.0.0.1:8095'`。
- `testDir` 为 `./tests/e2e`，`testMatch` 包含 `**/shuzhi-visual.spec.ts` 与 `**/shuzhi-permission.spec.ts`。
- `fullyParallel: false`、`workers: 1`、`timeout: 120_000`、`expect.timeout: 30_000`、`reporter: [['line']]`。
- `use` 设置 `launchOptions.executablePath`、`actionTimeout: 30_000`、`navigationTimeout: 45_000`、`trace: 'retain-on-failure'`、`screenshot: 'only-on-failure'`、`video: 'off'`。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "shuzhi_visual_e2e",
  "source_extraction_id": "90dab15087d2489ababfb0a53b711dad",
  "version": 1,
  "memory_type": "entities"
}
-->