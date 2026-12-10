# Atualização da branch huishan（记录）
Em 2026-12-09, a branch develop/v2.6.2-huishan do submódulo zhi2-autonomy foi atualizada por fast-forward de 5b682ced para cda42dec; após a atualização ficou ahead=0 e behind=0 em relação a origin/develop/v2.6.2-huishan.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\无锡锡山业主决策H5"; cwdSource="workingDirectory"]
Updating 5b682ced..cda42dec
Fast-forward
 .../api/decision/constant/DecisionConstant.java    |   16 +-
 zhi2-autonomy-server/pom.xml                       |   21 +
 .../app/controller/APPDecisionController.java      |   61 +-
 .../autonomy/app/service/APPDecisionService.java   |   39 +
 .../app/service/AppDecisionChartService.java       |   17 +
 .../app/service/impl/APPDecisionServiceImpl.java   |  306 ++-
 .../service/impl/AppDecisionChartServiceImpl.java  |  222 +-
 .../DecisionResultViewPermissionChecker.java       |   93 +
 .../decision/controller/DecisionController.java    |   79 +
 .../decision/domain/DeadlineReminderVo.java        |   75 +
 .../decision/domain/DecisionOfflineWindowVo.java   |   26 +
 .../decision/service/DeadlineRemindService.java    |  323 +++
 .../service/DecisionOfflineWindowService.java      |  160 ++
 .../decision/service/impl/DecisionServiceImpl.java |   40 +-
 .../service/impl/DecisionManageServiceImpl.java    |   14 +
 .../controller/DecisionRangeController.java        |   23 +
 .../decisionRange/mapper/DecisionRangeMapper.java  |   14 +
 .../service/DecisionRangeService.java              |   21 +-
 .../service/impl/DecisionRangeServiceImpl.java     |  127 +-
 .../controller/DecisionReportController.java       |   78 +
 .../domain/DecisionReportOptionVo.java             |   26 +
 .../domain/DecisionReportQueryDto.java             |   34 +
 .../decisionReport/domain/DecisionReportRowVo.java |  157 ++
 .../domain/DecisionReportStatDto.java              |   47 +
 .../decisionReport/domain/DecisionReportVo.java    |   40 +
 .../mapper/DecisionReportMapper.java               |   29 +
 .../service/DecisionReportService.java             |   39 +
 .../service/impl/DecisionReportServiceImpl.java    |  365 ++++
 .../utils/DecisionReportExcelUtil.java             |  207 ++
 .../constant/DecisionResponseImportConstant.java   |  161 ++
 .../controller/DecisionResponseController.java     |   32 +
 .../domain/DecisionResponseBatchImportVo.java      |  117 +
 .../domain/DecisionResponseImportResultVo.java     |   77 +
 .../decisionResponse/domain/ImportErrorReport.java |   49 +
 .../service/DecisionResponseService.java           |   30 +
 .../service/impl/DecisionResponseServiceImpl.java  | 2283 +++++++++++++++++++-
 .../mapper/DecisionWeightRangeMapper.java          |    8 +
 .../controller/OwnerCommitteeUserController.java   |    1 +
 .../domain/OwnerCommitteeUserDto.java              |    1 +
 .../domain/OwnerCommitteeUserSaveDto.java          |   12 +
 .../domain/OwnerCommitteeUserVo.java               |   20 +
 .../service/OwnerCommitteeUserService.java         |    1 +
 .../impl/OwnerCommitteeUserServiceImpl.java        |   16 +-
 .../V2.6.2-20261123-004-表决数据统计报表菜单.sql   |   47 +
 .../V2.6.2-20261

[...]

nomy/decision/domain/DeadlineReminderVo.java
 create mode 100644 zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/decision/domain/DecisionOfflineWindowVo.java
 create mode 100644 zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/decision/service/DeadlineRemindService.java
 create mode 100644 zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/decision/service/DecisionOfflineWindowService.java
 create mode 100644 zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/decisionReport/controller/DecisionReportController.java
 create mode 100644 zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/decisionReport/domain/DecisionReportOptionVo.java
 create mode 100644 zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/decisionReport/domain/DecisionReportQueryDto.java
 create mode 100644 zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/decisionReport/domain/DecisionReportRowVo.java
 create mode 100644 zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/decisionReport/domain/DecisionReportStatDto.java
 create mode 100644 zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/decisionReport/domain/DecisionReportVo.java
 create mode 100644 zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/decisionReport/mapper/DecisionReportMapper.java
 create mode 100644 zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/decisionReport/service/DecisionReportService.java
 create mode 100644 zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/decisionReport/service/impl/DecisionReportServiceImpl.java
 create mode 100644 zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/decisionReport/utils/DecisionReportExcelUtil.java
 create mode 100644 zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/decisionResponse/constant/DecisionResponseImportConstant.java
 create mode 100644 zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/decisionResponse/domain/DecisionResponseBatchImportVo.java
 create mode 100644 zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/decisionResponse/domain/DecisionResponseImportResultVo.java
 create mode 100644 zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/decisionResponse/domain/ImportErrorReport.java
 create mode 100644 zhi2-autonomy-server/src/main/resources/liquibase/dm/sql/changelog/V2.6.2-20261123-004-表决数据统计报表菜单.sql
 create mode 100644 zhi2-autonomy-server/src/main/resources/liquibase/dm/sql/changelog/V2.6.2-20261202-005-表决详情接口性能索引.sql
 create mode 100644 zhi2-autonomy-server/src/main/resources/liquibase/dm/sql/changelog/V2.6.2-20261207-006-线下投票导入按钮权限.sql
 create mode 100644 zhi2-autonomy-server/src/main/resources/mapper/DecisionReportMapper.xml
ahead=0 behind=0 upstream=origin/develop/v2.6.2-huishan raw=0	0
[stderr]
From http://gitlab.zhi.com/zhi/v2/be/zhi2-autonomy
 * branch              develop/v2.6.2-huishan -> FETCH_HEAD

[exit code: 0]

(Omitted 630 bytes. Full formatted result stored at: C:\Users\ADMINI~1\AppData\Local\Temp\dsh-spill-6CAIQG\session-7abda6f44080\43704ea00a24-ops_bash.txt. Use read with offset/limit, or grep this path to search within it.)
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 已同步至远程最新（ahead=0 behind=0），但 pull 带来 APPDecisionServiceImpl.java 306 行变更，交接文档的行号锚点可能失效。重新定位当前符号行号。

<!-- MEMORY_FIELDS
{
  "event_name": "Atualização da branch huishan",
  "goal": "Sincronizar branch local",
  "summary": "Em 2026-12-09, a branch develop/v2.6.2-huishan do submódulo zhi2-autonomy foi atualizada por fast-forward de 5b682ced para cda42dec; após a atualização ficou ahead=0 e behind=0 em relação a origin/develop/v2.6.2-huishan.",
  "ranges": "7-54",
  "source_extraction_id": "6ac2abe0fcdd4327819d5741f2b20623",
  "version": 1,
  "memory_type": "events"
}
-->