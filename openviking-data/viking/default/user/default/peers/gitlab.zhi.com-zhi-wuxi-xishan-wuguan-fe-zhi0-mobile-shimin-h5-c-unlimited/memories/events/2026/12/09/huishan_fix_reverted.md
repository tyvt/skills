# Summary
On 2026-12-09, the user authorized reverting the decision-range fix on the protected develop/v2.6.2-huishan branch of zhi2-autonomy. Force push was blocked by GitLab's protected-branch hook, so the assistant used git revert instead, creating and pushing commit 7f2fbaed9e185cf573d0d3fdb634773516239770. The decisionRangeIds field was removed and the remote SHA was confirmed with ahead/behind=0, while the fix remained intact on develop/v2.6.2.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: huishan里面force push把，回退掉
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 明白，你已明确授权 force push 回退 huishan。先切到 huishan、确认 HEAD 与父提交、工作区干净，再 reset + force push。
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\无锡锡山业主决策H5"; cwdSource="workingDirectory"]
Your branch is up to date with 'origin/develop/v2.6.2-huishan'.
=== HEAD ===
466b6ca657ed41c3675eef2a417329947ae7e24a
=== 目标回退点 466b6ca6~1 ===
cda42decc157b2edceee6a04c8da86943c54ada0
=== 工作区状态 ===
=== ahead/behind ===
ahead=0 behind=0 upstream=origin/develop/v2.6.2-huishan raw=0	0
[stderr]
Switched to branch 'develop/v2.6.2-huishan'

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 确认：huishan HEAD=466b6ca6、工作区干净、ahead/behind=0；回退目标 `cda42dec`（即 466b6ca6 的父提交，也就是我提交前的原始 HEAD）。执行 reset --hard 回退 + force push，随后核对远端 SHA。
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\无锡锡山业主决策H5"; cwdSource="workingDirectory"]
HEAD is now at cda42dec 2987 【惠山物管】业主表决-线下录票增加窗口期、批量导入功能
=== reset 后 HEAD ===
cda42decc157b2edceee6a04c8da86943c54ada0
=== force push ===
remote: GitLab: You are not allowed to force push code to a protected branch on this project.
To http://gitlab.zhi.com/zhi/v2/be/zhi2-autonomy.git
 ! [remote rejected]   develop/v2.6.2-huishan -> develop/v2.6.2-huishan (pre-receive hook declined)
error: failed to push some refs to 'http://gitlab.zhi.com/zhi/v2/be/zhi2-autonomy.git'
=== 远端核对 ===
466b6ca657ed41c3675eef2a417329947ae7e24a	refs/heads/develop/v2.6.2-huishan
=== ahead/behind ===
ahead=0 behind=1 upstream=origin/develop/v2.6.2-huishan raw=1	0

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: force push 被 GitLab 拒绝：`develop/v2.6.2-huishan` 是**保护分支**，远端 hook 禁止强推。这是权限硬阻塞，无法用其他 git 命令绕过。本地已 reset 到 cda42dec，但远端仍是 466b6ca6（本地落后 1）。

改走合规替代方案：先恢复本地与远端一致，再用 `git revert` 生成反向提交普通推送——同样达到"回退掉这次改动"的效果（区别是历史上留一笔 revert 记录，而非抹掉提交）。
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\无锡锡山业主决策H5"; cwdSource="workingDirectory"]
HEAD is now at 466b6ca6 fix(decision): 决策记录后端自查登录人范围，不依赖前端rangeId
=== 恢复到远端 HEAD ===
466b6ca657ed41c3675eef2a417329947ae7e24a
=== revert 466b6ca6 ===
[develop/v2.6.2-huishan 7f2fbaed] Revert "fix(decision): 决策记录后端自查登录人范围，不依赖前端rangeId"
 Date: Wed Dec 9 13:55:22 2026 +0800
 2 files changed, 6 insertions(+), 54 deletions(-)
=== revert 后 HEAD ===
7f2fbaed9e185cf573d0d3fdb634773516239770
=== 工作区 ===

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: revert 提交 7f2fbaed 已生成（反向改动：2 files, 6 insertions, 54 deletions，与原提交完全对应），工作区干净。普通推送（保护分支允许普通 push）。
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\无锡锡山业主决策H5"; cwdSource="workingDirectory"]
ahead=1 behind=0 upstream=origin/develop/v2.6.2-huishan raw=0	1
=== 远端核对 ===
7f2fbaed9e185cf573d0d3fdb634773516239770	refs/heads/develop/v2.6.2-huishan
=== ahead/behind ===
ahead=0 behind=0 upstream=origin/develop/v2.6.2-huishan raw=0	0
=== huishan 文件确认已回退 ===
0
0 (字段已移除)
[stderr]
remote:
remote: To create a merge request for develop/v2.6.2-huishan, visit:
remote:   http://gitlab.zhi.com/zhi/v2/be/zhi2-autonomy/-/merge_requests/new?merge_request%5Bsource_branch%5D=develop%2Fv2.6.2-huishan
remote:

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: huishan 回退完成并推送成功。远端 HEAD=7f2fbaed（revert 提交），ahead/behind=0；huishan 上 `decisionRangeIds` 字段已移除，改动确实回退。

收尾确认两端最终状态。
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\无锡锡山业主决策H5"; cwdSource="workingDirectory"]
=== 子模块 develop/v2.6.2（应保留修复）===
38d71a9b285686e8c91ec2624a4028322c3f0093	refs/heads/develop/v2.6.2
=== 子模块 huishan（应已回退）===
7f2fbaed9e185cf573d0d3fdb634773516239770	refs/heads/develop/v2.6.2-huishan
=== 父仓 develop/v2.6.2（gitlink 指向修复）===
a4179221dfe97e3c1abbfd9ca932a6fa38cc06d9	refs/heads/develop/v2.6.2

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: huishan 回退完成，三端最终状态核对无误。

**结果**：
- **huishan（已回退）**：远端 `7f2fbaed`（revert 提交），原改动 `466b6ca6` 的 54 行新增全部撤销，`decisionRangeIds` 字段已移除，ahead/behind=0。
- **子模块 develop/v2.6.2（保留修复）**：远端 `38d71a9b`，修复仍在。
- **父仓 develop/v2.6.2（保留修复）**：远端 `a417922`，gitlink 指向 `38d71a9b`。

**方式说明**：force push 被 GitLab 保护分支 hook 拒绝（`You are not allowed to force push code to a protected branch`），无法强推抹历史；改用 `git revert` 生成反向提交普通推送，达到同样的回退效果——区别是 huishan 历史上保留一笔 revert 记录（466b6ca6 → 7f2fbaed），而非彻底抹掉。若必须彻底抹掉需先在 GitLab 解除该分支保护，告诉我可再处理。

修复本身不受影响，仅 huishan 分支的副本被回退。

<!-- MEMORY_FIELDS
{
  "event_name": "huishan_fix_reverted",
  "goal": "Revert fix on huishan",
  "summary": "On 2026-12-09, the user authorized reverting the decision-range fix on the protected develop/v2.6.2-huishan branch of zhi2-autonomy. Force push was blocked by GitLab's protected-branch hook, so the assistant used git revert instead, creating and pushing commit 7f2fbaed9e185cf573d0d3fdb634773516239770. The decisionRangeIds field was removed and the remote SHA was confirmed with ahead/behind=0, while the fix remained intact on develop/v2.6.2.",
  "ranges": "31-59",
  "source_extraction_id": "dbf9a965fa384a82a239c8b765f0809e",
  "version": 1,
  "memory_type": "events"
}
-->