# Huishan Phase II G frontend project（记录）
Huishan Phase II G is an internal property and funds management frontend project whose main repository manages web-admin-h5 as a frontend submodule.

## Description
- The frontend submodule is web-admin-h5, also called zhi2-web-admin-h5 or zhi2-web-admin.
- Defects often land in page source such as the detail.vue:1195 invalidation method.
- Known defect work includes Zentao bug 6950 cancellation API GET-to-POST and bug 6677 house location separator.

## Repository
- Local checkout is D:\repository\惠山二期G\zhi2-web-admin, with the submodule git directory at D:\repository\惠山二期G\.git\modules\zhi2-web-admin.
- Protected process artifacts are public/version.json, .task-state/, _review.json, and report.html; they are not included in commits.
- Build command is `node scripts/vite-build.mjs build`; `version.json.gitHash` must match the HEAD commit hash.
- Fund allocation routes are `/ShFund/leaseManagement/FundUse/pubAllotNotice` for the list and `/:tableid` for details, injected dynamically by addRoute.

## Deployment
- Earlier local verification used nginx dev gateway port 8120; handoff notes saying 8119 were outdated as of 2026-11-25.
- The old localhost:9606 autonomous API route was deprecated because there is no autonomous jar; an nginx 8120 proxy was used as of 2026-12-01.
- As of 2026-12-07, the deploy registry has 惠山二期G but no dev or test environment records.
- On 2026-12-07, checks found no nginx configuration listening on 8120, and curl to localhost:8120 and localhost:8096 returned 000.
- The registry has 惠山C端 local at 8095 with frontend http://localhost:8095 and backend http://127.0.0.1:8080, and dev at 8096 with frontend http://localhost:8096 and backend http://unlimited.c.h5.shimin.mobile.v2.product.huishan.wuxi.dev.zhi.com.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "software_project",
  "name": "huishan_frontend",
  "source_extraction_id": "7c6dbcb64bd34a33bb67c3aefe30289e",
  "version": 1,
  "memory_type": "entities"
}
-->