---
audit_status: valid
last_checked: 2026-12-10T15:19:54+08:00
verdict_note: 抽检-具体file-line证据核对一致(spot-check SysMsgVo无readFlag/flood-token-v1@request.ts-208等),无隐私泄露/测试垃圾/幻觉
---
# 无锡锡山业主决策H5（决策记录范围自查修复）
决策记录越权修复任务：排查并修复 H5 决策记录中可看到其他决策人的问题，后端按登录人房屋范围自查，不依赖前端传参。

## 项目信息
- 前端工作区 `D:\repository\无锡锡山业主决策H5`；后端仓库 `D:\repository\estate-manage`，子模块 `zhi2-autonomy`，目标分支 `develop/v2.6.2-huishan`。
- 交接文档目录 `D:\plan\无锡锡山业主决策H5`；原始问题：决策记录为何能看到其他决策人，前端后端一起排查。
- 用户确认：后端自查登录人范围、不依赖前端 rangeId、脱敏不做、前端不改、直接切 huishan、脏文件有用就提交并推送。

## 根因与硬约束
- 根因：前端 `src/pages_ownerV2/decision/index.vue:110-121` 列表无 rangeId、跳转 :127/130/133 只带 id；`DecisionResult.vue:98-101/:77` 的 decisionRangeId 请求字段被丢弃。
- 后端 `APPDecisionServiceImpl.java:1191` getMaintainResult 无自查，`DecisionResponseMapper.xml:140-145` 仅按 decision_id 过滤返回同决策全部表决人；看到的是同 decisionId 下其他业主，与是否共有产权无关。
- 硬约束：`myRangeIds` 为空/异常必须 fail-closed 返回空，禁止退化为按 decisionId 全量查询。

## 计划与已有提交
- 计划 `D:\plan\无锡锡山业主决策H5\f54a5c75601f.md` 已 approved/human_confirmed（approved_version=3，approved_sha256=`209e9eb09a5777299577862bb8a72499a02a24eace30b86de225e5c08c19e6d6`），改代码前不要重写。
- 自查能力：`DecisionPlayerServiceImpl.java:52-58` listByIdNumberAndDecisionId；`APPDecisionServiceImpl.java:1178-1206` listDecisionRangeId；`DecisionResponse.java:146` 有 decisionRangeIds，`DecisionResponseMapper.xml:155-161` 支持 IN；`DecisionView.java:19` 无继承、:124 仅单个 decisionRangeId，须显式 setDecisionRangeIds。
- yuanqu-wg 检出上 4 个 publicity 公告深链文件已提交 `079b8f73` 并推送 `develop/v2.6.2-yuanqu-wg`，工作区已干净；本次代码不得在 yuanqu-wg 上改。

## 交接与待办
- chain_id=`决策记录范围自查修复`，hop1 于 2026-12-09 成本 1.00M 触顶触发 P0 交接（maxHops=10），hop2 接续；文档 `HANDOFF-CHAIN-决策记录范围自查修复-hop1-20261209-1335.md`。
- hop2 待办：切 huishan 并查 ahead/behind → getMaintainResult 自查、DecisionView 加 `List<Long> decisionRangeIds`、selectOptionH5/V2 用 setDecisionRangeIds 过滤 → `mvn -pl zhi2-autonomy-server -am compile -DskipTests` 与单测 → 提交推送 huishan → 收尾。
- 坑：huishan 无 worktree 就地 checkout；`git pull --rebase` 遇 unstaged 须先 stash；本地 `t_decision_player.id_number` 与登录人 getIdNumber() 明文/SM4 一致性须先确认；OpenViking `huishan_phase2_tech/decision_range_bug.md` 是前端 elect 路径修复，勿照搬。

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "xishan_decision_range",
  "source_extraction_id": "cc9db25c28d64b9da0d2e4ccba8de567",
  "version": 1,
  "memory_type": "entities"
}
-->