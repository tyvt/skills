# Bug 7300（记录）
Bug 7300 is an active ZenTao code error reported on 2026-12-07: in maintenance fund refund details, selecting the refund scope and clicking the Refund Interest Calculation button did not open the refund interest dialog.

## Basic Information
- Title: 【姑苏维修资金】维修资金退款详情，勾选退款范围后，点击“退款利息计算”按钮，没弹出退款利息计算弹框来。
- Type: codeerror; severity: 1; priority: 1; status: active.
- Project: 259; product: 17; module: 407 (Maintenance Fund Refund); execution: 260; task: 2903.
- Reported by zszhangguojian on 2026-12-07 09:48:42; assigned to tiany at the same time; deadline: 2026-12-08.

## Reproduction And Evidence
- Steps: select the refund scope, then click the button labeled “退款利息计算” (Refund Interest Calculation); the refund interest dialog did not open.
- Reproduction URL: http://unlimited.g.h5.admin.web.v2.maintain.gusu.suzhou.test.zhi.com/#/maintenance/refund/refund/2129752015769251841?formMode=view
- The page was maintenance fund refund detail in read-only mode (`formMode=view`); the reproduction GIF showed user “管理员%” and navigation “ST维修资金-苏住房智慧物业ST”.
- Evidence included file 25972 (123.gif), cached at D:\禅道附件\bug\7300\file25972_123.gif, and diagnosis screenshots in `C:/Users/Administrator/AppData/Local/Temp/zentao-7300/` named `repro-nodialog-20261207-105500.png`, `dialog-open-20261207-105800.png`, and `dialog-visible-20261207-110100.png`.

## Root Cause Investigation
- Initial checks showed the `.refund-interest-dialog` wrapper had `display: none`, no visible `.el-dialog__wrapper`, and no JavaScript console errors.
- A direct JS click changed the wrapper to `display: ""` with `v-modal=1`; the earlier a11y `@e38` click did not reliably trigger it.
- After opening, the a11y tree exposed date/rate fields, a Calculate Interest button, interest columns, Cancel, disabled Confirm Interest, and Close; the visible screenshot still showed the page dimmed without dialog content.
- Geometry checks showed the inner dialog at 900×341 with opacity 1, no transform, and correct z-index, but the `.refund-interest-dialog` wrapper rect was width 0; the investigation suspected `fit-content`/`zsSize` handling in `zs-dialog.vue` from commit `089b59e61`.

## Related Observations
- Observed mismatch: the receiving bank was labeled “中国工商银行股份有限公司俄罗斯人民币业务清算行” while the payee name was “中国工商银行”, suggesting a data mismatch.
- Refund applicant name/phone, refund reason, and remarks were all “-”.
- In read-only mode, Edit, Submit, + Add, and Refund Interest Calculation remained visible/enabled; Delete was greyed out.

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7300",
  "source_extraction_id": "bb6d834bfb5a4ce98ea25992a85c3c5a",
  "version": 2,
  "memory_type": "entities"
}
-->