# 摘要
On 2026-12-10, the backend wired applicantUserId through LeaseContract.java:232, LeaseContractVerificationDto, LeaseContractSaveDto, LeaseContractCendController, and LeaseContractServiceImpl. The controller injected currentUserId() through String.valueOf, creation set the DTO value, save only overwrote non-null values, and extensionSave inherited source.getApplicantUserId().
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...故改建独立守卫的 changeSet，step1 目标不变。
19 | 5. **步骤2–4 落地**：entity `LeaseContract.java:232` applicantUserId；`LeaseContractVerificationDto`/`SaveDto` 各加 applicantUserId；Controller `propertyRightVerification`/`save` 注入 `currentUserId()→String.valueOf`；ServiceImpl 建档 `entity.setApplicantUserId(dto.getApplicantUserId())`、save update 非null才覆盖、extensionSave 继承 `source....


<!-- MEMORY_FIELDS
{
  "event_name": "applicant_flow_wiring",
  "goal": "Record applicant ID wiring",
  "summary": "On 2026-12-10, the backend wired applicantUserId through LeaseContract.java:232, LeaseContractVerificationDto, LeaseContractSaveDto, LeaseContractCendController, and LeaseContractServiceImpl. The controller injected currentUserId() through String.valueOf, creation set the DTO value, save only overwrote non-null values, and extensionSave inherited source.getApplicantUserId().",
  "ranges": "11-13",
  "source_extraction_id": "59bb1de78caf4d37acbb85810200745e",
  "version": 1,
  "memory_type": "events"
}
-->