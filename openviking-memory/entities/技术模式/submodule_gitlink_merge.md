# 父仓子模块冲突直写已有合并提交
父仓库合并时若 `zhi2-web-admin` 子模块指针冲突，且子模块远程已有 parents 正好为冲突两侧提交的合并提交，则把父仓 gitlink 直写为该合并提交 SHA 以保留双方工作。

## 适用场景
- 父仓 `git pull/merge` 冲突落在子模块 gitlink（160000），本地与远程指向不同子模块提交；子模块远程已有合并提交，parents 正是这两个冲突提交。
- 与「一方为另一方祖先」(`submodule_merge_ancestor`)、「非祖先按时间择一」(`submodule_merge_newer`) 互补。

## 处理要点
- 确认远程合并提交已推送：本批 `d1acb5e147`，parents 为本地移植 `50ef0e0c4` + 远程 `c2c645d8d`，作者 ty 08:40。
- 父仓执行 `git update-index --cacheinfo 160000,<合并提交完整SHA> zhi2-web-admin` 落 gitlink，并用 `git ls-files -u` 确认冲突条目清空。
- `package-lock.json` 若已暂存且为远程侧内容（与 `MERGE_HEAD` 一致，本批删 572 行）原样保留；生成父仓合并提交 `1c4a301`（合并解冲突，parents `f5a2eab` + `8470d07`）后清除 `MERGE_HEAD`。
- 子模块已含合并提交时 push 返回 `Everything up-to-date`；父仓推送 `8470d07..7247576`，其中 `7247576` 清理失效引用；清理改动进 worktree `align/mm-cleanup-final`，提交后 FF 合并回父仓并删除。

## 验证与归属
- 上述本批事实来源：会话 2026-11-09，父仓门户 `develop/v2.6.2-portal`，涉及文件 `zhi2-web-admin`。
- 本批新提交 `1c4a301`（合并解冲突）、`7247576`（清理失效引用）；此前本地 `b1cf316`、`fe3d92a`、`91a7bdf`、`f5a2eab` 一并推送。
- 2026-11-09 父仓合并 `docs/common-errors.md`（E-046）时 gitlink 冲突，子模块合并提交 `0fedafd0` 已推送，父仓 gitlink 直写 `0fedafd0`，生成父仓合并提交 `babcfa58b29af09edcee2cc7872f8810ef0d24a6` 并 FF 推送至 `develop/v3.0.0`（第一父 `2dc46e81`）；清理 worktree 时父 worktree 需 `--force` 移除。
- 审计状态 valid；2026-11-29T00:22:10+08:00 核查认为 `update-index --cacheinfo` 直写合并提交技术正确；具体提交哈希在当前 clone 未取到，不改判。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "submodule_gitlink_merge",
  "source_extraction_id": "292ccd4eaafb4442afdc8b853b609a02",
  "version": 3,
  "memory_type": "entities"
}
-->