# Hazard Disposal Feedback Photo Required（记录）
In Suzhufang G, the hazard disposal feedback dialog's disposal photo field was made required and its extra hint removed in both feedback and completion modes.

## Requirement
- Bug 7100 (隐患处置-反馈进度弹窗): make 处置照片 (disposal photo) required and remove the second-line hint 照片选填，可上传整改过程照片。
- User expanded scope by explicit choice: also remove the completion-mode hint 处置完成至少上传 1 张整改后照片。
- Acceptance: feedback mode shows required star; both custom second-line hints gone; empty submit blocked; completion mode otherwise unaffected.

## Implementation and Verification
- Star retained on 处置照片 in both 反馈进度 and 处置完成 dialogs; only the upload box native size/format hint remains.
- Empty submit is blocked by the validation error 请上传处置照片 in both modes.
- Verified live with agent-browser screenshots; npm test build exit 0 and eslint exit 0.

## Resolution
- Submodule commit a205ac622 pushed on develop/v2.6.2-suzhufang; parent repo gitlink ac1c3e6 pushed; both local=remote and ahead=0.
- ZenTao bug 7100 written back: status=resolved, resolution=fixed, resolvedBy=tiany, assignedTo=lichandan, verification images attached as fileIDs 25018 and 25019; transaction committed and DB session closed.
- Only the two bug7100 files were committed despite other dirty files from concurrent tasks in the worktree; build redone after commit so version.json gitHash matched HEAD.

## Attribution
- Project: Suzhufang G (zhi2-web-admin-h5-g-unlimited); chain_id=bug7100-hazard-photo-required.

<!-- MEMORY_FIELDS
{
  "category": "suzhufang_g",
  "name": "hazard_photo_required",
  "source_extraction_id": "010558c3393a4c869c28bc6572ce962d",
  "version": 1,
  "memory_type": "entities"
}
-->