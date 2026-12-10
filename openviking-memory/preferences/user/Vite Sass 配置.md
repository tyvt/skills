---
audit_status: valid
last_checked: 2026-11-29T20:23:13+08:00
verdict_note: vite.config.js 中 api-'modern-compiler'、silenceDeprecations-['legacy-js-api'] 均命中，描述与代码一致。
---

- 倾向于在 vite.config.js 的 `css.preprocessorOptions.scss` 中配置 `api: "modern-compiler"` 和 `silenceDeprecations: ["legacy-js-api"]`，以使用新的 Sass API 并消除 `legacy-js-api` 警告

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->
