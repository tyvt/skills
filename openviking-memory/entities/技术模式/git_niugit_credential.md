# niugit Credential Helper 失败
DSH Web niugit push failed when PATH lacked standard Git bin and the configured credential.helper=manager could not find git-credential-manager.exe, causing 'credential-manager is not a git command' and frequent timeouts with exit 124.

## Diagnosis
- git-credential-manager.exe was in C:/Program Files/Git/mingw64/bin/, global/system helper was manager, niugit PATH omitted that directory, and no .git-credentials existed.
- Credentials were already stored: after PATH correction, git credential fill returned gitlab.zhi.com credentials, so no user input was needed.
- For helper-missing or stuck fetch/push errors, first verify git credential fill with standard Git, then check git source (niugit vs standard Git) and helper location before asking the user.
- A temporary export PATH="/c/Program Files/Git/mingw64/bin:$PATH" made push succeed without global config changes.
- SSH key id_ed25519 existed but GitLab returned Permission denied; anonymous HTTP push was rejected with 302 to login.

## Scope and fix
- Scope was DSH Web/niubash (ops_bash); UGit and full Git terminals worked; this was an internal GitLab helper-path issue, unlike GitHub 443 timeouts, and the user required DSH Web to work without global config changes.
- On 2026-11-25, niugit's git-credential-wincred.exe was copied to C:\Users\Administrator\.dsh\dsh-ops\shells\niubash-prepared\<hash>\winuxcmd\usr\bin\git-credential-manager.exe so manager resolved; only .dsh changed.
- Verified git ls-remote and git push origin dev worked, including 87d84b0..5fb2f05; repository 苏住房防汛C端 at D:\repository\苏住房防汛C端, origin http://gitlab.zhi.com/zhi2-mobile-query-h5-c-unlimited.git, dev and origin/dev synced, current Everything up-to-date.
- Standard Git's GCM .exe copied into niubash caused local .NET exceptions/hangs; the wincred alias was stable and read gitlab.zhi.com credentials.
- Invalid approaches: ~/.niubashrc (ops_bash ignores it), GIT_CONFIG_GLOBAL=wincred alone (helper chain still stuck), and single -c credential.helper=wincred (must clear the helper chain first).

## Current state
- New sessions need no DSH Web restart because the prepared shell changed; niubash reinstall/rebuild requires rerunning the copy or maintenance script C:\Users\Administrator\.dsh\scripts\ensure-niubash-git-credential.sh (pending user confirmation because plan-gate was not saved).
- Uncommitted changes and untracked anomalies in the 防汛C端 workspace were unrelated to push.
- As of 2026-11-30, global credential.helper was permanently changed from manager to wincred; the manager alias and PATH workarounds are no longer needed, so push directly.

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "git_niugit_credential",
  "source_extraction_id": "41d340c646e04068b6134bfc5f807945",
  "version": 9,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "git_niugit_credential",
  "source_extraction_id": "41d340c646e04068b6134bfc5f807945",
  "version": 9,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "git_niugit_credential",
  "source_extraction_id": "41d340c646e04068b6134bfc5f807945",
  "version": 9,
  "memory_type": "entities"
}
-->