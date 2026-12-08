# Summary
On 2026-12-08, before switching to dev-v2, the dev-v0 dirty files `M src/pages.json` and `?? _review.json` were protected in `stash@{0}` with message `zt1497-hop2 protect dev-v0 dirty before switch to dev-v2`; local dev-v2 matched origin/dev-v2 at `a50d085`.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-homeland-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\家园区一网通办"; cwdSource="workingDirectory"]
# D:\repository\家园区一网通办
D:/repository/家园区一网通办 | dev-v0 | dirty=2 | 7d1ab757078b

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-homeland-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: 当前 dev-v0 dirty=2。切到独立代码库 dev-v2 前必须看清这两个脏文件，避免覆盖你的改动或 checkout 失败：
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-homeland-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\家园区一网通办"; cwdSource="workingDirectory"]
=== dirty files ===
 M src/pages.json
?? _review.json
=== 这些文件在 dev-v2 是否存在/是否与本地不同 ===
dev-v2 HAS: src/pages.json
dev-v2 NO : _review.json

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-homeland-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: 当前 dev-v0 的脏改动是 `src/pages.json`（你的改动，不可覆盖）和 `_review.json`（疑似过程产物）。切到独立代码库 dev-v2 前，我会先 **stash 保留**（不覆盖、不回滚，随时可恢复），再切换。先查本地 dev-v2 与远端的新旧关系，决定是否需快进：
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-homeland-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\家园区一网通办"; cwdSource="workingDirectory"]
=== 本地 dev-v2 vs 远端 ===
local : a50d085
remote: a50d085
=== 本地 dev-v2 是否落后 (behind) ===
0	0
=== stash 保护脏改动 ===
Saved working directory and index state On dev-v0: zt1497-hop2 protect dev-v0 dirty before switch to dev-v2
stash OK
=== stash list ===
stash@{0}: On dev-v0: zt1497-hop2 protect dev-v0 dirty before switch to dev-v2
=== 切换后工作树是否干净 ===

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "dirty_changes_stashed",
  "goal": "preserve dirty work",
  "summary": "On 2026-12-08, before switching to dev-v2, the dev-v0 dirty files `M src/pages.json` and `?? _review.json` were protected in `stash@{0}` with message `zt1497-hop2 protect dev-v0 dirty before switch to dev-v2`; local dev-v2 matched origin/dev-v2 at `a50d085`.",
  "ranges": "22-29",
  "source_extraction_id": "6214521558f54bb8af3442cd05b9aa8d",
  "version": 1,
  "memory_type": "events"
}
-->