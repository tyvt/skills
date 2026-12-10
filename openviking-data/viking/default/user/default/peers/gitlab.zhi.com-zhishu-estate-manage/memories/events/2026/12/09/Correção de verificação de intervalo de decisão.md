# Correção de verificação de intervalo de decisão（记录）
Em 2026-12-09, ty fez o commit 38d71a9b (fix(decision)) que altera o backend de registros de decisão para autoverificar o intervalo de decisão do usuário logado, sem depender do rangeId do frontend; adiciona campo decisionRangeIds e retorno vazio fail-closed para intervalos vazios ou erros, possivelmente causando a ausência de dados na página.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
38d71a9b 2026-12-09 ty fix(decision): 决策记录后端自查登录人范围，不依赖前端rangeId
a3c6c6ee 2026-12-03 ty fix(autonomy): 表决详情楼幢号支持模糊搜索
3b22e560 2026-12-02 ty feat(election): 业委会选举最少/最多委员数校验与文案调整
c1e2b9f6 2026-09-07 caoxinxing 3830 【物管-V2.6.X】泰兴客测环境-业主自治-业主决策，表决中的投票结果不显示，但导出的时候把投票结果也导出了
dc7b2d22 2026-08-21 caoxinxing 917 后端【泰兴物管】业主表决进行中的时候不显示每个选项的结果
f2b54888 2026-08-12 fenghaichao B端 列表数据不显示处理
32bf3d41 2026-08-12 fenghaichao B端 列表数据不显示处理
193b8f92 2026-07-29 caoxinxing 2446 【苏住房】业主候选人征集：候选人报名时选非业主时提示“通过房屋ID查询权利人失败”
bb2b0703 2026-07-02 caoxinxing 1228 【物管-V2.6.X】榆林测试环境-业主自治-业委会选举表决，详情页行政区域不显示
6cf0527f 2026-06-25 caoxinxing 修正dataScope报错
6649a995 2026-06-23 caoxinxing 44032 【物管-V2.6.X】淮安正式环境，业主自治，管理规约拟定详情，“是否启用富文本编辑”是没启用的，编辑时又给启用了
2b4758c9 2026-06-23 caoxinxing 1129 修正业主决策-多议题表决，参与了后仍然显示未参与
43c081fe 2026-06-23 caoxinxing 44031【物管-V2.6.X】淮安正式环境，业主自治，管理规约拟定详情，“创建人”能够显示姓名
df42f2ef 2026-06-22 caoxinxing 44032 【物管-V2.6.X】淮安正式环境，业主自治，管理规约拟定详情，“是否启用富文本编辑”是没启用的，编辑时又给启用了
e792bdcf 2026-06-18 caoxinxing 44286 【物管-V2.6.X】产品测试环境-C端查看业委会的议事规则，显示的不是当前版本的最新规则
870e0844 2026-06-18 caoxinxing 540 【物管-V2.6.X】榆物通小程序体验版-首页-业主决策-多议题表决，查看投票结果显示的参与权数与权数占比不正确
afec636d 2026-06-16 caoxinxing 997 【物管-V2.6.X】榆林测试环境-业主自治-业委会选举申请，列表的行政区域不显示
bcc10699 2026-06-16 caoxinxing 1003 【物管-V2.6.X】榆物通小程序体验版-首页-业主倡议，待审核的操作撤回倡议报错失败
308b797d 2026-06-10 caoxinxing 540 【物管-V2.6.X】榆物通小程序体验版-首页-业主决策-多议题表决，查看投票结果显示的参与权数与权数占比不正确
e00f4022 2026-06-10 fenghaichao http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=768 768 【物管2.6.X】无锡三资演示环境-业主自治-组织用户授权，用户选择没有根据所属业委会过滤
[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: The top commit (today) is directly relevant — `fix(decision): 决策记录后端自查登录人范围，不依赖前端rangeId`. Let me inspect its diff and current branch state.
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
=== BRANCH ===
=== STATUS ===
=== TOP COMMIT DIFF STAT ===
38d71a9b fix(decision): 决策记录后端自查登录人范围，不依赖前端rangeId
 .../autonomy/app/domain/appDto/DecisionView.java   |  5 ++
 .../app/service/impl/APPDecisionServiceImpl.java   | 55 +++++++++++++++++++---
 2 files changed, 54 insertions(+), 6 deletions(-)
=== TOP COMMIT DIFF ===
commit 38d71a9b285686e8c91ec2624a4028322c3f0093
Author:     ty <example@example.com>
AuthorDate: Wed Dec 9 13:46:31 2026 +0800
Commit:     ty <example@example.com>
CommitDate: Wed Dec 9 13:52:19 2026 +0800

    fix(decision): 决策记录后端自查登录人范围，不依赖前端rangeId

diff --git a/zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/app/domain/appDto/DecisionView.java b/zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/app/domain/appDto/DecisionView.java
index 4471f30c..357d3df7 100644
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
diff --git a/zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/app/service/impl/APPDecisionServiceImpl.java b/zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/app/service/impl/APPDecisionServiceImpl.java
index 272dde48..57b3c813 100644
--- a/zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/app/service/impl/APPDecisionServiceImpl.java
+++ b/zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/app/service/impl/APPDecisionServiceImpl.java
@@ -421,6 +421,13 @@ public class APPDecisionServiceImpl extends ServiceImpl<APPDecisionMapper, Decis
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
@@ -445,6 +452,10 @@ public class APPDecisionServiceImpl extends ServiceImpl<APPDecisi

[...]

f (ObjectUtil.isNotEmpty(idNumber)) {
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
         //不根据参与者id查询，根据房屋查询所有的参与者，根据参与者的playerId查询此房屋下所有的参与者
@@ -964,6 +980,8 @@ public class APPDecisionServiceImpl extends ServiceImpl<APPDecisionMapper, Decis
         if (!ObjectUtils.isEmpty(decision)) {
             BeanUtils.copyProperties(decision, decisionView);
         }
+        // 后端自查登录人决策范围，彻底不依赖前端传参；空/异常 fail-closed 返回空列表
+        decisionView.setDecisionRangeIds(selfDecisionRangeIds(decisionId));
         if (decisionWeightCalculateVersion.equals("v2")) {
             selectOptionH5V2(decisionView);
         } else {
@@ -972,6 +990,31 @@ public class APPDecisionServiceImpl extends ServiceImpl<APPDecisionMapper, Decis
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
  "event_name": "Correção de verificação de intervalo de decisão",
  "goal": "Registrar mudança no backend",
  "summary": "Em 2026-12-09, ty fez o commit 38d71a9b (fix(decision)) que altera o backend de registros de decisão para autoverificar o intervalo de decisão do usuário logado, sem depender do rangeId do frontend; adiciona campo decisionRangeIds e retorno vazio fail-closed para intervalos vazios ou erros, possivelmente causando a ausência de dados na página.",
  "ranges": "14-71",
  "source_extraction_id": "60c12a2aad664119a0c2656dcb45775e",
  "version": 1,
  "memory_type": "events"
}
-->