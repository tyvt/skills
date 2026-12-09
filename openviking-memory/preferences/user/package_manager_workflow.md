- Prefer `npm install` as the single dependency-installation method for team projects and the portal monorepo; do not require or force `bun install`.
- Keep installation single-method to avoid `bun.lock`/`package-lock` mixing, team workflow drift, and `node_modules` layout drift; the portal root had both `package-lock.json` and `bun.lock` when this was checked.
- For local dev-server runs, members with Bun may use `bun run dev`; members without Bun continue with npm/pm scripts or the Node fallback.
- `bun run` reads an existing npm-installed `node_modules` directory and `.bin` shims directly, so `bun install` is not required; if dependencies are missing and vite is not found, run `npm install` once.
- Fresh clones without `node_modules` may use either `npm install` or `bun install`; if `bun install` is used it creates `bun.lock`, which should be gitignored.
- The `bun.lock` ignore rule was checked in Product 2.0, Park Property 2.0, Su Housing G, and Suzhou Monitoring V3; `BUN_RUNTIME=1` paths such as `bun --bun run dev` depend only on the Bun runtime and are independent of installation method.
- The user's earlier requirement was Bun startup for people who have it, with team fallback to Node and changes limited to the dev server; earlier records referenced portal files `D:/repository/门户/package.json`, `D:/repository/门户/zhi2-web-admin/package.json`, `D:/repository/门户/zhi2-web-admin/README.md`, `D:/repository/门户/scripts/pm.mjs`, and `D:/repository/门户/zhi2-web-admin/scripts/vite-build.mjs`, with validation source `门户/026.md` and session `46380d5c-0a95-41db-8cf9-6ee63ac106ed`.


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "package_manager_workflow",
  "source_extraction_id": "b1cf2e9c22244fffa24714be5957cac9",
  "version": 1,
  "memory_type": "preferences"
}
-->