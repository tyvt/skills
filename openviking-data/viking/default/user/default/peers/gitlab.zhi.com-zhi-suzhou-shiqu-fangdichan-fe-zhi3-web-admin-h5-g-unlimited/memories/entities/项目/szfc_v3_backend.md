# Suzhou Real Estate V3 Backend（记录）
Backend service for the Suzhou property management system, paired with the zhi2-web-admin frontend submodule.

## Services And Ports
- common-gateway: 8080
- zhi3-prefund: 9214 (presale funds)
- zhi3-presale: 9213 (price filing)
- common-flowable: not running

## Login And Authentication
- Login endpoint: POST /security/auth/userLogin
- Captcha: arithmetic question; answer with the number
- Password encryption: AES-256-CBC (KEY=A-16-Byte-keyValA-16-Byte-keyVal, IV=A-16-Byte-String); all environments set VITE_CRYPTO_ENABLED=false (including production; non-whitelist endpoints are not encrypted)
- Returns accessToken (JWT) and token (UUID); the frontend must put accessToken in request headers

## Interface Features
- todoTaskList filters only by exact busCode; keyWord is ignored; submitTittle filters by title. Validation: busCode returned 13 rows, empty keyWord still returned 287 rows, submitTittle returned 35 rows.
- listBusCodeMenuByKeyWord is a remote search dropdown that receives raw plain text via @RequestBody String; the frontend must send keyWord as text/plain.
- For listBusCodeMenuByKeyWord, JSON/quoted/empty bodies return no items, a space returns all 165 items, and a single Chinese character such as '办' returns matches.
- Backend delete endpoints accept @RequestBody List<Long>; commit 98151e3f4 unified seven frontend callers to POST with a bare ID array because keyed objects caused Jackson HttpMessageNotReadable, including /prefund/planDetail/delete.

## Validation
- The other delete callers changed in commit 98151e3f4 were /prefund/noticeBuild/delete, /prefund/useMoneyBuild/delete, /prefund/useMoneyBuildChange/delete, /prefund/useMoneyDetail/delete, /prefund/bondBuilding/delete, and /company/brandFranchise/delete.
- A Dameng DBX query on 2026-12-09 using connection "房地产监测V3" and keyword plan_detail found no matches and scanned only 1 table, which did not expose the plan_detail business table during this query.
- A 144-delete-endpoint probe reported 0 body-format incompatibilities and 0 nonexistent routes; Playwright project-modules-crud reported 61 passed, 7 skipped, 2 failed, with failures due to local missing docx templates unrelated to delete APIs.

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "szfc_v3_backend",
  "source_extraction_id": "30a8a99a816f428b8bd6142bad390786",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "version": 3,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "szfc_v3_backend",
  "source_extraction_id": "30a8a99a816f428b8bd6142bad390786",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "version": 3,
  "memory_type": "entities"
}
-->