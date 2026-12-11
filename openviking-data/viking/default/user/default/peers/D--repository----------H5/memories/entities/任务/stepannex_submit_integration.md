# StepAnnex 附件提交对接排查
2026-12-11 起因故事 1546 在 src/pages/leaseContract/stepAnnex.vue 排查提交链路，确认 attachment store、submit 调用、t_appendix 上传方式并对接通用上传端点。

## 前端现状（已确认）
- 附件 store `src/stores/attachment.js`：state `files:[]`，actions `setFiles`/`addFiles`/`removeAt`/`toIds`（toIds 取 `f.id || f.uuid` 并 filter）；仅存本地 path、无上传逻辑。
- `submitForm()` 实际只调用 `submit({ id: draft.leaseContractId })`（无 attachmentIds），成功后 toast「提交成功」并 redirectTo `/pages/leaseContract/index`；此前记为带 attachmentIds 的说法已过时。
- `choose(e)` 用 `uni.chooseImage({count:9})`，临时路径连同 name push 到列表并 `attachment.addFiles`。
- `confirmSave()` 校验 draft.leaseContractId，经 `buildLeaseSavePayload` 构造 body 调 `saveLeaseContract`，toast「暂存成功」后 switchTab。
- `files` 五类：房产证、产权人身份证正面/反面、住房租赁合同、其他材料（选填）。
- `src/api/request.js`：`BASE_URL=import.meta.env.VITE_BASE_API||''`，Content-Type application/json，code=200 视为成功，非 GET 缺省 body 为 `{}`。
- `src/api/leaseContract.js`：前缀 `/leaseContract/c`，导出 loginByTicket/verificationInfo/save/detail/mine/submit/certificate/extensionSave 及 lessee/lessor/coOwner 子接口；无 uploadFile 封装。

## 上传对接决策
- 2026-12-11 用户拍板使用 common-framework 的 `POST /file/appendix/upload` 通用端点接入（推荐方案），需补前端上传封装。
- 后端称已启动但 8080 及 8081/8000/8181/9090 均探测为 DOWN/CLOSED，网关不可达，待确认真实地址或端口。
- 前端多为静态 HTML 迁移稿：硬编码姓名/地址/附件名、详情未调 detail；仓内无 VITE_*MOCK 开关；stepAnnex 需空附件列表＋上传拿 appendixId，submit 对齐 SubmitInfoDto。

## 待查
- 后端 SubmitInfoDto 字段；appendixConfigId 需按配置码查库/配置；C 端网关是否放行 `/file/appendix/*`。
- 两仓库均为 git 根，glob 被 agent-guard 拒绝，需把 path 缩到具体子目录（如 src）或先用 search 定位。

## 关联
- 后端 t_appendix 机制见 entities/t_appendix_service 与 appendix_upload_endpoints；项目总览见 story1546_lease_h5。

<!-- MEMORY_FIELDS
{
  "category": "任务",
  "name": "stepAnnex_submit_integration",
  "source_extraction_id": "aaa58d6d25684f18a7cfeb6ee49d4b51",
  "peer_id": "D--repository----------H5",
  "version": 2,
  "memory_type": "entities"
}
-->