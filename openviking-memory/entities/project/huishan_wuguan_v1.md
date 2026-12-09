# Huishan Property Management V1 Frontend
The Wuxi Huishan property management admin H5 frontend project is served locally through nginx and contains owner-decision voting routes.

## Identity
- GitLab project: `gitlab.zhi.com-zhi-wuxi-huishan-wuguan-fe-zhi1-web-admin-h5-g-unlimited`.
- On 2026-11-26T17:49:44+08:00, the audit verdict was VALID because `hasOnlineDecisionPush`, `isMaintainDecision`, `OwnerDecision`, and `owner` were found in Huishan V1 code.
- The decision detail route is `/jcgl/yzjc/ownerDecision/owner` (name `OwnerDecision/owner`, second segment `owner`); the add form is `/jcgl/yzjc/ownerDecision/owner/add?formMode=add`.

## Local Deployment
- Local nginx site `惠山物管V1.conf` served `D:\repository\惠山物管V1\dist` at `http://localhost:8100/` with `prod-api` proxied; login used an admin account plus a graphic arithmetic captcha (2026-11-24 example: `8-5=?`, answer 3).
- Login backend routes are `/prod-api/code` (base64 image captcha) and `/prod-api/auth/login`; AES uses default configuration.
- The deployment panel initially had no Huishan Property Management V1 entry, but HTTP login succeeded during task 3127 verification and the token was injected into the agent-browser session.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "huishan_wuguan_v1",
  "source_extraction_id": "fc9e45ccda38450abdf9467aa5d12bec",
  "version": 6,
  "memory_type": "entities"
}
-->