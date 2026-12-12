# 产权核验页占位符样式（property_verify_placeholder）
围绕 `D:\repository\苏州市区租赁一件事H5\src\pages\leaseContract\propertyVerify.vue` 的产权信息表单占位符与样式调查（2026-12-10 至 2026-12-11）。

## 表单字段与占位符
- `产权信息` 卡片含 `行政区域`、`产权证类型` 选择器，以及绑定 `form.certNo`、`form.ownerName`、`form.ownerIdNo` 的输入框。
- 占位符文本：`请输入产权证书编号`、`请输入产权人姓名`、`请输入18位身份证号`。
- 截图证据：`C:\Users\Administrator\AppData\Local\Temp\propverify-placeholder-20261210-175500.png`，1256x928 PNG，41429 字节。
- 2026-12-11：`placeholderStyle` 为 `color:#5B606E`（第 14 行），通过 `:placeholder-style` 绑定到第 88、92、96 行三个输入框。
- 2026-12-11：`certNo`、`ownerName` 用 `font-body text-body-md`，`ownerIdNo` 用 `font-mono text-mono-md`；三者均用 `field-row-input`、右对齐、透明无边框。

## 计算 DOM 状态（2026-12-10）
- 三个占位符元素：宽 210、高 20、opacity 1、字号 14px、color/fill 为 rgb(91, 96, 110)、parentTag DIV、transform none、phZ auto、输入文字 rgb(24, 27, 35)、输入值为空。
- 位置：产权证号 x=584 y=392.5，产权人姓名 x=584 y=446.5，身份证号 x=584 y=500.5。
- CSS 检索在 `node_modules/@dcloudio/uni-h5/style/vapor/input.css` 与 `node_modules/@dcloudio/uni-h5/style/input.css` 均命中 `.uni-input-placeholder`。

## Uni App 与项目样式
- `input.css`：`.uni-input-placeholder { color: #757575; }`；暗色模式 `uni-input` 与 `div:where([uni-input])` 用 `#ffffff` 文字配 `#3b3b3b` 背景。
- `vapor/input.css`：`.uni-input-placeholder` 为 `position: absolute`、`top: auto !important`、`left: 0`、`color: gray`、`overflow: hidden`、`pointer-events: none`、`line-height: inherit`，并设 `#808080`、暗色 `#5f5f5f`、`text-overflow: clip`、`white-space: pre`、`word-break: keep-all`。
- 2026-12-11 确认：H5 中 uni-app 把占位符渲染在 `.uni-input-placeholder` 节点、原生 `::placeholder` 常为空，只写 `::placeholder` 无效，需同时覆盖两类选择器。
- 2026-12-11：`src/App.vue` 全局强制 `input::placeholder`、`.uni-input-input::placeholder`、`uni-input input::placeholder`、`.uni-input-placeholder`、`uni-input .uni-input-placeholder` 为 `color: #5b606e !important`、`opacity: 1 !important`，并把 `.uni-input-input`/`uni-input .uni-input-input` 背景设为透明；另统一设置 `font-size: 14px !important`、`line-height: 20px !important`、`font-weight: 400 !important`、`font-family: system-ui, -apple-system, BlinkMacSystemFont, "Segoe UI", sans-serif !important`。
- 2026-12-11：`propertyVerify.vue` 局部 CSS（141-153 行）把 `:deep(input.field-row-input)::placeholder` 与 `:deep(.uni-input-input)::placeholder` 设为 `color: #5b606e; opacity: 1`，`:deep(.uni-input-placeholder)` 设为 `color: #5b606e !important; opacity: 1 !important`，`:deep(.uni-input-input)` 设为 `background: transparent !important; background-color: transparent !important`。
- 2026-12-11：`tailwind.config.js` 定义 `light-outline` 为 `#5B606E`、`field-label` 为 `#999999`；body/label 字体族为 `system-ui`、`-apple-system`、`BlinkMacSystemFont`、`"Segoe UI"`、`sans-serif`，mono 含 `ui-monospace`、`SFMono-Regular`、`Menlo`、`Consolas`。

<!-- MEMORY_FIELDS
{
  "category": "codebase",
  "name": "property_verify_placeholder",
  "source_extraction_id": "9160aad77e854404b0fa044966d4500f",
  "version": 4,
  "memory_type": "entities"
}
-->