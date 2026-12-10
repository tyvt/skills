# 摘要
# Suzhufang H5 Parent Repo
Wuxi city-district citizen H5 frontend parent repository (package `suzhufang@1.0.0`) built through GitLab CI with a nested `admin` submodule.

## Build Setup
- Package name was `suzhufang@1.0.0`; a build profile was recorded.
- Uses GitLab CI with a nested `admin` submodule and `gitlab-runner 16.9.0`.
- CI flow: root -> submodule -> `npm run build` with `cwd=submodule` -> repo-root `dist/` -> `tar dist/*` at repo root; heap `8240 MB`.
- Tag convention was annotated timestamp tags on parent and submodule.

## Relations and CI Fix
- The memory records it as parent of the submodule on branch `dev_wuxi-sfb`.
- Gitlink was updated to the submodule commit after the 2026-11-04 fix.
- On 2026-11-04 CI failed at the tar step because `dist/*` was not found; reverting submodule `--outDir` to `../dist` fixed it.
- The fix was pushed on parent and submodule (`620919a`); parent commit `d2a039b` is associated with the 2026-11-04 CI fix.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "repositories",
  "name": "suzhufang_h5_repo",
  "source_extraction_id": "e21add7b7ff341e4bf29a414675dace2",
  "version": 1,
  "memory_type": "entities"
}
-->