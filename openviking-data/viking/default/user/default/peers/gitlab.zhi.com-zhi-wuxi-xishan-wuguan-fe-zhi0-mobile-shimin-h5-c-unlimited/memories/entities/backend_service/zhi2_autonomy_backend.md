
# zhi2-autonomy 后端
本地的 D:/repository/estate-manage/zhi2-autonomy/zhi2-autonomy-server 后端服务提供了供无锡西山业主 H5 使用的决策结果接口。

## 决策接口
- APPDecisionController.java 暴露了 POST /autonomy/AppDecision/getMaintainResult，它返回 JsonResult.success(appDecisionService.getMaintainResult(decisionView))。
- APPDecisionService 接口声明了 DecisionView getMaintainResult(DecisionView decisionView)。
- 检索还发现 APPDecisionController.java:311 附近存在 /manage/getMaintainResult 的映射。

## getMaintainResult 流程
- APPDecisionServiceImpl.getMaintainResult 读取 decisionId，通过 decisionMapper.selectTMfOwnerDecisionByDecisionId 加载 Decision，并把它的属性复制到返回的 DecisionView 中。
- 当 decisionWeightCalculateVersion.equals("v2") 时，该方法调用 selectOptionH5V2；否则调用 selectOptionH5 来填充此前已选择的选项 ID。
- 方法在返回视图前还会调用 maskPlayerNames(decisionView)。

## 相关结果代码
- 检索定位到：selectOptionH5 在 APPDecisionServiceImpl.java:518 附近设置 decisionOptionResponseAllList；selectOptionH5V2 大约从第 522 行开始，并在第 609 行左右设置该列表；maskPlayerNames 位于第 623 行左右。
- getSortResult 从请求或当前登录用户派生 idNumber，读取 decisionRangeId，清除不属于当前玩家 ID 的响应签名，设置 decisionResponseList，通过 listLastDecisionOptionResponse 设置 decisionOptionResponseList，并调用 setMyOptionList。
- DecisionView.java 位于 D:/repository/estate-manage/zhi2-autonomy/zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/app/domain/appDto/DecisionView.java 下。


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