# 摘要
# Huishan Property Management V1 Frontend
The Wuxi Huishan property management admin H5 frontend is served locally through nginx and contains owner-decision voting routes.

## Identity
- GitLab project: `gitlab.zhi.com-zhi-wuxi-huishan-wuguan-fe-zhi1-web-admin-h5-g-unlimited`.
- The decision detail route is `/jcgl/yzjc/ownerDecision/owner` with name `OwnerDecision/owner` and second segment `owner`.
- The add form route is `/jcgl/yzjc/ownerDecision/owner/add?formMode=add`.
- On 2026-11-26T17:49:44+08:00, the audit verdict was VALID because `hasOnlineDecisionPush`, `isMaintainDecision`, `OwnerDecision`, and `owner` were found in Huishan V1 code.

## Local Deployment
- Local nginx served the Huishan V1 `dist` directory under `D:\repository\` at `http://localhost:8100/` with `prod-api` proxied.
- Login used an admin account plus a graphic arithmetic captcha; a 2026-11-24 example was `8-5=?`, answer 3.
- Login backend routes are `/prod-api/code` for base64 image captcha and `/prod-api/auth/login`; AES uses default configuration.
- The deployment panel initially had no Huishan Property Management V1 entry, but HTTP login succeeded during task 3127 verification and the token was injected into the agent-browser session.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "huishan_v1_frontend",
  "source_extraction_id": "eb40d64555464553b511e1aa0731ae5f",
  "version": 1,
  "memory_type": "entities"
}
-->