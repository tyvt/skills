---
decision_id: suzhufang-spawn-sync-shell-false
source_repo: 苏住房G
commit_sha: 4af9b6c46246da4cc64d2b0e04489c69dfa15210
created: 2026-12-10T11:10:00+08:00
audit_status: valid
last_checked: 2026-12-10T15:17:54+08:00
verdict_note: 抽检-具体file-line证据核对一致(spot-check SysMsgVo无readFlag/flood-token-v1@request.ts-208等),无隐私泄露/测试垃圾/幻觉
---
# sprite 生成禁用 shell:true（execPath 含空格）

在 `scripts/pm.mjs` 调用 `spawnSync` 执行 `generate-sprite.js` 时，必须用 `shell: false`，并以 `process.execPath` 作可执行文件、参数用数组传入，不能开启 shell。

## 为什么
- `process.execPath` 通常是 `C:\Program Files\nodejs\node.exe`（路径含空格）。开启 `shell: true` 后 cmd.exe 会按空格切分命令行，把路径截成 `C:\Program` 直接报错。
- 由 Node 自己以数组参数处理引号，跨平台且不受路径空格影响；同时保留 `stdio: 'inherit'` 便于调试生成过程。

## 证据
- 提交 `4af9b6c`（fix(pm): 修复生成图标 sprite 时路径空格问题）：commit body 与 `scripts/pm.mjs:160` 注释一致。
- 文件：`scripts/pm.mjs` 的 `dev` 任务分支。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->