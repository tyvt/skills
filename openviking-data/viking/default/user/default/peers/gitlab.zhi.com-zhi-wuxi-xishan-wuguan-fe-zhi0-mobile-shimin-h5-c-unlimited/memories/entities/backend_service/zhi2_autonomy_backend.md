# zhi2-autonomy Backend
The local `D:/repository/estate-manage/zhi2-autonomy/zhi2-autonomy-server` backend service provides decision result endpoints used by the Wuxi Xishan owner H5.

## Decision Endpoints
- `APPDecisionController.java` exposes `POST /autonomy/AppDecision/getMaintainResult`, which returns `JsonResult.success(appDecisionService.getMaintainResult(decisionView))`.
- The `APPDecisionService` interface declares `DecisionView getMaintainResult(DecisionView decisionView)`.
- A search also located a `/manage/getMaintainResult` mapping near `APPDecisionController.java:311`.

## getMaintainResult Flow
- `APPDecisionServiceImpl.getMaintainResult` reads `decisionId`, loads the `Decision` through `decisionMapper.selectTMfOwnerDecisionByDecisionId`, and copies its properties into the returned `DecisionView`.
- When `decisionWeightCalculateVersion.equals("v2")`, the method calls `selectOptionH5V2`; otherwise it calls `selectOptionH5` to populate previously selected option IDs.
- The method then calls `maskPlayerNames(decisionView)` before returning the view.

## Related Result Code
- Search located `selectOptionH5` setting `decisionOptionResponseAllList` around `APPDecisionServiceImpl.java:518`, `selectOptionH5V2` beginning around line 522 and setting that list around line 609, and `maskPlayerNames` around line 623.
- `getSortResult` derives `idNumber` from the request or logged-in user, reads `decisionRangeId`, clears signatures for responses not belonging to the current player IDs, sets `decisionResponseList`, sets `decisionOptionResponseList` via `listLastDecisionOptionResponse`, and calls `setMyOptionList`.
- `DecisionView.java` is under `D:/repository/estate-manage/zhi2-autonomy/zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/app/domain/appDto/DecisionView.java`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited",
  "category": "backend_service",
  "name": "zhi2_autonomy_backend",
  "source_extraction_id": "b73ce9a112a14f72908fc571841e8e0c",
  "version": 1,
  "memory_type": "entities"
}
-->