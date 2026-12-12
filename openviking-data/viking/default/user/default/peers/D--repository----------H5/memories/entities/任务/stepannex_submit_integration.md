# StepAnnex 附件提交对接排查
2026-12-11 因故事 1546 在 src/pages/leaseContract/stepAnnex.vue 排查提交链路，确认 attachment store、submit 调用、t_appendix 上传方式并接入通用上传端点。

## 前端与数据链路
- `src/stores/attachment.js`：state `files:[]`，actions `setFiles`/`addFiles`/`removeAt`/`toIds`；`toIds` 取 `f.id || f.uuid` 并 filter，files 元素需含上传后的 `AppendixVo.id` 才能进入 `LeaseContractSaveDto.attachmentList`。
- `submitForm()` 实际只调用 `submit({ id: draft.leaseContractId })`，成功后 toast“提交成功”并 redirectTo `/pages/leaseContract/index`；此前记为带 attachmentIds 的说法已过时。
- `confirmSave()` 校验 `draft.leaseContractId`，经 `buildLeaseSavePayload` 调 `saveLeaseContract`，toast“暂存成功”后 switchTab。
- 早期排查记录称 `choose(e)` 用 `uni.chooseImage({count:9})` 临时路径连同 name push 并 `attachment.addFiles`，当前上传实现见 `stepAnnex_vue`。
- 前端多为静态 HTML 迁移稿，仍有硬编码姓名/地址；详情页未调 `detail`，仓内无 `VITE_*MOCK` 开关。
- 当前附件行渲染、五类附件、上传与删除绑定、无硬编码文件名复核结果见 `stepAnnex_vue`，本任务记录不再重复。

## 请求与上传决策
- `src/api/request.js`：`BASE_URL=import.meta.env.VITE_BASE_API||''`，`.env` 中 `VITE_BASE_API` 为空；Content-Type 为 application/json，code=200 视为成功，非 GET 缺省 body `{}`，请求不挂 token（identity store 有 token 但未使用）。
- `src/api/leaseContract.js`：前缀 `/leaseContract/c`，导出 loginByTicket/verificationInfo/save/detail/mine/submit/certificate/extensionSave 及 lessee/lessor/coOwner 子接口；无 uploadFile 封装。
- 2026-12-11 用户拍板使用 common-framework 的 `POST /file/appendix/upload` 通用端点接入，busCode=`zlhtba`，appendixConfigId 按配置码查，需补前端上传封装。
- 后端实际在 9213 已启动并证实可用（PID 32280，C 端接口全部 code=200），推翻此前“网关不可达/无上传接口”的过时判断。
- `/file/appendix/upload`、`/file/appendix/uploadAnonymous` 与 `/file/appendixConfig/*` 的登录态和 token 约束见 `appendix_upload_backend`。

## 验证、缓存与待查
- 2026-12-11 构建通过，`DONE Build complete.`；`dist/build/h5` 的 `index.html` 与 `assets` mtime 为 15:51:05；浏览器旧页由静态资源 `expires 7d` 缓存导致，详见 `stepAnnex_vue`。
- 2026-12-11 agent-browser 在 PowerShell 中直接 `click @e40` 报 `Missing arguments for: click`，给 `@e40` 加引号后执行成功。
- 本地 suzhou-lease-h5/local 端口 8202，前端 `http://localhost:8202/`，后端网关 `http://127.0.0.1:9213`；nginx 启动后 8202 HTTP 200。
- 待查：后端 SubmitInfoDto 字段；C 端网关是否放行 `/file/appendix/*`（nginx 需补 `/file/` 代理）。
- 两仓库均为 git 根，glob 被 agent-guard 拒绝；大目录 grep 必须走 `orchestrate op:"full"`，`op:"tool"` 只做文本加工，确需直跑窄命令时先缩到单文件/单模块。
- 为真实上传测试需 seed `leaseContractId` 与 token；浏览器无 Pinia global/persisted state，仅 localStorage 有 `__DC_STAT_UUID`；uni-app 根节点 `rootTag=DIV`，键为 `_vnode`/`__vue_app__`，`__VUE_INSTANCE_SETTERS__` 为 object，可继续尝试从 Vue app root 触达 store。
- 后端 t_appendix 机制见 `t_appendix_service` 与 `appendix_upload_endpoints`，总览见 `story1546_lease_h5`，网关见 `lease_h5_gateway`。

<!-- MEMORY_FIELDS
{
  "category": "任务",
  "name": "stepAnnex_submit_integration",
  "source_extraction_id": "636240de28a24910b3d4e54c25dc05b3",
  "peer_id": "D--repository----------H5",
  "version": 5,
  "memory_type": "entities"
}
-->