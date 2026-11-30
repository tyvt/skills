# Summary
2026-11-30，执行 git push origin main 时 GitHub 连接被重置；ls-remote、curl 访问 GitHub 同样失败，而 baidu/gitee 可达，配置的本地代理 127.0.0.1:7890 未监听，判定为环境网络阻止推送；需网络恢复后执行 cd D:/repository/skills && git push origin main 补推。
# 2026-11-30 (Monday) ChatLog:
**user [peer=github.com-tyvt-skills]**: 我最近抽查了所有openviking记忆，我希望清理里面无效的记忆，把相关的原始记录也清理了，然后同步到skills里面的对应目录也要清理干净。
...
**assistant [peer=github.com-tyvt-skills]**: Set equality confirmed (0 differences after CRLF normalization). Committing and pushing now.
**assistant [peer=github.com-tyvt-skills]**: Commit succeeded, but push failed with a connection reset (network, not a git logic error). Let me diagnose connectivity with a different command form before retrying.
**assistant [peer=github.com-tyvt-skills]**: GitHub is unreachable from this environment (both `push` and `ls-remote` reset). Let me check whether a proxy is configured or whether this is a general network outage.
**assistant [peer=github.com-tyvt-skills]**: All GitHub access paths reset (git push, ls-remote, curl), no git/env proxy set. Let me check the system proxy and whether this is GitHub-specific before deciding how to proceed.
**assistant [peer=github.com-tyvt-skills]**: General internet works, GitHub doesn't — but there's a local proxy at `127.0.0.1:7890` (currently disabled in system settings). Let me test if that proxy is running and can reach GitHub.
**assistant [peer=github.com-tyvt-skills]**: All GitHub paths are reset and the configured proxy isn't running — the push is blocked by the environment's network, not by git state. Let me do one quick check for an alternate local proxy before concluding.
**assistant [peer=github.com-tyvt-skills]**: No proxy is running and GitHub is unreachable from this environment. The push cannot complete here. Let me do a final state check and close out.
**assistant [peer=github.com-tyvt-skills]**: 清理已完成本地全部动作；**push 因环境网络无法访问 GitHub 而卡住**，需要你在网络恢复后执行一条命令补推。

## 结果

- **删除范围**：1017 条 `audit_status: invalid` 记忆，`ov rm` 逐条删除（1017/1017 成功，0 失败）。
- **三处校验**：运行时、`openviking-memory/`、`openviking-data/` 的 invalid 计数均为 **0**；有效记忆数未减少（5660 前后一致）；`ov health` 为 Connected/Healthy。
- **skills 镜像**：按白名单精确删除，两处各 1017（合计 2034），暂存集合与白名单集合相等（0 差异），无误删。
- **备份**：项目外 `C:\Users\Administrator\.dsh\cache\memory-audit\backup-20261130-084853\`，含 1017 个 .md 与 `manifest.json`（URI↔相对路径↔sha256），可恢复。
- **提交**：本地已生成 commit `284110e17 chore: purge 1017 invalid OpenViking memories from skills mirrors`。

## 两点需你知道

1. **push 失败**：`git push origin main` 报 `Connection was reset`；`ls-remote`、curl 直连 GitHub 同样失败，但 baidu/gitee 可达、本地无运行中的代理（配置的 127.0.0.1:7890 未监听）。网络恢复后执行：
   ```
   cd D:/repository/skills && git push origin main
   ```
   （本地 HEAD 比 `origin/main` 领先 1 个 commit，已暂存区为空、镜像目录干净。）

2. **dry-run 拦截了一个越界风险**：快照脚本会连带 purge 掉镜像里 29 个（`openviking-data`）/ 3 个（`openviking-memory`）非白名单文件——27 个生成的 `.overview.md` 侧车文件和 2 个历史 `tyvt_skills` 文件，属预先存在的镜像漂移。按计划守卫已中止脚本式 purge，改为只删 1017 白名单文件，这些漂移文件**未动**。如需一并清理，可另行确认。

<!-- MEMORY_FIELDS
{
  "event_name": "GitHub 推送受阻",
  "goal": "记录推送失败",
  "summary": "2026-11-30，执行 git push origin main 时 GitHub 连接被重置；ls-remote、curl 访问 GitHub 同样失败，而 baidu/gitee 可达，配置的本地代理 127.0.0.1:7890 未监听，判定为环境网络阻止推送；需网络恢复后执行 cd D:/repository/skills && git push origin main 补推。",
  "ranges": "0,106-130",
  "source_extraction_id": "d202a8e4f89b48b893ebf90f095ea390",
  "version": 1,
  "memory_type": "events"
}
-->