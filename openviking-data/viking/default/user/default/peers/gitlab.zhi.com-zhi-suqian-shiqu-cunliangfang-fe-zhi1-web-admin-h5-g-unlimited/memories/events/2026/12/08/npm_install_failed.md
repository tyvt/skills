# Summary
On 2026-12-08, a real npm install in the repository failed with EXIT=1 and `EUNSUPPORTEDPROTOCOL` because `workspace:*` appeared in `apps/transaction/package.json` dependencies; the debug log was `C:/Users/Administrator/AppData/Local/npm-cache/_logs/2026-12-08T02_43_33_405Z-debug-0.log`.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suqian-shiqu-cunliangfang-fe-zhi1-web-admin-h5-g-unlimited]**: ...18 | - 技术验证（干净探针，结论可靠）：npm 10.9.2 / node v22.23.2；根级 `workspace:*` 可解析为 `file:` 软链；**子包内 `workspace:*` 触发 `EUNSUPPORTEDPROTOCOL`**（真实 `npm install` 报错已复现，debug log `C:/Users/Administrator/AppData/Local/npm-cache/_logs/2026-12-08T02_43_33_405Z-debug-0.log`）；...
...
**user [peer=gitlab.zhi.com-zhi-suqian-shiqu-cunliangfang-fe-zhi1-web-admin-h5-g-unlimited]**: ...49 | - 工作目录：`D:\\repository\\宿迁交易平台G`，分支 main，基线 HEAD `d9ba75c`。
50 |
51 | ## 验证状态
52 | - `npm install`（真实仓库）：**失败**，EXIT=1，`EUNSUPPORTEDPROTOCOL`，根因 apps/transaction 子包内 `workspace:*`；已定位，待步骤 1-2 修复后复验。
53 | - 干净探针：`workspace:*`→`*` 后 `npm install` EXIT=0 且 node_modules/<pkg> 为 symlink（已验证）。...

<!-- MEMORY_FIELDS
{
  "event_name": "npm_install_failed",
  "goal": "diagnose install failure",
  "summary": "On 2026-12-08, a real npm install in the repository failed with EXIT=1 and `EUNSUPPORTEDPROTOCOL` because `workspace:*` appeared in `apps/transaction/package.json` dependencies; the debug log was `C:/Users/Administrator/AppData/Local/npm-cache/_logs/2026-12-08T02_43_33_405Z-debug-0.log`.",
  "ranges": "14,27-28",
  "source_extraction_id": "b800c4036e1448798b538582e33179c0",
  "version": 1,
  "memory_type": "events"
}
-->