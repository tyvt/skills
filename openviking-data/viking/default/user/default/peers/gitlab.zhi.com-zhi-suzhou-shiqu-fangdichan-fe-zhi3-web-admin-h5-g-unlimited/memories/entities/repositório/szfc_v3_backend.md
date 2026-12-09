# 苏州市房地产检测V3后端仓库
Repositório backend independente do frontend zhi2-web-admin para 苏州市房地产监测V3, com código local em D:/repository/苏州市房地产检测V3后端仓库.

## Estrutura
- Projeto Maven multi-módulo com módulos zhi3-presale e zhi3-prefund.
- zhi3-presale cobre 现售备案 e contém SaleRecordServiceImpl.saveCashsale; também contém savePresale, cuja ordem de validação é correta e serve de referência.
- Em zhi3-prefund, o pacote capital/fundplandetail contém FundPlanDetailController, FundPlanDetail, FundPlanDetailIdDto, FundPlanDetailQueryDto, FundPlanDetailSaveDto, FundPlanDetailVo, FundPlanDetailMapper, FundPlanDetailService e FundPlanDetailServiceImpl.
- CountFundPlanDetailVo fica em zhi3-prefund/src/main/java/com/zhishu/prefund/finance/buildingaccount/domain/vo/.

## Relações e execução
- O frontend é o submódulo zhi2-web-admin; a correção do bug 6306 teve raiz neste backend.
- docs/本地联调指南.md orienta executar cd D:/repository/苏州市房地产检测V3后端仓库 e java -jar zhi3-presale/target/zhi3-presale-3.0.0-SNAPSHOT.jar na porta 9213 para 预售业务.
- Em 2026-12-09, a busca local encontrou os arquivos de fundplandetail em D:\repository\苏州市房地产检测V3后端仓库\zhi3-prefund\src\main\java\com\zhishu\prefund\capital\fundplandetail\.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "repositório",
  "name": "szfc_v3_backend",
  "source_extraction_id": "99bb2fb2d00846a580479fda912d3ca4",
  "version": 1,
  "memory_type": "entities"
}
-->