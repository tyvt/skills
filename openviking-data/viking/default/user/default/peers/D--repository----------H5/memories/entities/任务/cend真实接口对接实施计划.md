# C端真实接口对接实施计划（Story1546）
2026-12-11 批准的苏州市区租赁一件事 H5 取消 Mock、全页面对接 C 端真实接口的实施计划文档；request.js + leaseContract.js 已封装真实请求，需将展示、暂存/提交与后端 VO/DTO 对齐。

## 文档元数据
- 路径：D:\plan\苏州市区租赁一件事H5\cend-real-api-all-pages.md
- 标题：取消页面 Mock/静态稿，全链路对接 C 端真实接口；session=cend-real-api-all-pages
- 状态 approved、human_confirmed=true、approved_version=1
- approved_sha256=bc869aac2f926309f0d598335e42528851e41cad3f83fe206fb924c46c7756d4
- 目标：取消 Mock，所有页面走真实 `/leaseContract/c` 接口（Story1546）

## 现状与证据
- 仓内无 VITE_*MOCK 开关，request.js:6 的 VITE_BASE_API 同源无 mock 分支；index.vue:41 列表已调 mine()，openItem 带 id 跳详情
- detailLeaser.vue:6 已 import detail 但未 onLoad，state/进度/模板静态；detailTenantry.vue:5-6 无 API，state/reason 硬编码
- certificate.vue:8 info 硬编码、getCertificate 入参缺 id、URL 字段为 certificateUrl（CendCertificateVo.java:22）
- stepTenantry.vue:10-11 Mock 当事人未调 list；stepHouseInfo.vue:135-139 坐落/证号写死未调 verificationInfo；stepAnnex.vue:13-18 附件 Mock 文件名
- 后端：LeaseContractCendController.java:100-134 的 verificationInfo/detail 返回 C 端 VO；LeaseContractSaveDto.java:89-103 含 attachmentList/lessorList/lesseeList；propertyVerify.vue 已对接产权核验与 save

## 实施方案
- leaseContractForm.js：日期格式化、详情/核验映射、buildLeaseSavePayload
- stepHouseInfo.vue：verificationInfo + coOwner.list/save 并绑真实字段；stepLeaser.vue：字段映射 LeaseContractSaveDto 并暂存 save
- stepTenantry.vue：lessor.list/lessee.list 去 Mock 并暂存整组当事人；stepAnnex.vue：空附件列表 + 上传拿 appendixId，submit 对齐 SubmitInfoDto
- detailLeaser/detailTenantry.vue：onLoad + detail 绑 statusLabel/progress/rejectReason；certificate.vue：按 id 调 detail+certificate 并预览/下载 certificateUrl
- repeatRecord.vue：路由参数与延续登记去静态编号；各步暂存弹窗统一 save（对齐 propertyVerify.confirmSave）；不新增 Mock 环境变量

## 验证计划
- 执行 npm run build:h5
- 用 agent-browser 验证首页列表与详情非 demo 文案
- 截图确认后提交推送


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "任务",
  "name": "cend真实接口对接实施计划",
  "source_extraction_id": "9093f6b0376743e888a19a067f3be5e5",
  "version": 1,
  "memory_type": "entities"
}
-->