# 记录 Uni CLI --outDir only valid for build（记录）

---
audit_status: valid
last_checked: 2026-11-29T16:47:09+08:00
verdict_note: 苏住房C zhi2-mobile-shimin/package.json 实机同时含 'uni -p mp-weixin' 与 '--outDir'，符合 dev 去参、build 保留的结论。
---
# Uni CLI --outDir only valid for build
`uni` CLI `--outDir` only works with `uni build`; dev raises Unknown option error.

## Behavior
- `uni` CLI `--outDir` only effective in `uni build`
- `dev` passing `--outDir` reports `Unknown option --outDir`
- `package.json` `dev` script removed `--outDir` (keep `uni -p mp-weixin`), `build` keeps; custom dev output via `vite.config.ts` `build.outDir`

## Verification
- Evidence: src=苏住房C/076.md
- Files: d:\repository\苏住房C\zhi2-mobile-shimin\package.json ; d:\repository\苏住房C\package.json ; d:\repository\苏住房C\zhi2-mobile-shimin\vite.config.ts ; d:\repository\苏住房C\node_modules\@dcloudio\vite-plugin-uni\dist\cli\index.js ; package.json ; vite.config.ts
- Source session: 3541fbbe-c057-47a6-9bce-5cea5500bd20; baseline: none

## 验证与归属
- 所属项目：苏住房C
- 验证证据：extracted source=cursor project=苏住房C
- 来源会话：3541fbbe-c057-47a6-9bce-5cea5500bd20

<!-- MEMORY_FIELDS
{
  "category": "su_housing_c",
  "name": "uni_cli_outdir",
  "source_extraction_id": "356d1858e539467da8dfffd82a8f6bf9",
  "version": 1,
  "memory_type": "entities"
}
-->