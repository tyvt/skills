# Suzhou Lease H5 Tailwind And Icon Migration（记录）
On 2026-12-10 the lease H5 frontend moved from an embedded Tailwind config in index.html to standalone Tailwind/PostCSS config and from Material Icons to a local AppIcon component.

## Files Created
- On 2026-12-10 `tailwind.config.js` was generated from the old embedded config by `scripts/gen-tailwind-config.cjs`; `postcss.config.js`, `src/styles/tailwind.css`, and `src/components/AppIcon.vue` were created, while `index.html`, `src/main.js`, and `src/App.vue` were updated.
- `tailwind.config.js` sets `content: ['./index.html', './src/**/*.{vue,js,ts}']`, `darkMode: 'class'`, and plugins `@tailwindcss/forms` and `@tailwindcss/container-queries`.
- Theme colors include success, on-success, success-container, warning, warning-container, field-label, and light-primary/light-secondary variants.
- Spacing tokens are `page-margin` 12px, `card-gap` 12px, `card-padding` 16px, `section` 24px, `field-row` 54px; font families use system-ui stacks and an ui-monospace stack; transition tokens are `state-change` 120ms ease-out and `surface-enter` 200ms cubic-bezier(0.2, 0, 0, 1).
- `npm install` added 33 packages and changed 1 package in 3s on 2026-12-10.

## Material Icons Replacement
- `scripts/replace-material-icons.cjs` replaced all Material Icons usages with the local `AppIcon.vue` component across 11 leaseContract pages on 2026-12-10.
- Replacements by file: stepAnnex.vue 28, addPersonInfo.vue 8, stepLeaser.vue 8, index.vue 7, stepHouseInfo.vue 6, stepTenantry.vue 6, propertyVerify.vue 5, selectIdentity.vue 4, detailLeaser.vue 2, certificate.vue 1, repeatRecord.vue 1 (each reduced to 0).
- `index.html` loads Mulish, Instrument Sans, Source Code Pro, and Material Symbols Outlined fonts and sets `caret-color: transparent` for inputs and textareas.

## Verification And Constraints
- `npm run build:h5` exited 0 on 2026-12-10 after the Tailwind setup, verified through the orchestrator.
- Earlier inline PowerShell and Node attempts to generate the config failed with a PowerShell `${...}` ParserError and a Node.js invalid-token SyntaxError before `scripts/gen-tailwind-config.cjs` succeeded.
- In this environment real command execution, builds, and repository-wide grep must go through `orchestrate {op:"full"}`; `op:"tool"` only does text processing, and shell metacharacters require command-level review with an absolute workdir.

<!-- MEMORY_FIELDS
{
  "category": "租赁H5环境",
  "name": "tailwind_setup",
  "source_extraction_id": "6aac1e20576a46b08c955bada4434e6d",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "租赁H5环境",
  "name": "tailwind_setup",
  "source_extraction_id": "6aac1e20576a46b08c955bada4434e6d",
  "version": 1,
  "memory_type": "entities"
}
-->