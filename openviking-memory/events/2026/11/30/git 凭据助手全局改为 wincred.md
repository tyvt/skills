# git 凭据助手全局改为 wincred
2026-11-30 本机 C:/Users/Administrator/.gitconfig 的 credential.helper 由 manager 永久改为 wincred（git 2.56.0.windows.4.niugit，exec-path 仅含 git-credential-wincred.exe、无 manager），因原先 manager 指向未安装的 GCM 导致推送卡住。验证 git credential fill protocol=http host=gitlab.zhi.com 在 20s 内返回 username/password 且 rc=0，不再卡住。此后同机推送无需再加 -c credential.helper=wincred，也无需补 PATH 或复制 manager.exe 别名；其他依赖 GCM 存储格式的工具若读不到旧凭据可能需重新录入一次。
# 2026-11-30 (Monday) ChatLog:
**user**: 2026-11-30 处理：本机 git credential.helper=manager 指向未安装的 GCM 导致推送卡住。已把全局 helper 永久改为 wincred，不再需要每次推送加 -c credential.helper=wincred。请记录此状态变更。
**assistant**: 已记录：2026-11-30 起，C:/Users/Administrator/.gitconfig 的 credential.helper 由 manager 永久改为 wincred（git 2.56.0.windows.4.niugit，exec-path 仅含 git-credential-wincred.exe，无 manager）。验证：git credential fill protocol=http host=gitlab.zhi.com 在 20s 内返回 username/password 且 rc=0，不再卡住。后续同机推送无需再加 -c credential.helper=wincred，也无需补 PATH/复制 manager.exe 别名。注意：其他依赖 GCM 存储格式的工具若读不到旧凭据可能需重新录入一次。

<!-- MEMORY_FIELDS
{
  "event_name": "git 凭据助手全局改为 wincred",
  "goal": "记录凭据助手变更",
  "summary": "2026-11-30 本机 C:/Users/Administrator/.gitconfig 的 credential.helper 由 manager 永久改为 wincred（git 2.56.0.windows.4.niugit，exec-path 仅含 git-credential-wincred.exe、无 manager），因原先 manager 指向未安装的 GCM 导致推送卡住。验证 git credential fill protocol=http host=gitlab.zhi.com 在 20s 内返回 username/password 且 rc=0，不再卡住。此后同机推送无需再加 -c credential.helper=wincred，也无需补 PATH 或复制 manager.exe 别名；其他依赖 GCM 存储格式的工具若读不到旧凭据可能需重新录入一次。",
  "ranges": "0-3",
  "source_extraction_id": "6a9b6def839843ebb37df1121b7e899d",
  "version": 1,
  "memory_type": "events"
}
-->