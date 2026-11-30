# ZenTao Bug 7106
ZenTao bug 7106 is the Community Announcement Returns 404 issue for the Suzhufang frontend and backend fix chain.

## Description
- The ZenTao item was under product 36, project 141, and execution 142, and was opened by lichandan.
- The frontend verification gate had passed before the handoff, and the user had confirmed submission, push, and ZenTao writeback.

## Resolution
- The issue was resolved with resolution fixed by tiany and assigned back to lichandan.
- The frontend fix was committed as 1dccb1d on main-suzhufang and pushed; it changed the announcement page fallback to `-` and removed getBacklogStatistics from the home page.
- The backend publishUnit fix was already upstream in commit 105334c2 by Liu Lihui (llh) on 2026-11-30 at 15:59, adding publishUnit to SysMsgListVo.java line 55 with @Excel.
- The local detached common-framework edit at db6bfc34 was redundant because that HEAD was an ancestor of the upstream fix, so no backend commit was made.

## Verification
- Writeback action 102485 recorded status resolved, resolution fixed, resolvedBy tiany, and assignedTo lichandan.
- Two verification images were attached to the writeback: home image fileID 25082 and announcement page image fileID 25083.
- The attachment records used zt_file.objectID 7106, and the writeback transaction was committed after verification.

## Cleanup
- Temporary process artifacts under TEMP were deleted, including screenshots, comment.html, net7106-119.txt, login_resp_hop9.txt, and cap_hop9 files.
- After cleanup, the frontend working tree had only untracked bun.lock, which was intentionally not added.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "issue",
  "name": "zentao_bug_7106",
  "source_extraction_id": "007e1941937c4c5a94c15398b25b5a33",
  "version": 1,
  "memory_type": "entities"
}
-->