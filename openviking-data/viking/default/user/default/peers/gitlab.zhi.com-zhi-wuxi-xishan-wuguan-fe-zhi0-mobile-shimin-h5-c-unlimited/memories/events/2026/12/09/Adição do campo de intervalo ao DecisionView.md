# Adição do campo de intervalo ao DecisionView（记录）
Em 2026-12-09, DecisionView.java foi atualizado com sucesso e recebeu o campo privado List<Long> decisionRangeIds, descrito como lista de IDs de intervalo de decisão da自查 do usuário autenticado, apenas para fluxo interno e sem confiar em parâmetros enviados pelo navegador.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: The file D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\app\domain\appDto\DecisionView.java has been updated successfully.
...
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\无锡锡山业主决策H5"; cwdSource="workingDirectory"]
 .../autonomy/app/domain/appDto/DecisionView.java   |  5 ++
 .../app/service/impl/APPDecisionServiceImpl.java   | 55 +++++++++++++++++++---
 2 files changed, 54 insertions(+), 6 deletions(-)
diff --git a/zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/app/domain/appDto/DecisionView.java b/zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/app/domain/appDto/DecisionView.java
index 9cc78c6e..9619dda3 100644
--- a/zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/app/domain/appDto/DecisionView.java
+++ b/zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/app/domain/appDto/DecisionView.java
@@ -123,6 +123,11 @@ public class DecisionView {
     @Excel(name = "决策范围ID", disable = true)
     private Long decisionRangeId;

+    /**
+     * 后端自查的登录人决策范围ID列表（仅内部流转，不信任前端传参）
+     */
+    private List<Long> decisionRangeIds;
+

     /**
      * 筛选已完成未完成列表（0-未参与 1-已参与 2-已完成）
diff --git a/zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/app/service/impl/APPDecisionServiceImpl....

<!-- MEMORY_FIELDS
{
  "event_name": "Adição do campo de intervalo ao DecisionView",
  "goal": "Registrar campo adicionado",
  "summary": "Em 2026-12-09, DecisionView.java foi atualizado com sucesso e recebeu o campo privado List<Long> decisionRangeIds, descrito como lista de IDs de intervalo de decisão da自查 do usuário autenticado, apenas para fluxo interno e sem confiar em parâmetros enviados pelo navegador.",
  "ranges": "2,54-61",
  "source_extraction_id": "af809209784047128ee1388bfae0059b",
  "version": 1,
  "memory_type": "events"
}
-->