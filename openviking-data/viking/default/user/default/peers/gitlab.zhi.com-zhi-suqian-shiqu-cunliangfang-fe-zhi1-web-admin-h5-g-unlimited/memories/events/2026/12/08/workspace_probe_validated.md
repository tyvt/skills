# Summary
On 2026-12-08, a clean probe confirmed that root `workspace:*` can resolve to `file:` symlinks, while `*` inside a workspace member installs successfully as symlinks.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suqian-shiqu-cunliangfang-fe-zhi1-web-admin-h5-g-unlimited]**: ...18 | - 技术验证（干净探针，结论可靠）：npm 10.9.2 / node v22.23.2；根级 `workspace:*` 可解析为 `file:` 软链；**子包内 `workspace:*` 触发 `EUNSUPPORTEDPROTOCOL`**（真实 `npm install` 报错已复现，debug log `C:/Users/Administrator/AppData/Local/npm-cache/_logs/2026-12-08T02_43_33_405Z-debug-0.log`）；...
...
**user [peer=gitlab.zhi.com-zhi-suqian-shiqu-cunliangfang-fe-zhi1-web-admin-h5-g-unlimited]**: ...已定位，待步骤 1-2 修复后复验。
53 | - 干净探针：`workspace:*`→`*` 后 `npm install` EXIT=0 且 node_modules/<pkg> 为 symlink（已验证）。...

<!-- MEMORY_FIELDS
{
  "event_name": "workspace_probe_validated",
  "goal": "verify npm workaround",
  "summary": "On 2026-12-08, a clean probe confirmed that root `workspace:*` can resolve to `file:` symlinks, while `*` inside a workspace member installs successfully as symlinks.",
  "ranges": "14,28",
  "source_extraction_id": "b800c4036e1448798b538582e33179c0",
  "version": 1,
  "memory_type": "events"
}
-->