# Summary
On 2026-12-08, the env file at worktrees/bug7346-readcount/env was inspected showing spaces around '=' for all six variables and quotes for five values, then rewritten to 17 LF lines without those spaces or quotes; VITE_APP_BASE_API became 8 characters as api/v2.0 and VITE_APP_EXPAND_ENCRYPT_PRIVATE_KEY remained 1624 characters.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
'VITE_APP_BASE_API' vlen=10 SPACE_BEFORE_EQ,SPACE_AFTER_EQ,QUOTED
'VITE_APP_PROXY_ADDRESS' vlen=71 SPACE_BEFORE_EQ,SPACE_AFTER_EQ,QUOTED
'VITE_APP_H5_ADDRESS' vlen=23 SPACE_BEFORE_EQ,SPACE_AFTER_EQ,QUOTED
'VITE_APP_CITY_NAME' vlen=5 SPACE_BEFORE_EQ,SPACE_AFTER_EQ,QUOTED
'VITE_APP_PROJECT_EXCLUDE_LIST' vlen=56 SPACE_BEFORE_EQ,SPACE_AFTER_EQ,QUOTED
'VITE_APP_EXPAND_ENCRYPT_PRIVATE_KEY' vlen=1624 SPACE_BEFORE_EQ,SPACE_AFTER_EQ
--- worktree dist ---
module-main files ['module-main-BLHsQCGY.js']
module-main-BLHsQCGY.js baseURL ['undefined'] RSA 0

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: 确认根因：6 个变量全是 `KEY = 'value'`（等号前后空格 + 引号），worktree 产物 `baseURL:"undefined"`、RSA key 缺失；主检出 dist 的 key 长度 1624 与 .env 值一致。现在规范化 .env 格式（去空格/引号、LF）。
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
WROTE 17 lines
'VITE_APP_BASE_API' vlen=8 OK
'VITE_APP_PROXY_ADDRESS' vlen=69 OK
'VITE_APP_H5_ADDRESS' vlen=21 OK
'VITE_APP_CITY_NAME' vlen=3 OK
'VITE_APP_PROJECT_EXCLUDE_LIST' vlen=54 OK
'VITE_APP_EXPAND_ENCRYPT_PRIVATE_KEY' vlen=1624 OK

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "env_file_normalized",
  "goal": "Normalize env file",
  "summary": "On 2026-12-08, the env file at worktrees/bug7346-readcount/env was inspected showing spaces around '=' for all six variables and quotes for five values, then rewritten to 17 LF lines without those spaces or quotes; VITE_APP_BASE_API became 8 characters as api/v2.0 and VITE_APP_EXPAND_ENCRYPT_PRIVATE_KEY remained 1624 characters.",
  "ranges": "17-25",
  "source_extraction_id": "50bf77b1717f4eb397f0b6295e3f6e55",
  "version": 1,
  "memory_type": "events"
}
-->