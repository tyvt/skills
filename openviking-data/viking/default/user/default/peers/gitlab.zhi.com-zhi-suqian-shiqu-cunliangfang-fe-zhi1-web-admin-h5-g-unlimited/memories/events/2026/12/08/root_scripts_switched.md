# Summary
On 2026-12-08, root `package.json:15-16` was edited from pnpm to npm: `install-dependencies` became `npm install` and `test` became `npm run --workspace=transaction build`, with the diff confirmed.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suqian-shiqu-cunliangfang-fe-zhi1-web-admin-h5-g-unlimited]**: ...`.gitignore:31` `*-lock.*` 忽略 lockfile。
17 | - 已改 `package.json:15-16`（已完成 edit，`git diff` 已确认）：`install-dependencies: "npm install"`、`test: "npm run --workspace=transaction build"`。
18 | - 技术验证（干净探针，结论可靠）：npm 10.9.2 / node v22.23.2；根级 `workspace:*` 可解析为 `file:` 软链；**子包内 `workspace:*` 触发 `EUNSUPPORTEDPROTOCOL`**（真实 `npm install` 报错已复现，debug log `C:/Users/Administrator/AppData/Local/npm-cache/_logs/2026-12-08T02_43_33_405Z-debug-0.log`）；...

<!-- MEMORY_FIELDS
{
  "event_name": "root_scripts_switched",
  "goal": "switch scripts to npm",
  "summary": "On 2026-12-08, root `package.json:15-16` was edited from pnpm to npm: `install-dependencies` became `npm install` and `test` became `npm run --workspace=transaction build`, with the diff confirmed.",
  "ranges": "13-14",
  "source_extraction_id": "b800c4036e1448798b538582e33179c0",
  "version": 1,
  "memory_type": "events"
}
-->