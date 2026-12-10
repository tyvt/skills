# VisitLog RequestParam Check（记录）


# VisitLog RequestParam Check
The 2026-12-09 bizType validation error on POST /article/visitLog/record was caused by sending parameters in a JSON body when the backend expected query or form parameters.

## Root Cause
- Backend `VisitLogController.java:31` declares `@RequestParam("bizType") Integer bizType, @RequestParam("bizId") Long bizId`, so it reads only from the URL query string or form data, not a JSON body.
- The failing curl put `bizType`/`bizId` in a `--data-raw` JSON body with `Content-Type: application/json`, so the backend read bizType as null and returned a "bizType cannot be empty" validation error (code 1105, a global message built from the parameter name rather than a fixed string in backend source).
- `bizType=3` is valid: backend `VisitBizType.PROCESS_GUIDE = 3` (process guide).
- Visit endpoints are gateway-whitelisted in `AuthFilter.java:43/60` (GET count/details, POST record anonymous-allowed), so the error came from downstream business validation, not sign or auth.

## Client Calls And Change
- C-end `zhi2-mobile-shimin/src/api/visitLog.js:7` calls `api.post('/article/visitLog/record', null, { params: { bizType, bizId }, ...silentReq })` with a null body and query params; dist `syncVisitStat.0d89fd5b.js` matches.
- G-end visitLog code was located only in worktree `D:/repository/苏住房G/worktrees/bug7346-readcount` on branch `fix/bug7346-readcount-label`, file `src/api/article/visitLog.js:7` using `POST(`${BASE}/record`, null, { params: { bizType, bizId } })`; the main checkout `zhi2-web-admin` was on `develop/v2.6.2-suzhufang-maintain` (clean) and was not changed.
- 于 2026-12-09 the user directed that POST APIs pass parameters in the JSON body instead and that both C-end and G-end be changed; no code was changed in this session.
- Em 2026-12-09 a assinatura real foi confirmada em `VisitLogService.java`: `record(Integer bizType, Long bizId)`, `count(Integer bizType, Long bizId)` e `rebuildIfMissing(Integer bizType, Long bizId)`, validando a passagem via DTO.
- O DTO de registro deve ficar em `visitLog/domain/VisitLogRecordDto.java`, no mesmo pacote de `VisitLog.java`.
- O plano da mudança está em `苏住房C/visitlog-post-body-session.md`; a implementação permanece pendente até o baseline.


<!-- MEMORY_FIELDS
{
  "category": "su_housing_c_tech",
  "name": "visitlog_requestparam_check",
  "source_extraction_id": "5214e6d383ad4a9eb42594f955e5076f",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->