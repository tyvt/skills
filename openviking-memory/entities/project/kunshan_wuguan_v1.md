# 昆山物管前端（zhi1-web-admin H5）
昆山物管 H5 后台前端是苏州昆山物管物业平台的前端子模块，用于维修资金等业务的缺陷修复与禅道回写。

## 项目信息
- GitLab 项目为 `gitlab.zhi.com-zhi-suzhou-kunshan-wuguan-fe-zhi1-web-admin-h5-g-unlimited`，当前分支 `main/v1.47.1`。
- 本地代码路径 `D:\repository\昆山G\`，交接文档目录 `D:\plan\昆山G\`。
- 与太仓、惠山等同源项目共享 zhi1-web-admin H5 代码及 `estate/maintainproject` 等模块。

## 任务与修复
- 禅道任务 1736（`index.php?m=task&f=view&id=1736`，2026-12-04 重新激活）要求维修项目审核打回后自动下载问题告知书。
- 根因：旧实现走打印模板链 `getPrintInfo` + `decorateWorldToPdf` 下载失败（截图 25836 显示“未能自动下载问题告知书”）；改用专用接口 `GET /estate/maintainproject/downloadRejectPdf?projectId=`。
- 改动：`src/api/usage/maintainProject.js` 新增下载 API；`utils/rejectNoticeDownload.js` 改用专用接口（含 blob 校验、文件名回退、revokeObjectURL）；`detail.vue` 的 getInfo.msg 与 reject-success 两个触发点未动。
- 验证：`npm run build` 通过（exit 0），语法检查通过；仓内无 eslint 二进制故未执行 eslint。
- 提交 `a3dd391bc` 已推送到 `main/v1.47.1`，`git ls-remote` 与本地 HEAD 一致。

## 禅道回写与交接
- Task writeback requirement: set status to `done` (not `finished`), fill consumed work hours, assign to openedBy (`guoqiang`), and write a three-part comment (root cause + fix + commit hash).
- 2026-12-04 在成本 1.01M 触发 P0 交接，写 9 节交接文档 `D:\plan\昆山G\HANDOFF-CHAIN-task1736-reject-notice-download-hop1-20261204-1700.md`。
- 下一跳 `session-3be2c99a...` 于 16:57:43 触发（hop1/10），将独立完成禅道回写并回查两表核对。
- 用户明示豁免浏览器验证，确认后一路做到提交推送 + 回写禅道，不再二次询问；回写禅道为交接时唯一未完成项。

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "kunshan_wuguan_v1",
  "source_extraction_id": "d261c4c8e86440f898e51cf73e0efdf9",
  "version": 2,
  "memory_type": "entities"
}
-->