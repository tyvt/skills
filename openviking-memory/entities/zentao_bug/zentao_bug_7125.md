# 禅道缺陷 7125
禅道缺陷 7125「其他缴款-缴款网点未过滤承办银行」于 2026-12-01 完成根因定位、计划审核确认与代码修复，eslint 与生产构建通过并打通 UAT 验证隧道；实机登录验证码受阻后按硬交接停手，代码未提交、禅道未回写。

## 问题与根因
- 链接 http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7125；苏州市房地产监测V3「其他缴款」页选中承办银行「中国农业银行」后，「缴款网点」弹窗仍列出全部 133,819 条（工商银行北京、带「全部数据」标签），未按承办银行过滤。
- 根因：`supervision/deposit/other_record/detail.vue:573-577` 的 `showBranchName()` 调用 `openUnionBankBranchSelect` 时只传 `workBankId`、未传 `bankName`，弹窗退化为全量网点；与已修复的 bug 6164 同源，6164 的已知正确修复在 line 507 传了 `bankName`。
- 修复：按 6164 模式在 `showBranchName()` 补 `bankName: this.form.bankName`（`form.bankName` 即当时可选的承办银行值）；确认 `outQuery`(isStart, line 152) 与 `bankName`(line 167) 可同时合入、互不冲突。本地 `PaymentOutletDialog.vue` 非本次问题弹窗。

## 验证与门控
- 计划审核 92/100 通过并获用户确认后落地单行修复；eslint 0 error（20 个既有 warning 与本改动无关），生产构建 EXIT=0。
- 本地网关 `127.0.0.1:8080` 未监听（HTTP=000），所有环境共用它导致 UAT 无法登录验证码；`.env` 中的远程 dev 后端可达，`VITE_APP_PROXY_ADDRESS` 已指向它，应用经 nginx `/api/v3.0` 走本地网关。
- 依既有先例临时把 8103 vhost 的 API upstream 从死掉的 8080 切到 dev 网关并 reload，且把 conf 强制的 `Host: 127.0.0.1` 改为远端域名后隧道打通；验证码真实端点为 POST `/api/v3.0/code`（`/api/v3.0/system/code` 需 token）。
- 手工读图两次误判验证码、OCR solver 无输出，实机登录与截图证据未完成。

## 交接与遗留
- 触达硬交接阈值后写交接文档 `D:\plan\苏州市房地产监测V3\HANDOFF-CHAIN-zentao7125-otherpay-bankfilter-hop1-20261201-0959.md`，排程下一跳 hop1/10（schedule-4b1906ce…，09:59:57 投递，target=new_once）。
- 待办：实机登录验证+截图证据→用户确认→提交推送+禅道回写→恢复 nginx→清理产物；代码改动未提交、禅道未回写。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7125",
  "source_extraction_id": "22655e0bf815457dba41638167ca200b",
  "version": 1,
  "memory_type": "entities"
}
-->