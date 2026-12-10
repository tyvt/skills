# Donghu Dajun Garden Phase I（记录）
Debug community and house data for 园区V2H5 on 2026-12-08.

## Community and API Results
- Debug account community: complexId 156 (东湖大郡花园一期), regionCode 320571 工业园区, subdistrictCode 320571054 金鸡湖街道, communityCode 320571401001 东湖大郡社区居委会.
- `GET /api/v2.0/maintenance/fundusage/owner/selectHousePage?pageNum=1&pageSize=100&complexId=156` returned HTTP 200 with house/balance data.
- `listComplexCommunitySubdistrictByToken`, `ctUserIdentity/listByTokenAndIdentityTypeAndIdentityStatus` and `ctAuth/profile` returned 200.

## House and Applications
- `selectHousePage` data: houseId 2911802, accountId 2947026, houseInfo 49幢1单元1101室, maintenanceBalance 15368.85 元, totalNum 10, inProgressNum 6, settledNum 4, hasAccount true, showApplyBtn true.
- `selectHousePage` had houseCode null; an earlier note recorded houseCode H320571000211980, which miniapp account endpoints used but returned 404.
- House H320571000211980 had no maintenance projects or applications; projectId=156 was not a valid maintenance project; the announcement page showed 暂无公告.
- Gateway 8201 `GET /api/v2.0/autonomy/publicity/owner/listProjectApply?projectId=156` returned 404 with HAR x-proxy-url `http://172.10.12.20:8080/v2.0/autonomy/publicity/owner/listProjectApply?projectId=156`.
- On 2026-12-08, `selectMaintenanceApplyPage?houseId=2911802` with full sign/nonce/timestamp/Authorization headers hung at the gateway (replay timeout / socket hang up); its DOM showed only the title, no list and no error, so the 10 application details could not be loaded.

<!-- MEMORY_FIELDS
{
  "category": "community",
  "name": "donghu_dajun_i",
  "source_extraction_id": "911bc39cb37a4f3790b57b6fb4dab16f",
  "source_extraction_ids": [
    "607894f853b14917bfb3efb737db2f55",
    "a43dadf8eea14218871cd4a86c4131e6"
  ],
  "version": 2,
  "memory_type": "entities"
}
-->