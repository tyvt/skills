# 苏州市区租赁一件事H5
New H5 frontend repository for the story1546 C-end rental filing; pages.json defines 12 leaseContract page routes.
## Description
- Repository path: D:\repository\苏州市区租赁一件事H5, started as an empty repo for the C-end code.
- src/pages.json was read on 2026-12-09 (22 lines, 1505 bytes, revision 8300638).
- globalStyle: navigationBarTextStyle black, navigationBarBackgroundColor #FFFFFF, backgroundColor #F5F6F8, app-type h5.
## Routes (all under pages/leaseContract/)
- index = 租赁备案首页; selectIdentity = 选择申请身份; propertyVerify = 产权核验.
- stepHouseInfo = 房源信息; stepLeaser = 租赁信息; stepTenantry = 双方信息; stepAnnex = 附件提交.
- detailLeaser = 备案详情-出租方; detailTenantry = 备案详情-承租方; certificate = 备案证明.
- addPersonInfo = 新增承租方; repeatRecord = 重复备案提示.
## Relations
- C-end frontend for the story1546 requirement tracked in the story1546 Sfb Interface memory; design draft is tracked in the cend_rental_design memory.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "frontend_project",
  "name": "suzhou_lease_h5",
  "source_extraction_id": "344d95ca5dd44a1cbf25feb30e77d744",
  "version": 1,
  "memory_type": "entities"
}
-->