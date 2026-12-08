# Summary
On 2026-12-08, running the focused remote-mapping regression test in the Suzhou flood-control C-end project failed at startup with ERR_PACKAGE_PATH_NOT_EXPORTED because vitest 5.0.5 imported './module-runner', which is not exported by vite; this was a pre-existing vitest/vite incompatibility, and the TypeScript build passed.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]

⎯⎯⎯⎯⎯⎯⎯ Startup Error ⎯⎯⎯⎯⎯⎯⎯⎯
Error [ERR_PACKAGE_PATH_NOT_EXPORTED]: Package subpath './module-runner' is not defined by "exports" in D:\repository\苏住房防汛C端\node_modules\.bun\vitest@5.0.5+6d2f778b112399d2\node_modules\vite\package.json imported from D:\repository\苏住房防汛C端\node_modules\.bun\vitest@5.0.5+6d2f778b112399d2\node_modules\vitest\dist\chunks\index.1TqnEahn.js
    at exportsNotFound (node:internal/modules/esm/resolve:314:10)
    at packageExportsResolve (node:internal/modules/esm/resolve:661:9)
    at packageResolve (node:internal/modules/esm/resolve:774:12)
    at moduleResolve (node:internal/modules/esm/resolve:855:18)
    at defaultResolve (node:internal/modules/esm/resolve:985:11)
    at #cachedDefaultResolve (node:internal/modules/esm/loader:747:20)
    at ModuleLoader.resolve (node:internal/modules/esm/loader:724:38)
    at ModuleLoader.getModuleJobForImport (node:internal/modules/esm/loader:320:38)
    at ModuleJob._link (node:internal/modules/esm/module_job:182:49) {
  code: 'ERR_PACKAGE_PATH_NOT_EXPORTED'
}

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: The test can't run due to a pre-existing vitest↔vite incompatibility (same as history). The build (TypeScript) passes. Let me make one more careful attempt at the browser with clean process state and Windows-style paths.

<!-- MEMORY_FIELDS
{
  "event_name": "vitest_vite_incompatibility",
  "goal": "Run focused regression test",
  "summary": "On 2026-12-08, running the focused remote-mapping regression test in the Suzhou flood-control C-end project failed at startup with ERR_PACKAGE_PATH_NOT_EXPORTED because vitest 5.0.5 imported './module-runner', which is not exported by vite; this was a pre-existing vitest/vite incompatibility, and the TypeScript build passed.",
  "ranges": "3-12",
  "source_extraction_id": "b238477b5a094919b9949dff7869c35f",
  "version": 1,
  "memory_type": "events"
}
-->