# Personal Housing Rental Filing C-End（记录）
This is the C-end personal housing rental filing UI work with design pages, an empty target H5 repository, and a reference frontend under 宿迁苏服办.

## Paths
- Target repository is D:/repository/苏州市区租赁一件事H5; the 2026-12-09 listing showed no files.
- Reference frontend with source is D:/repository/宿迁苏服办.
- Design source is C:/Users/Administrator/Downloads/C端租赁/C端租赁 with 17 numbered folders (1-5 and _1-_12), each containing code.html.

## Design Pages
- Formal flow pages are 1 "步骤1：产权核验 — 个人住房租赁备案", 2 "步骤1：房源信息 — 个人住房租赁备案", 3 "步骤2：租赁信息 — 个人住房租赁备案", 4 "步骤3：双方信息 — 个人住房租赁备案", and 5 "步骤4：附件上传与提交 — 个人住房租赁备案"; pages 1 and 2 are both labeled step 1, which needs content verification.
- Auxiliary pages are _1 "个人住房租赁备案", _2 "个人住房租赁备案", _3 "备案申请详情 — 个人住房租赁备案" with heading "备案详情", _4 "驳回详情 — 个人住房租赁备案" with heading "驳回详情", _5 "备案详情 — 个人住房租赁备案" with heading "备案详情", and _6 "提交成功弹窗 — 个人住房租赁备案" with heading "备案申请已提交".
- Additional auxiliary pages are _7 "备案证明 — 个人住房租赁备案" with heading "备案证明", _8 "新增承租方（个人） — 个人住房租赁备案" with heading "新增承租方", _9 "新增承租方（单位） — 个人住房租赁备案" with heading "新增承租方", _10 "重复备案提示弹窗 — 个人住房租赁备案" with heading "检测到重复备案", _11 "选择申请身份弹窗 — 个人住房租赁备案" with heading "请选择您的申请身份", and _12 "暂存确认弹窗 — 个人住房租赁备案" with heading "是否暂存当前申请？".

## Reference Frontend
- Lease flow pages are under D:/repository/宿迁苏服办/src/pages/leaseContract, including addAgent.vue, addPersonInfo.vue, contractInfo.vue, detailAgent.vue, detailAnnex.vue, detailLeaser.vue, houseInfo.vue, illustrate.vue, index.vue, stepAnnex.vue, stepHouseInfo.vue, stepLeaser.vue, stepStipulation.vue, and stepTenantry.vue.
- Related pages include src/pages/applicationRecord (index.vue, detail.vue, components), publishHouse (errorTip.vue, publishStatus.vue, type.vue, verification.vue), and commonNew components (ImageUploader.vue, ZsButton.vue, ZsImage.vue, ZsPicker.vue, ZsVideo.vue, baseCard.vue, bottomBtn.vue, stepSchedule.vue).
- API files exposed by src/api include common.js, config.js, file.js, gateway.js, index.js, publishHouse.js, and modules; common.js mainly contains login, dictionary, presale, house-price, transaction, contract, and createsign requests.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "rental_filing_ui",
  "source_extraction_id": "c72f8502db5a43fc96736d377b31b406",
  "version": 1,
  "memory_type": "entities"
}
-->