# ZenTao Bug 7315 Missing On-Site Photo Tip
ZenTao bug 7315 covers missing on-site photo prompts in all image-upload areas of the Su housing handheld H5 repair and service work orders; it was opened on 2026-12-07 and assigned to tiany.

## Bug Basics
- Link: `http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7315`; title: `【苏住房手持端H5】报事报修工单相关需要上传图片的地方都缺少现场照片提示词`.
- `type=codeerror`, `status=active`, `severity=3`, `resolution` empty, `product=35`, `project=141`, `execution=142`.
- `openedBy=zhunan`, `assignedTo=tiany`; the bug was opened and assigned on 2026-12-07 15:57:56; `zt_action` had only opened/assigned actions (ids 106245/106246, actor zhunan) and no comment.
- On 2026-12-07 17:54:54, zhunan reactivated the bug (`activatedCount=1`; 5 attachments 26043/26045/26051/26065/26108; 4 actions) with two new requirements: the tip must be red, not pink, and the original upload restriction hint must be removed.
- Conclusion: this is a multi-page UI copy change adding `现场拍照` next to image-upload titles.

## Screenshots And Requirements
- [Steps] All image-upload places in repair/service work orders lacked the on-site photo prompt; [result] screenshot file 26043 was attached.
- [Expected] Add `现场拍照` beside upload images for service/repair return, progress feedback, reply, and completion operations, and for patrol, maintenance, and annual inspection content maintenance; sample file 26045 was attached.
- On 2026-12-07, screenshot annotations said `上传提示词去除 改成现场拍照` and `这个不要了`, pointing to the restriction `最多上传9张图片，每张图片不超过5M，仅可上传jpg/jpeg/png` and requiring it to be removed and replaced by `现场拍照`.
- Attachments file 26043 (`2829a920689c61209aafa821c88ec65dc65c3008599f0b17c6c99ea41d319d48.png`) and 26045 (`image.png`) were downloaded to `D:/禅道附件/bug/7315/`.
- File 26043 showed the current mobile `我要报修` form with `请上传图片 1/9`, an arrow annotation `缺少现场拍照的提示词`, event classification `报修/测试报修1202`, room `苏住房生产验证小区1幢一单元101`, content `0/200`, a green vConsole, `test市住建`, `189****1233`, and return/submit controls; file 26045 showed the expected small red-pink `现场拍照` beside `请上传图片`, before the `1/9` counter and opposite the `+` upload box, with an uploaded building thumbnail whose time/location watermark was unreadable. A 2026-12-07 `报事详情` reply-dialog screenshot showed `附件：` plus red `现场拍照`, circled restriction text with the annotation `上传提示词去除 改成现场拍照`, and watermark `测试项目经理 20261207`.

## Implementation And Work Items
- Workspace was `D:\repository\物业手持B端` (Vue/H5); a worktree-snapshot start snapshot and repository structure review were performed.
- `repair/submit.vue` is the shared submit page for service/repair (`orderType` 1/2), so there was no separate service initiation page omission.
- Plan `D:/plan/物业手持B端/bug7315-scene-photo-20261207.md` was approved (90/100, model `auto/hy4flash-free`, 0 P0), `approved_sha256=e28a679a24b30d5ee3be880f7aefce3235e6a04edb5b977ca4bd486e5c8b3d12`, `approved_version=2`, and the user confirmed implementation.
- On 2026-12-07 16:29:55 +0800, ty (`example@example.com`) committed `bbab932c8b779e3e0b0683d18b3ce4bda1b1adc1` (`fix: bug7315 图片上传区增加现场拍照粉色提示(5处)`) adding `<text class="scene-photo-tip">现场拍照</text>` and pink small-text style (`font-size 24rpx`, `color #FF6B81`, `margin-left 16rpx`) in `repair/submit.vue`, `RejectDialog.vue`, `ReplyDialog.vue`, `CompleteDialog.vue`, and `record/add.vue`; git diff was 5 files changed, 40 insertions(+), 5 deletions(-). An earlier record also mentioned `2e8a29e`.
- Upload restriction hints still remained in `ReplyDialog.vue:15`, `TransferDialog.vue:32` (`.transfer-upload-tip`), `TransferKnowledgeDialog.vue:35` (最多5张), and `UrgeDialog.vue:32` (`.urge-upload-tip`); reviewers said maintenance/annual `typeLabel` screenshot coverage was insufficient and the five local pink styles should use a shared color/small-text class. Backend build job `bash-de3598f86d844d0e` was pending, and real-device screenshot verification and ZenTao write-back were incomplete.

## Verification And Follow-ups
- The repair submission page visibly showed the tip beside the image-upload prompt, matching the ZenTao sample; evidence screenshot was `C:/Users/Administrator/AppData/Local/Temp/zentao-7315/submit-scene-photo-20261207-162746.png`.
- The re-review chain `bug7315-redtip` (hop=2/10) required changing `#FF6B81` to red `#FF4D4F` in 5 occurrences and removing original upload hints; plan `D:/plan/物业手持B端/bug7315-redtip-hop2.md` was created, `dist` was still an old build, and a 2026-12-07 check found 5 `#FF4D4F` occurrences across the 5 targets.
- On 2026-12-07, a later repair-submit check with screenshot `C:/Users/Administrator/AppData/Local/Temp/zentao-7315/repair-submit-20261207-191742.png` reported page title `我要报修`, a light red/pink `现场拍照` beside `请上传图片`, and no `最多上传9张图片，每张图片不超过5M` or `请上传 大小不超过 5MB` upload prompts.
- `record/add.vue`'s upload area appears in later step forms after selecting a patrol program; a 2026-12-07 source check showed line 144 with `{typeLabel}图片`, a required star, and `<text class="scene-photo-tip">现场拍照</text>`.
- On 2026-12-07, `dist/assets/pages_facility-issue-detail.d05841ef.js` showed 5 occurrences of `最多上传9张图片，每张图片不超过5M，仅可上传jpg/jpeg/png` and 3 of `现场拍照`; `dist/assets/pages_facility-record-add.c0ac85ca.js` had 1 `现场拍照`, and `dist/assets/pages_facility-repair-submit.7f974355.js` had 1 `现场拍照` plus 1 `请上传图片`. UI login failed because `agent-browser click` caused a double request and consumed the captcha on the second request; login via API was validated with HTTP 200 and `accessToken`.


<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7315",
  "source_extraction_id": "308a817fb9d94f6fb2699b53b2166f89",
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "version": 5,
  "memory_type": "entities"
}
-->