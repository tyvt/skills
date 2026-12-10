# 摘要
# ZenTao Bug 7300 Refund Interest Dialog Not Opening
ZenTao bug 7300 is a codeerror defect in zhi2-web-admin (Suzhufang) refund details; as of 2026-12-07 the failure was narrowed to a zs-dialog wrapper and stacking issue, but the root cause is unconfirmed and no code was changed.

## Defect and Reproduction
- Type codeerror, severity 1, assigned to tiany, deadline 2026-12-08; attachment 123.gif exists.
- Reproduction: Maintenance funds to Fund refund to Maintenance fund refund detail; in formMode=view read-only state, selecting a refund scope and clicking "Refund interest calculation" produced no visible dialog.
- Earlier evidence included the ticket, notes, attachment, screenshots, and deployment panel address/account; branch develop/v2.6.2-suzhufang-maintain had a clean working tree.

## Code Chain and UI Anchors
- RangeTable.vue:5 button `:disabled="!selection.length" @click="showInterestDialog = true"`; RangeTable.vue:28 mounts `<RefundInterestDialog :visible.sync="showInterestDialog" ...>`.
- RefundInterestDialog.vue:2 uses `<zs-dialog ... header="Refund Interest Calculation" zs-size="common" fit-content ...>`; zs-dialog.vue:39 passes `$attrs.visible` through to `el-dialog`.
- `selection` / `handleSelectionChange` come from table.js via subTableMixins and are fully defined; button display is controlled by `bizState == '0'`.
- RefundInterestDialog props are `refundApplyId` required string/number and `refundIds` array; the form has an interest date and annual interest rate plus a calculate action, with cancel and confirm actions in the footer.
- Scoped CSS sets a max-width of `calc(100vw - 32px)` on the inner dialog, full-width/min-width-zero content, and a wrapping flex form with 16px gap; zs-dialog CSS sets `.common .el-dialog` width 900px, `.medium` 1300px, `.mini` 616px, max-height 92vh, and listener/ResizeObserver height adjustment.

## 2026-12-07 Findings
- Reproduction confirmed that the button enables and the `.el-dialog` child exists at 900×341 at x=0,y=120 while the wrapper has width:0; computed wrapper insets returned "0px", "0px", "0px", "".
- `elementFromPoint(450,290)` returned `v-modal`, indicating the modal mask paints above the dialog; this was described as a stacking-context trap, and an ancestor-chain check was planned.
- Main suspicion remains commit 089b59e61 (2026-11-23, bug 7254 "dialog style display issue") adding `zs-size="common"`, `fit-content`, and scoped `:deep()` CSS; another possibility is that the test dist was not rebuilt.
- A repository scan of 2785 files matched 0 items; the first ancestor-chain browser command failed because `|` in the JS string was interpreted as a shell pipe, so a temporary walk.js script was created.

## Status and Continuity
- Root cause remains unconfirmed and no code was changed; earlier blockers were local port 8167 connection refused and the public domain returning ERR_BLOCKED_BY_CLIENT.
- Earlier completed evidence included the ticket, notes, attachment, screenshots, and deployment panel address/account.
- A handoff was triggered at the hard cost threshold before the ancestor-chain check; file `HANDOFF-CHAIN-bug7300-refund-interest-dialog-hop2-20261207-105930.md` was created under the plan directory for the Suzhufang workspace for chain_id `bug7300-refund-interest-dialog`, hop 2, with DTSTART `20261207T105945`.
- The next-step intent was to read the handoff and schedule the next hop; schedule completion was not confirmed in the captured conversation.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7300",
  "source_extraction_id": "36741891b956460399a46de013b8f71d",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->