# Ajuste do filtro avançado（记录）
Em 2026-12-09, selectOptionH5V2 foi alterado para que, no fluxo do cliente, os intervalos apurados pelo backend substituam o decisionRangeId enviado pelo navegador e um conjunto vazio provoque retorno de listas vazias. No fluxo administrativo, o parâmetro original enviado pelo navegador foi mantido.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 基线编译在后台跑，字段与 getMaintainResult 自查已落地。现在改 selectOptionH5V2 的过滤逻辑（C 端自查路径用自查范围覆盖前端传参、空则 fail-closed；管理端保持原逻辑）。
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: The file D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\app\service\impl\APPDecisionServiceImpl.java has been updated successfully.
...
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: ...= null) {
+

[...]

bjectUtil.isNotEmpty(idNumber)) {
-//            decisionResponse.setDecisionPlayerIdNumber(idNumber);
-//        }
-        // 若传范围id 则查询相关的决策记录
-        if (ObjectUtil.isNotEmpty(decisionView.getDecisionRangeId())) {
+        // C 端自查路径：后端自查范围覆盖前端传参，彻底不信任前端 decisionRangeId；空则 fail-closed
+        List<Long> myRangeIds = decisionView.getDecisionRangeIds();
+        if (myRangeIds != null) {
+            if (myRangeIds.isEmpty()) {
+                decisionView.setDecisionOptionResponseList(new ArrayList<>());
+                decisionView.setDecisionOptionResponseAllList(new ArrayList<>());
+                return decisionOptionResponses;
+            }
+            decisionResponse.setDecisionRangeIds(myRangeIds);
+        } else if (ObjectUtil.isNotEmpty(decisionView.getDecisionRangeId())) {
+            // 管理端路径保持原有前端传参逻辑
             decisionResponse.setDecisionRangeId(decisionView.getDecisionRangeId());
         }
         //不根据参与者id查询，根据房屋查询所有的参与者，根据参与者的playerId查询此房屋下所有的参与者...

<!-- MEMORY_FIELDS
{
  "event_name": "Ajuste do filtro avançado",
  "goal": "Registrar filtro avançado",
  "summary": "Em 2026-12-09, selectOptionH5V2 foi alterado para que, no fluxo do cliente, os intervalos apurados pelo backend substituam o decisionRangeId enviado pelo navegador e um conjunto vazio provoque retorno de listas vazias. No fluxo administrativo, o parâmetro original enviado pelo navegador foi mantido.",
  "ranges": "20-21,76-83",
  "source_extraction_id": "af809209784047128ee1388bfae0059b",
  "version": 1,
  "memory_type": "events"
}
-->