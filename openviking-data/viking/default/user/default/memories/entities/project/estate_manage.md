# estate-manage
后端仓库，禅道需求 1596 业委会选举委员数三端改造的后端工作区与业委会自治模块所在。

## 分支与子模块
- 主工作区已从 develop/v2.6.2-yulin 切到 develop/v2.6.2（HEAD 5856096）；此前有 14-15 个脏文件，14 个子模块停在 develop/v2.6.2-huishan。
- 远程确有 develop/v2.6.2，但本地 fetch refspec 原被限制为只拉 -yulin，需显式补拉后才能创建本地分支并切换。
- zhi2-autonomy 子模块已从 develop/v2.6.2-huishan 切到 develop/v2.6.2（c1e2b9f6，与父仓 gitlink 一致）。

## 业委会选举字段
- 实体 OwnerCommitteeElection 有 mixOptionNum（前端标签“拟选举委员数”，注解“最多选择项数”）与 minOptionNum（最少选择项数）；需求 1596 要把单字段拆为“最少/最多选举委员数”。
- 两字段已持久化并映射，decision() 带出到表决（OwnerCommitteeElectionServiceImpl:691-695）；被 C 端投票范围与候选分组广泛引用，不能改名、改类型或改 DB 列。
- 5 处校验抛“拟选举委员数量不能大于候选人数量”均用 mixOptionNum。
- 引用点：OwnerCommitteeElectionServiceImpl（校验 235/358/394/543/550、setCommitteeCandidateNum 513、decision 694-695）；DecisionServiceImpl（472/475/592/595/1038/1112）；DecisionManageServiceImpl（804/889）；APPDecisionServiceImpl（687/688/724/725/823/863、convert 936-940）。

## 改造范围
- 计划只改文案注解、校验逻辑（必填、min≤max、正数、候选数≥最多）和“已备案后只读”防绕过守卫，不碰字段本身。
- 后端基线编译曾因 JVM 本机内存不足失败（环境问题，非代码），下一跳需调小内存重跑。

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "estate_manage",
  "source_extraction_id": "0d6622c7cc574ed7bd71497b42557fde",
  "version": 1,
  "memory_type": "entities"
}
-->