# Isolamento do fluxo do cliente（记录）
Em 2026-12-09, a análise identificou getMaintainResult como entrada do cliente e getManageMaintainResult como entrada administrativa. APPDecisionServiceImpl.java foi atualizado para chamar selfDecisionRangeIds(decisionId) em getMaintainResult e usar decisionRangeIds != null como critério para aplicar fail-closed apenas ao fluxo do cliente, preservando o fluxo administrativo.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom=D:\repository\无锡锡山业主决策H5; cwdSource=workingDirectory.]
=== FILE: D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\app\service\impl\APPDecisionServiceImpl.java (Lines 1605-1634 of 1703) ===
[Notice: revision=2fd5980b274f7419528170444a951abb9d72be999749c6b0ab181ec505d036fa; bytes=92785.]
1605 |                 }
1606 |             }
1607 |         }
1608 |         return rangeIdMap;
1609 |     }
1610 |
1611 |     @Override
1612 |     public List<DecisionView> getManageMaintainResult(DecisionView decisionView) {
1613 |         List<DecisionView> result = new ArrayList<>();
1614 |         Long decisionManageId = decisionView.getDecisionManageId();
1615 |         DecisionManageEntity decisionManage = decisionManageService.getById(decisionManageId);
1616 |         if (decisionManage != null) {
1617 |             List<Decision> decisions = decisionMapper.selectByDecisionManageId(decisionManageId);
1618 |             for (Decision decision : decisions) {
1619 |                 DecisionView decisionV = BeanUtil.copyProperties(decisionView, DecisionView.class);
1620 |                 BeanUtil.copyProperties(decision, decisionV);
1621 |                 if (decisionWeightCalculateVersion.equals("v2")) {
1622 |                     selectOptionH5V2(decisionView);
1623 |                 } else {
1624 |                     selectOptionH5(decisionView);//上次选择的选项IdList
1625 |                 }
1626 |                 result.add(decisionV);
1627 |             }
1628 |         }
1629 |         return result;
1630 |     }
1631 |
1632 |     @Override
1633 |     public Map<Long, List<Long>> manageListLastDecisionOptionId(DecisionView decisionView) {
1634 |         Map<Long, List<Long>> optionIdList = new HashMap<>();
[Notice: 30 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=1635; omitted=69; matched=1703; failed=0.]
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: `getMaintainResult` 是 C 端入口，`getManageMaintainResult`（1612）是管理端入口也调同样方法——fail-closed 只应对 C 端自查路径生效，避免误伤管理端。用 `decisionRangeIds != null` 区分入口。先改 getMaintainResult + 自查私有方法。
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: The file D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\app\service\impl\APPDecisionServiceImpl.java has been updated successfully.
...
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: ...@@ -1194,6 +1210,8 @@ public class APPDecisionServiceImpl extends ServiceImpl<APPDecisionMapper, Decis
         if (!ObjectUtils.isEmpty(decision)) {
             BeanUtils.copyProperties(decision, decisionView);
         }
+        // 后端自查登录人决策范围，彻底不依赖前端传参；空/异常 fail-closed 返回空列表
+        decisionView.setDecisionRangeIds(selfDecisionRangeIds(decisionId));
         if (decisionWeightCalculateVersion.equals("v2")) {
             selectOptionH5V2(decisionView);...

<!-- MEMORY_FIELDS
{
  "event_name": "Isolamento do fluxo do cliente",
  "goal": "Registrar isolamento de fluxos",
  "summary": "Em 2026-12-09, a análise identificou getMaintainResult como entrada do cliente e getManageMaintainResult como entrada administrativa. APPDecisionServiceImpl.java foi atualizado para chamar selfDecisionRangeIds(decisionId) em getMaintainResult e usar decisionRangeIds != null como critério para aplicar fail-closed apenas ao fluxo do cliente, preservando o fluxo administrativo.",
  "ranges": "3-19,84-87",
  "source_extraction_id": "af809209784047128ee1388bfae0059b",
  "version": 1,
  "memory_type": "events"
}
-->