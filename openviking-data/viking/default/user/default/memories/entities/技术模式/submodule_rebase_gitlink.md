# Gitlink Rebase Conflict
Use `git update-index --cacheinfo 160000,<sha>` to resolve parent-repository rebase conflicts where upstream changed a submodule gitlink; do not redo a submodule merge just for the pointer.

## Problem
- A gitlink conflict is about which submodule commit SHA the pointer records, not file content; two parent commits record different submodule SHAs and git cannot choose automatically.
- The usual "both modified" content-conflict workflow does not apply; the correct fix is to write the desired submodule SHA into the parent index entry.
- Parent rebase can also fail before content resolution with commit-graph corruption (exit 128); a rebased commit may be safe in reflog, and the graph under `objects/info/commit-graphs/` is a derived cache that can be cleared in both repos before retrying with `-c core.commitGraph=false`.
- If a pointer advance is clean, verify the new submodule commit descends from the upstream gitlink before rebasing or resolving the parent pointer.

## Solution
- In the submodule, rebase or cherry-pick to the target baseline first and determine the final submodule HEAD SHA (this batch: `0bdb66cd3...`).
- In the parent repo, run `git update-index --cacheinfo 160000,<submodule full SHA> zhi2-web-admin` to write the index entry directly (`160000` is the gitlink file mode), then run `git add zhi2-web-admin` or `git rebase --continue`.
- After resolution, verify parent gitlink and submodule HEAD correspond one by one with `git ls-tree HEAD zhi2-web-admin`; do not rely only on the absence of conflict markers.
- Deliver as paired commits: push the submodule first, then push the parent pointer update; parent gitlink and submodule HEAD must correspond before pushing.
- Rebase rewrites submodule commit SHAs; report the post-rebase values (this batch: `e95443d20/feea23728` -> `1ba018635/0bdb66cd3`).

## Verification
- In session `0aa4ef46` (baseline `3aca541`), the user requested migration to another project and successful `vite build` with submodule plus parent commits.
- The conclusion was that the park-area submodule was 6 commits behind; after rebase, self-check reported 0 errors but two SHAs changed, and the parent rebase conflicted on the `zhi2-web-admin` gitlink.
- `git update-index` resolved the conflict without losing changes; involved file was `zhi2-web-admin`, source session `0aa4ef46-4eac-412c-ba34-ac2adf87394d`, code baseline `3aca541`.


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "submodule_rebase_gitlink",
  "source_extraction_id": "e8b50279e5894967aa619ab1cb75060a",
  "version": 2,
  "memory_type": "entities"
}
-->