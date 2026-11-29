---
audit_status: valid
last_checked: 2026-11-29T20:23:13+08:00
verdict_note: vite.config.js 中 api-'modern-compiler'、silenceDeprecations-['legacy-js-api'] 均命中，描述与代码一致。
---
- Prefere configurar `api: "modern-compiler"` e `silenceDeprecations: ["legacy-js-api"]` em `css.preprocessorOptions.scss` do vite.config.js para usar nova API Sass e eliminar avisos `legacy-js-api`

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->