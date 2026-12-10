# Falha de endpoints no gateway（记录）
Em 2026-12-08, a captura HAR no gateway 8201 registrou 404 em vários endpoints de manutenção e em /api/v2.0/autonomy/publicity/owner/listProjectApply?projectId=156, enquanto as chamadas diretas às portas 9606 e 9605 funcionavam.
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: There's a built-in network recorder. Let me start HAR capture, reload the page (to capture initial API calls), and inspect the requests.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
✓ HAR recording started
http://localhost:8201/#/pages_common/announcement/index
=== API requests ===
[10388.246] GET http://localhost:8201/api/v2.0/system/dictData/listByType/app_amount_type (XHR) 200
[10388.247] GET http://localhost:8201/api/v2.0/maintenance/miniapp/account/detail (XHR) 404
[10388.248] GET http://localhost:8201/api/v2.0/property/complex/listComplexCommunitySubdistrictByToken (XHR) 200
[10388.249] GET http://localhost:8201/api/v2.0/security/ctAuth/profile (XHR) 200
[10388.250] GET http://localhost:8201/api/v2.0/property/ctUserIdentity/listByTokenAndIdentityTypeAndIdentityStatus?identityType=1&identityStatus=2 (XHR) 200
[10388.251] GET http://localhost:8201/api/v2.0/maintenance/miniapp/account/dealPage?pageNum=1&pageSize=10&fundType=ALL (XHR) 404
[10388.254] POST http://localhost:8201/api/v2.0/property/ctUserIdentity/listByUserIdAndIdentityTypeAndIdentityStatus (XHR) 200
[10388.290] GET http://localhost:8201/api/v2.0/maintenance/miniapp/account/detail?houseCode=H320571000211980 (XHR) 404
[10388.291] GET http://localhost:8201/api/v2.0/property/complex/listComplexCommunitySubdistrictByToken (XHR) 200
[10388.292] GET http://localhost:8201/api/v2.0/security/ctAuth/profile (XHR) 200
[10388.293] GET http://localhost:8201/api/v2.0/property/ctUserIdentity/listByTokenAndIdentityTypeAndIdentityStatus?identityType=1&identityStatus=2 (XHR) 200
[10388.295] GET http://localhost:8201/api/v2.0/maintenance/miniapp/account/dealPage?pageNum=1&pageSize=10&fundType=ALL&houseCode=H320571000211980 (XHR) 404
[10388.297] POST http://localhost:8201/api/v2.0/property/ctUserIdentity/listByUserIdAndIdentityTypeAndIdentityStatus (XHR) 200
[10388.334] GET http://localhost:8201/api/v2.0/maintenance/miniapp/account/detail?houseCode=H320571000211980 (XHR) 404
[10388.335] GET http://localhost:8201/api/v2.0/property/complex/listComplexCommunitySubdistrictByToken (XHR) 200
[10388.336] GET http://localhost:8201/api/v2.0/security/ctAuth/profile (XHR) 200
[10388.337] GET http://localhost:8201/api/v2.0/property/ctUserIdentity/listByTokenAndIdentityTypeAndIdentityStatus?identityType=1&identityStatus=2 (XHR) 200
[10388.339] GET http://localhost:8201/api/v2.0/maintenance/miniapp/account/dealPage?pageNum=1&pageSize=10&fundType=ALL&houseCode=H320571000211980 (XHR) 404
[10388.341] POST http://localhost:8201/api/v2.0/property/ctUserIdentity/listByUserIdAndIdentityTypeAndIdentityStatus (XHR) 200
[10388.361] GET http://localhost:8201/api/v2.0/property/complex/listComplexCommunitySubdistrictByToken (XHR) 200
[10388.362] GET http://localhost:8201/api/v2.0/security/ctAuth/profile (XHR) 200
[10388.363] GET http://localhost:8201/api/v2.0/property/ctUserIdentity/listByTokenAndIdentityTypeAndIdentityStatus?identityType=1&identityStatus=2 (XHR) 200
[10388.364] POST http://localhost:8201/api/v2.0/property/ctUserIdentity/listByUserIdAndIdentityTypeAndIdentityStatus (XHR) 200
[10388.370] GET http://localhost:8201/api/v2.0/autonomy/publicity/owner/listProjectApply?projectId=156 (XHR) 404

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "Falha de endpoints no gateway",
  "goal": "Registrar falhas de API",
  "summary": "Em 2026-12-08, a captura HAR no gateway 8201 registrou 404 em vários endpoints de manutenção e em /api/v2.0/autonomy/publicity/owner/listProjectApply?projectId=156, enquanto as chamadas diretas às portas 9606 e 9605 funcionavam.",
  "ranges": "0-20",
  "source_extraction_id": "b1e208621baf45149e284589d8013ae4",
  "version": 1,
  "memory_type": "events"
}
-->