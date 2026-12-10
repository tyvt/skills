# Taicang G Parent Repo（记录）


# Taicang G Parent Repo
The Taicang G parent Git repository at `D:\repository\太仓G` tracks the `zhi1-web-admin` frontend submodule and is pushed after submodule changes by bumping the gitlink.

## Configuration
- Repository root: `D:\repository\太仓G`; it tracks the `zhi1-web-admin` frontend submodule.
- The active workflow branch in the 2026-12-08 session was `suzhou-taicang-wuguan-main-v1.26`.
- The submodule's main checkout is under `D:/repository/太仓G/.git/modules/zhi1-web-admin`.
- The submodule working tree is at `D:\repository\太仓G\zhi1-web-admin`.
- The 2026-12-08 worktree snapshot showed branch names on both parent and submodule lines, not `DETACHED`.

## Workflow
- Parent pushes follow fetch/rebase/check steps with the git-ab wrapper and scoped parent status queries.
- Parent gitlink 提交s use messages such as `chore(submodule): 更新 zhi1-web-admin（...）` on `suzhou-taicang-wuguan-main-v1.26`.
- The parent repo is pushed after submodule changes by bumping the gitlink.


<!-- MEMORY_FIELDS
{
  "category": "repository",
  "name": "taicang_parent_repo",
  "source_extraction_id": "fc2a4516bbdd4beebb4baefe9428e670",
  "version": 1,
  "memory_type": "entities"
}
-->