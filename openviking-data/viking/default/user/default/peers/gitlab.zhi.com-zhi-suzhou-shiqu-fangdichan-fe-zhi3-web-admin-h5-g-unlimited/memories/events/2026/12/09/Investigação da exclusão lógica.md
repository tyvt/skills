# Investigação da exclusão lógica（记录）
Em 2026-12-09, o documento de transferência orientou localizar FundPlanDetailVo, selectListByFundPlan, add e deleteByIds para determinar o campo de exclusão lógica e a lógica de duplicação; a conexão Dameng 房地产监测V3 só via ##HISTOGRAMS_TABLE e não alcançava tabelas de negócio.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: ...25 | 1. 【P0】按用户要求"前后端一起改"：定位后端代码仓库与 `FundPlanDetailVo`/`selectListByFundPlan`/`add`/`deleteByIds` 实现，确定软删除字段与判重逻辑（后端仓库不在本前端仓，DBX `房地产监测V3` dameng 连接只扫到 `##HISTOGRAMS_TABLE`，业务表不可达——需先查后端 Git 仓库位置，见文件锚点）。...

<!-- MEMORY_FIELDS
{
  "event_name": "Investigação da exclusão lógica",
  "goal": "identificar lógica backend",
  "summary": "Em 2026-12-09, o documento de transferência orientou localizar FundPlanDetailVo, selectListByFundPlan, add e deleteByIds para determinar o campo de exclusão lógica e a lógica de duplicação; a conexão Dameng 房地产监测V3 só via ##HISTOGRAMS_TABLE e não alcançava tabelas de negócio.",
  "ranges": "7",
  "source_extraction_id": "99bb2fb2d00846a580479fda912d3ca4",
  "version": 1,
  "memory_type": "events"
}
-->