# Taixing G（记录）
Taixing G is a property-management G project whose homepage is being updated under ZenTao 2981.
## Description
- The project key is 泰兴G and the related chain id was 禅道2981泰兴G首页迁移.
- Huishan Phase II G (惠山二期 G) is the reference project for the homepage migration.
## Homepage Migration
- The v2 homepage from Huishan Phase II G should be migrated to Taixing G.
- Three-way routing target: C-side uses the new index-v2, B-side uses the existing index.vue Su Zhu Fang (苏住房) version, and finance cwzxt uses the old index-bak.
- The Su Zhu Fang-specific panel should remain even when backend data is absent; APIs are treated as available and empty data is acceptable.
## Acceptance Criteria
- Completion requires three-way routing verification to pass and screenshot evidence in the session to be confirmed by the user.
- Completion also requires code commit and push, ZenTao 2981 screenshot writeback, and cleanup of Temp artifacts.
## Local Deployment
- A local environment for Taixing G was registered on port 8191 with the gateway taken from env/.env.
- The generated nginx configuration was reloaded; the site returned HTTP 200 and the panel reported nginx_status ok.
- The nginx proxy_pass was aligned to the trailing-slash gateway convention used by suzhufang-g.
- Browser verification was blocked by a pre-existing bare form-data import in the local dist; the planned workaround was a temporary import-map shim in the dist artifact only, not committed.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-taizhou-taixing-wuguan-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "projects",
  "name": "taixing_g",
  "source_extraction_id": "dbc66339e32b475ea0d0d5171309d4c4",
  "version": 1,
  "memory_type": "entities"
}
-->