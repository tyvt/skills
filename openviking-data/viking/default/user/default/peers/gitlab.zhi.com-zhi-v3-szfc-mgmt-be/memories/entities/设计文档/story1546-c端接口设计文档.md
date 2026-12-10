# story1546 C-end Interface Design（记录）
The story1546 C-end interface design document in the Suzhou real-estate detection V3 backend repo describes new, changed, and reused interfaces; created on 2026-12-09 and distinct from story1546-backend-design.md in the same repo.
## Location and Structure
- File story1546-C端接口设计.md at D:\repository\苏州市房地产检测V3后端仓库\story1546-C端接口设计.md, 267 lines; six sections: design preconditions, interface overview, new interfaces (3.1–3.11), changed interfaces (4.1–4.3), reuse (section 5), common structures and enums (section 6), with aligned numbering and no "（待补）" remnants.
- New interfaces use the /leaseContract/c prefix (c=client); the C-end is independent of the admin side, has no @RequiresPermissions("presale:leaseContract:*"), uses login state to get the current user, and isolates data by APPLICANT_USER_ID.
- Every interface includes purpose/method/input/output/error codes; enums map C-end status and identity fields.
## New Interfaces
- /user/loginByTicket exchanges a 苏服办 ticket for local login state and creates or finds a user; /propertyRightVerification calls an external API for property-right verification and creates a record with BIZ_STATE=0.
- /verificationInfo fetches verification record data by id to backfill the house page; /save performs stepwise staging/save (upsert).
- /detail returns filing details with progress nodes; /mine returns the applicant's filing application list and four-state statistics; /submit submits a filing application with duplicate checks.
- /lessee/* and /lessor/* cover lessee/lessor personal create/delete/update/query; /coOwner/save and /list cover co-owner create/delete/update/query.
- /certificate views/downloads the filing certificate; /extensionSave handles extension registration.
## Changes, Reuse, and Authoring
- Changed interfaces: property-verification implementation in LeaseContractServiceImpl.propertyRightVerification, submit validation dropping the ownership restriction, and progress-node mapping (enhanced detail output).
- Reused parts: attachment upload/delete (/web/ZS_Base/fileAppend/* or the V3 equivalent), dictionary queries (administrative regions, property certificate types, ID types, payment methods, lease types), and RemoteUserService.
- Design basis: the frontend /web/ZS_StockHouseSale/... call pattern with a gateway id, and existing backend V3 DTO fields.
- Authoring: under cost constraints, a skeleton (≤1.5k) was written first, then completed section by section (section 1 design preconditions, section 2 interface overview, section 3 in two passes 3.1–3.4 and 3.5–3.12, section 4 changed interfaces).
- By 2026-12-09 the skeleton, design preconditions, interface overview, and all new interface definitions in section 3 were complete; the document was generated.

<!-- MEMORY_FIELDS
{
  "category": "设计文档",
  "name": "story1546-C端接口设计文档",
  "source_extraction_id": "29c273b251094afb9f5e74c53f43dea7",
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "version": 5,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "设计文档",
  "name": "story1546-C端接口设计文档",
  "source_extraction_id": "29c273b251094afb9f5e74c53f43dea7",
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "version": 5,
  "memory_type": "entities"
}
-->