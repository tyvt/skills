# Ajuste do filtro padrão（记录）
Em 2026-12-09, selectOptionH5 foi alterado para bloquear com listas vazias quando decisionRangeIds estiver vazio e para preencher DecisionResponse.setDecisionRangeIds(myRangeIds) antes da consulta de participantes. Para o fluxo administrativo, decisionRangeId enviado pelo navegador continuou sendo usado.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: V1 路径 `selectOptionH5` 同样按前端 rangeId 查参与者，需加自查 fail-closed 与 SQL 范围过滤。改两处：开头空范围拦截 + decisionResponse 加 setDecisionRangeIds。
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: The file D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\app\service\impl\APPDecisionServiceImpl.java has been updated successfully.
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 基线编译完成（exit 0）。继续 V1 的 decisionResponse 过滤改动，并读取基线编译输出确认无预存在错误。
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: The file D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\app\service\impl\APPDecisionServiceImpl.java has been updated successfully.
...
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: ...java
@@ -513,6 +513,13 @@ public class APPDecisionServiceImpl extends ServiceImpl<APPDecisionMapper, Decis
     public List<DecisionOptionResponse> selectOptionH5(DecisionView decisionView) {
         List<DecisionOptionResponse> decisionOptionResponses = new ArrayList<>();
         List<DecisionOptionResponse> decisionOptionResponseMIES = new ArrayList<>();
+        // C 端自查路径：空范围 fail-closed（管理端 decisionRangeIds 为 null，保持原逻辑）
+        List<Long> myRangeIds = decisionView.getDecisionRangeIds();
+        if (myRangeIds != null && myRangeIds.isEmpty()) {
+            decisionView.setDecisionOptionResponseList(new ArrayList<>());
+            decisionView.setDecisionOptionResponseAllList(new ArrayList<>());
+            return decisionOptionResponses;
+        }
         String idNumber = decisionView.getIdNumber();
         if (StrUtil.isBlank(idNumber)) {
             idNumber = SecurityUtils.getCtUserLoginInfo().getIdNumber();
@@ -537,6 +544,10 @@ public class APPDecisionServiceImpl extends ServiceImpl<APPDecisionMapper, Decis
                         DecisionResponse decisionResponse = new DecisionResponse();
                         decisionResponse.setDecisionId(decisionId);
                         decisionResponse.setDecisionPlayerId(e.getDecisionPlayerId());
+                        // C 端自查范围：覆盖前端传参做 SQL 过滤（管理端 myRangeIds 为 null 时不叠加）
+                        if (myRangeIds !...

<!-- MEMORY_FIELDS
{
  "event_name": "Ajuste do filtro padrão",
  "goal": "Registrar filtro padrão",
  "summary": "Em 2026-12-09, selectOptionH5 foi alterado para bloquear com listas vazias quando decisionRangeIds estiver vazio e para preencher DecisionResponse.setDecisionRangeIds(myRangeIds) antes da consulta de participantes. Para o fluxo administrativo, decisionRangeId enviado pelo navegador continuou sendo usado.",
  "ranges": "22-25,65-75",
  "source_extraction_id": "af809209784047128ee1388bfae0059b",
  "version": 1,
  "memory_type": "events"
}
-->