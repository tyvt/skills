# Adição da verificação de intervalos（记录）
Em 2026-12-09, foi adicionado o método privado selfDecisionRangeIds(Long decisionId) a APPDecisionServiceImpl.java para obter, via SecurityUtils.getCtUserLoginInfo() e decisionPlayerService.listByIdNumberAndDecisionId, os decisionRangeId do usuário autenticado; ausência de login, documento em branco, resultado vazio ou exceção retorna lista vazia. O comentário registrou que t_decision_player.id_number e getIdNumber() são texto claro e que DecisionPlayerMapper.xml:67 usa IDCARD18TO15(upper(id_number)).
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: ...} else {
@@ -1202,6 +1220,31 @@ public class APPDecisionServiceImpl extends ServiceImpl<APPDecisionMapper, Decis
         return decisionView;
     }

+    /**
+     * 后端自查登录人在指定表决下的决策范围ID列表。
+     * 明文口径：t_decision_player.id_number 与登录人 getIdNumber() 均为明文
+     * （DecisionPlayerMapper.xml:67 以 IDCARD18TO15(upper(id_number)) 比对，现有代码 :1545 亦以明文传入）。
+     * 未登录/空证件号/查空/异常一律 fail-closed 返回空列表，禁止退化为按 decisionId 全量查。
+     */
+    private List<Long> selfDecisionRangeIds(Long decisionId) {
+        try {
+            CtUserLoginInfo ctUser = SecurityUtils.getCtUserLoginInfo();
+            if (ctUser == null || StrUtil.isBlank(ctUser.getIdNumber())) {
+                return new ArrayList<>();
+            }
+            List<DecisionPlayer> players = decisionPlayerService
+                    .listByIdNumberAndDecisionId(ctUser.getIdNumber(), decisionId);
+            if (CollectionUtils.isEmpty(players)) {
+                return new ArrayList<>();
+            }
+            return players.stream().map(DecisionPlayer::getDecisionRangeId)
+                    .filter(java.util.Objects::nonNull).distinct().collect(Collectors.toList());
+        } catch (Exception e) {
+            logger.warn("selfDecisionRangeIds 自查决策范围失败, decisionId={}", decisionId, e);
+            return new ArrayList<>();
+        }
+    }
+
     /**
      * 查询排序表决结果
      *

[exit code: 0]...

<!-- MEMORY_FIELDS
{
  "event_name": "Adição da verificação de intervalos",
  "goal": "Registrar verificação de intervalos",
  "summary": "Em 2026-12-09, foi adicionado o método privado selfDecisionRangeIds(Long decisionId) a APPDecisionServiceImpl.java para obter, via SecurityUtils.getCtUserLoginInfo() e decisionPlayerService.listByIdNumberAndDecisionId, os decisionRangeId do usuário autenticado; ausência de login, documento em branco, resultado vazio ou exceção retorna lista vazia. O comentário registrou que t_decision_player.id_number e getIdNumber() são texto claro e que DecisionPlayerMapper.xml:67 usa IDCARD18TO15(upper(id_number)).",
  "ranges": "88-98",
  "source_extraction_id": "af809209784047128ee1388bfae0059b",
  "version": 1,
  "memory_type": "events"
}
-->