# 记录 estate-manage（实体记录）

---
audit_status: valid
last_checked: 2026-12-10T15:09:51+08:00
verdict_note: 抽检-具体file-line证据核对一致(spot-check SysMsgVo无readFlag/flood-token-v1@request.ts-208等),无隐私泄露/测试垃圾/幻觉
---
# estate-manage
后端仓库，禅道需求 1596 业委会选举委员数三端改造的后端工作区与业委会自治模块所在。

## 分支与子模块（2026-12-09 快照）
- 主工作区 `D:/repository/estate-manage` 在 `develop/v2.6.2`，HEAD `a4179221dfe9`，dirty=14（仅为 14 个子模块的 gitlink 漂移，父仓无实质源码改动）；另有 worktree `D:/repository/estate-manage-v3` 处于 DETACHED、dirty=5、HEAD `9974855d9cc2`。
- 父仓 `develop/v2.6.2` 未配置 upstream，`git pull` 需显式指定远程分支；远程确有该分支，早期本地 fetch refspec 被限制为只拉 -yulin，需显式补拉。
- 根 pom 含 14 个模块：zhi2-autonomy、zhi2-credit、zhi2-evaluation、zhi2-external、zhi2-maintenance、zhi2-property、zhi2-benefit-api、zhi2-benefit-server、common-utils、common-flowable、common-gateway、common-framework、data-property、service-expand。
- 12 个子模块在 `develop/v2.6.2-yuanqu-wg`；zhi2-autonomy 当前在 `develop/v2.6.2-huishan`（HEAD `7f2fbaed9e18`）。7418 修复在 `develop/v2.6.2` 的 `38d71a9b`，huishan 上为 revert。
- 2026-12-09 已 fetch 父仓与全部 14 个子模块（均成功）；yuanqu-wg 各模块落后 1 个提交，zhi2-maintenance 落后 5、zhi2-property 落后 3，zhi2-autonomy 与上游持平；父仓无 upstream 无法比对 ahead/behind。

## 未提交改动与构建决策（2026-12-09）
- 用户决策：zhi2-autonomy 切到 `develop/v2.6.2` 后再构建；构建用 `mvn clean install` 全模块；先排查两个脏子模块改了什么代码。
- zhi2-maintenance：MiniAppController.java +68 行，新增 C 端（业主端）「按维修项目查询可选维修申请」接口（预算/决算公告深链选申请入口），无 @RequiresPermissions、走业主登录态，projectId 空/项目不存在/用户无该项目所属小区权限时返回空列表；新增文件 RemoteMaintenanceOwnerService.java、OwnerProjectApplyVo.java。
- zhi2-property：消息已读改动（changelog `v2.6.2-zt1497-msg-read.sql`），涉及 MsgController/MsgService/MsgServiceImpl（约 +140/-31）、RemotePropertyContractService 与 FallbackFactory、liquibase master.xml；新增文件 AnnouncementVo.java、MsgReadRecord.java、MsgReadRecordMapper.java、_review.json。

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
  "source_extraction_id": "f1592d7e1f7a43079434c91673e7c134",
  "version": 2,
  "memory_type": "entities"
}
-->