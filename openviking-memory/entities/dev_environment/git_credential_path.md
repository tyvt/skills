# Git Credential Manager PATH Fix（记录）
In the MSYS shell used for Suzhufang git operations, git fetch and push hang because the configured credential helper manager is not on PATH.

## Symptom
- Git config sets credential helper to manager (Git Credential Manager), but git-credential-manager is not on PATH in the MSYS shell.
- The helper waits for interactive input, so fetch and push hang even though the internal GitLab is reachable.

## Solution
- Test HTTP reachability first to rule out a real network outage; root HTTP responded quickly.
- Locate the GCM executable and its cached credential for gitlab.zhi.com.
- Add the GCM bin directory to PATH before running git fetch or push; fetch then succeeds with behind=0 and no rebase needed.

## 后续状态变更（2026-11-30）
- 2026-11-30 起全局 credential.helper 已由 manager 永久改为 wincred；在同机推送不再需要把 GCM bin 目录加入 PATH。

<!-- MEMORY_FIELDS
{
  "category": "dev_environment",
  "name": "git_credential_path",
  "source_extraction_id": "6a9b6def839843ebb37df1121b7e899d",
  "version": 2,
  "memory_type": "entities"
}
-->