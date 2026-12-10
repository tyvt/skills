
# Gitlink Rebase 冲突
用 `git update-index --cacheinfo 160000,<sha>` 解决上游改动子模块 gitlink 的父仓 rebase 冲突；不要仅为更新指针而重做子模块合并。

## 问题
- （要点）A gitlink conflict is about which submodule commit SHA the pointer records, not file content; two parent commits record different submodule SHAs and git cannot choose automatically.
- （要点）The usual "both modified" content-conflict workflow does not apply; the correct fix is to write the desired submodule SHA into the parent index entry.
- （要点）Parent rebase can also fail before content resolution with commit-graph corruption (exit 128); a rebased commit may be safe in reflog, and the graph under `objects/info/commit-graphs/` is a derived cache that can be cleared in both repos before retrying with `-c core.commitGraph=false`.
- （要点）If a pointer advance is clean, verify the new submodule commit descends from the upstream gitlink before rebasing or resolving the parent pointer.

## 解法
- （要点）In the submodule, rebase or cherry-pick to the target baseline first and determine the final submodule HEAD SHA (this batch: `0bdb66cd3...`).
- （要点）In the parent repo, run `git update-index --cacheinfo 160000,<submodule full SHA> zhi2-web-admin` to write the index entry directly (`160000` is the gitlink file mode), then run `git add zhi2-web-admin` or `git rebase --continue`.
- （要点）After resolution, verify parent gitlink and submodule HEAD correspond one by one with `git ls-tree HEAD zhi2-web-admin`; do not rely only on the absence of conflict markers.
- （要点）Deliver as paired commits: push the submodule first, then push the parent pointer update; parent gitlink and submodule HEAD must correspond before pushing.
- （要点）Rebase rewrites submodule commit SHAs; report the post-rebase values (this batch: `e95443d20/feea23728` -> `1ba018635/0bdb66cd3`).

## 验证
- （要点）In session `0aa4ef46` (baseline `3aca541`), the user requested migration to another project and successful `vite build` with submodule plus parent commits.
- （要点）The conclusion was that the park-area submodule was 6 commits behind; after rebase, self-check reported 0 errors but two SHAs changed, and the parent rebase conflicted on the `zhi2-web-admin` gitlink.
- （要点）`git update-index` resolved the conflict without losing changes; involved file was `zhi2-web-admin`, source session `0aa4ef46-4eac-412c-ba34-ac2adf87394d`, code baseline `3aca541`.

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "submodule_rebase_gitlink",
  "source_extraction_id": "e8b50279e5894967aa619ab1cb75060a",
  "version": 2,
  "memory_type": "entities"
}
-->
