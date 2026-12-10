# Summary
2026-12-10 用户追问后端父仓是否已关联提交，助手确认此前遗漏并补提交：后端父仓 `develop/v2.6.2-suzhufang` 原 behind=4，先 `pull --rebase`（HEAD→`27b21966`），git stash 不保存子模块指针变更（No local changes to save）但 rebase 保留工作区状态；随后提交 `67a072de`，将 common-framework gitlink 从 `7156f83e` 更新到 `533e673d`（本次 cherry-pick 提交），已推送且本地/远端 SHA 一致；只暂存 common-framework 一个指针，其余 11 个脏子模块指针为既有状态未纳入。此前助手曾以「既有状态、文档未明确要求」判断不提交，经核查 `88ad4291` 是 `-suzhufang` 历史祖先且到 `533e673d` 线性前进无分叉后纠正。
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: 后端父仓关联提交了吗
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: === 父仓 status(限定 common-framework) ===
 M common-framework
=== 父仓 HEAD 记录的 gitlink ===
160000 commit 88ad429140c3eb3c4807ebfc8a8873e319d325fe	common-framework
=== 子模块当前 HEAD ===
533e673d486e09aa71060ae861365a5d508b4c77
=== 父仓最近1提交 ===
569bf3e chore: 更新 service-expand 子模块引用(埋点record改body传参)
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: 没有。后端父仓 gitlink 我上一轮**没有提交**——当前父仓 HEAD 记录的 `common-framework` 仍指向 `88ad4291`（既有基线），而子模块实际停在 `533e673d`（我 cherry-pick 后的提交），git status 显示 `M common-framework`。

我先把关键 SHA 关系查清楚，再判断该不该补提交，避免盲目改父仓指针。
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: === 88ad4291 是什么提交 ===
88ad4291 bug 7106 【苏住房】物业手持端：小区公告，下发布单位不正确
=== 88ad4291 是否在 suzhufang 分支历史上 ===
ancestor_exit=0
=== 88ad4291 vs 533e673d 差距 ===
0	3
=== 7156f83e(-suzhufang旧HEAD) vs 88ad4291 ===
0	2
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: 没有——这个问题问得对。我查清了关键事实：

- 父仓 gitlink 基线 `88ad4291` 是 `-suzhufang` 分支的**历史祖先**（ancestor_exit=0）
- `88ad4291...533e673d` = `0 3`，线性前进 3 个提交、**无分叉**——更新父仓指针到 `533e673d` 不会丢弃任何东西
- 前端父仓我已提交 gitlink（f74a23c），后端对称地也应提交

我上一轮以"既有状态、文档未明确要求"为由没提交，判断过于保守，这是我的遗漏。现在补上。先查父仓 ahead/behind 和 gitlink diff。
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: === ahead/behind ===
ahead=0 behind=4 upstream=origin/develop/v2.6.2-suzhufang raw=4	0
=== gitlink diff ===
diff --git a/common-framework b/common-framework
index 88ad429..533e673 160000
--- a/common-framework
+++ b/common-framework
@@ -1 +1 @@
-Subproject commit 88ad429140c3eb3c4807ebfc8a8873e319d325fe
+Subproject commit 533e673d486e09aa71060ae861365a5d508b4c77-dirty
=== 父仓 dirty 全量(确认只提交gitlink) ===
 M common-flowable
 M common-framework
 M common-gateway
 M common-utils
 M data-property
 M zhi2-autonomy
 M zhi2-benefit-api
 M zhi2-benefit-server
 M zhi2-evaluation
 M zhi2-external
 M zhi2-property
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: 父仓 behind=4，需先 rebase。父仓有 12 个脏子模块指针（11 个既有 + 本次 common-framework），stash 后 rebase 再 pop，只提交 common-framework 一个指针。
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: === stash ===
No local changes to save
=== pull --rebase ===
PULL_EXIT=0
=== rebase后HEAD ===
27b21966
=== stash pop ===
No stash entries found.
POP_EXIT=1
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: "No local changes to save"——说明 `git stash` 默认不保存子模块指针变更（gitlink dirty 是工作区子模块 HEAD 与父仓记录不符，stash 不跟踪）。pull --rebase 已成功（HEAD 27b21966）。rebase 会保留子模块工作区状态，检查 gitlink diff 是否还在。
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: === 父仓 status ===
 M common-flowable
 M common-framework
 M common-gateway
 M common-utils
 M data-property
 M service-expand
 M zhi2-autonomy
 M zhi2-benefit-api
 M zhi2-benefit-server
 M zhi2-evaluation
 M zhi2-external
 M zhi2-property
=== 父仓 HEAD 记录 gitlink ===
160000 commit 7156f83e85235b7601a4e4d9ae55eb92cabdacdc	common-framework
=== 子模块 HEAD ===
533e673d486e09aa71060ae861365a5d508b4c77
=== ahead/behind ===
ahead=0 behind=0 upstream=origin/develop/v2.6.2-suzhufang raw=0	0
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: rebase 后父仓 gitlink 基线已更新为 `7156f83e`（远端新基线，即我 cherry-pick 前的 -suzhufang HEAD），子模块停在 `533e673d`（我的 cherry-pick）。现在 `7156f83e → 533e673d` 只差 1 个提交（我的 perms 提交），干净的前进。父仓 ahead=0 behind=0。

只 add `common-framework` 一个指针提交。其他 11 个脏子模块指针保持既有状态不动。
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: === 暂存区确认(应只有common-framework) ===
common-framework
[develop/v2.6.2-suzhufang 67a072de] chore: 更新 common-framework 子模块引用(菜单权限字符搜索)
 1 file changed, 1 insertion(+), 1 deletion(-)
COMMIT_EXIT=0
=== push ===
remote:
remote: To create a merge request for develop/v2.6.2-suzhufang, visit:
remote:   http://gitlab.zhi.com/zhishu/estate-manage/-/merge_requests/new?merge_request%5Bsource_branch%5D=develop%2Fv2.6.2-suzhufang
remote:
PUSH_EXIT=0
=== 本地/远端 HEAD ===
67a072def39fb7432cf59930fd4ec9d65f6cfa20
67a072def39fb7432cf59930fd4ec9d65f6cfa20	refs/heads/develop/v2.6.2-suzhufang
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: 补提交完成，后端父仓 gitlink 已推送，本地/远端 SHA 一致（`67a072de`）。

## 回答你的问题

之前**没有**提交后端父仓关联，这是我的遗漏。现已补上：

- **后端父仓** `develop/v2.6.2-suzhufang`：`67a072de` → 已推送，gitlink `common-framework` 从 `7156f83e` 更新到 `533e673d`（我的 cherry-pick 提交）
- 提交后 rebase 时父仓基线从 `88ad4291` 前进到 `7156f83e`（远端既有更新），再叠加我的 perms 提交，是干净前进、无分叉

现在两端对称了：前端父仓 `f74a23c`、后端父仓 `67a072de`，各自 gitlink 都指向本次子模块提交。

补提交过程中处理的两点：
- 父仓 behind=4，已 `pull --rebase`（HEAD→27b21966）后再提交推送
- 只暂存了 `common-framework` 一个指针；其余 11 个脏子模块指针是既有状态，未纳入本次提交

补充说明：`git stash` 在此不保存子模块指针变更（"No local changes to save"），但 rebase 保留了子模块工作区状态，gitlink diff 完整保留，未丢改动。

<!-- MEMORY_FIELDS
{
  "event_name": "后端父仓gitlink补提交",
  "goal": "补提交后端父仓gitlink",
  "summary": "2026-12-10 用户追问后端父仓是否已关联提交，助手确认此前遗漏并补提交：后端父仓 `develop/v2.6.2-suzhufang` 原 behind=4，先 `pull --rebase`（HEAD→`27b21966`），git stash 不保存子模块指针变更（No local changes to save）但 rebase 保留工作区状态；随后提交 `67a072de`，将 common-framework gitlink 从 `7156f83e` 更新到 `533e673d`（本次 cherry-pick 提交），已推送且本地/远端 SHA 一致；只暂存 common-framework 一个指针，其余 11 个脏子模块指针为既有状态未纳入。此前助手曾以「既有状态、文档未明确要求」判断不提交，经核查 `88ad4291` 是 `-suzhufang` 历史祖先且到 `533e673d` 线性前进无分叉后纠正。",
  "ranges": "27-55",
  "source_extraction_id": "ff7b9c97300d49bcbd3a2852ac225d86",
  "version": 1,
  "memory_type": "events"
}
-->