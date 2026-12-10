# Atualização ff-only dos submódulos（记录）
Em 2026-12-09, o zhi2-autonomy foi mudado de develop/v2.6.2-huishan para develop/v2.6.2 (38d71a9b); um pull ff-only atualizou 12 submódulos, enquanto zhi2-maintenance e zhi2-property foram ignorados por alterações locais, preservando o WIP.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 父仓 ahead=2/behind=0（本地 gitlink 提交未推，无远端更新可拉）；autonomy 的 `develop/v2.6.2` 本地与 origin 完全一致，当前在 huishan 且干净。切换安全。现在执行切换 + 全量 ff-only 拉取（脏模块用 --ff-only，冲突即跳过、自动保护 WIP）。
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\无锡锡山业主决策H5"; cwdSource="workingDirectory"]
=== switch zhi2-autonomy -> develop/v2.6.2 ===
Switched to branch 'develop/v2.6.2'
Your branch is up to date with 'origin/develop/v2.6.2'.
now: 38d71a9b develop/v2.6.2

=== ff-only pull all submodules ===
OK   | common-flowable |  | files changed, 262 insertions(+), 25 deletions(-)
OK   | common-framework |  | files changed, 2235 insertions(+), 183 deletions(-)
OK   | common-gateway |  | files changed, 61 insertions(+)
OK   | common-utils |  | files changed, 2604 insertions(+), 1 deletion(-)
OK   | data-property |  | files changed, 1687 insertions(+), 459 deletions(-)
OK   | service-expand |  | files changed, 1663 insertions(+), 315 deletions(-)
OK   | zhi2-autonomy |  |
OK   | zhi2-benefit-api |  | files changed, 4 insertions(+)
OK   | zhi2-benefit-server |  | files changed, 1349 insertions(+), 286 deletions(-)
OK   | zhi2-credit |  | files changed, 462 insertions(+), 325 deletions(-)
OK   | zhi2-evaluation |  | files changed, 1006 insertions(+), 262 deletions(-)
OK   | zhi2-external |  | files changed, 5273 insertions(+), 56 deletions(-)
SKIP | zhi2-maintenance | error: Your local changes to the following files would be overwritten by merge:
SKIP | zhi2-property | error: Your local changes to the following files would be overwritten by merge:

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 12 个模块已拉取（autonomy 切到 develop/v2.6.2=38d71a9b，含 7418 修复），2 个脏模块被 ff-only 安全拒绝、WIP 未动。先确认 WIP 完好 + 检查构建工具链，再后台启动构建。

<!-- MEMORY_FIELDS
{
  "event_name": "Atualização ff-only dos submódulos",
  "goal": "Preservar alterações locais",
  "summary": "Em 2026-12-09, o zhi2-autonomy foi mudado de develop/v2.6.2-huishan para develop/v2.6.2 (38d71a9b); um pull ff-only atualizou 12 submódulos, enquanto zhi2-maintenance e zhi2-property foram ignorados por alterações locais, preservando o WIP.",
  "ranges": "11-22",
  "source_extraction_id": "51db0d1acaee488c8931a3606a4af76a",
  "version": 1,
  "memory_type": "events"
}
-->