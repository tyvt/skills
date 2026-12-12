# Suzhou Lease H5 Tailwind 与图标迁移记录
2026-12-10 租赁 H5 前端从 index.html 内嵌 Tailwind 配置迁移到独立 Tailwind/PostCSS 配置，并从 Material Icons 迁移到本地 AppIcon 组件。

## 创建文件
- 2026-12-10 `tailwind.config.js` 由 `scripts/gen-tailwind-config.cjs` 从旧内嵌配置生成；同时创建 `postcss.config.js`、`src/styles/tailwind.css`、`src/components/AppIcon.vue`，并更新 `index.html`、`src/main.js`、`src/App.vue`。
- `tailwind.config.js` 的 `content` 为 `['./index.html', './src/**/*.{vue,js,ts}']`，`darkMode: 'class'`，插件包含 `@tailwindcss/forms` 和 `@tailwindcss/container-queries`。
- 主题色包括 success、on-success、success-container、warning、warning-container、field-label 以及 light-primary/light-secondary 变体。
- 间距 token 为 `page-margin` 12px、`card-gap` 12px、`card-padding` 16px、`section` 24px、`field-row` 54px；字体族使用 system-ui 栈和 ui-monospace 栈；过渡 token 为 `state-change` 120ms ease-out 与 `surface-enter` 200ms cubic-bezier(0.2, 0, 0, 1)。
- 2026-12-10 `npm install` 新增 33 个包、改动 1 个包，用时 3 秒。

## Material Icons 替换
- 2026-12-10 `scripts/replace-material-icons.cjs` 在 11 个 leaseContract 页面把全部 Material Icons 用法替换为本地 `AppIcon.vue` 组件。
- 按文件替换数：stepAnnex.vue 28、addPersonInfo.vue 8、stepLeaser.vue 8、index.vue 7、stepHouseInfo.vue 6、stepTenantry.vue 6、propertyVerify.vue 5、selectIdentity.vue 4、detailLeaser.vue 2、certificate.vue 1、repeatRecord.vue 1（各文件均降为 0）。
- `index.html` 加载 Mulish、Instrument Sans、Source Code Pro、Material Symbols Outlined 字体，并为 input 和 textarea 设置 `caret-color: transparent`。

## 验证与约束
- 2026-12-10 Tailwind 配置完成后，`npm run build:h5` 退出码为 0，验证通过 orchestrator。
- 早前内联 PowerShell 和 Node 生成配置失败，分别出现 PowerShell `${...}` ParserError 与 Node.js invalid-token SyntaxError；随后 `scripts/gen-tailwind-config.cjs` 成功。
- 本环境真实命令执行、构建和仓库级 grep 必须走 `orchestrate {op:"full"}`；`op:"tool"` 仅做文本处理；shell 元字符需要命令级审查并使用绝对 workdir。

<!-- MEMORY_FIELDS
{
  "category": "租赁H5环境",
  "name": "tailwind_setup",
  "source_extraction_id": "7eee50336c694f74827ad8409414bd3a",
  "version": 2,
  "memory_type": "entities"
}
-->