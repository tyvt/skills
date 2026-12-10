# Módulo de Uso de Fundos de Manutenção（记录）
pages_sinking_fund é o módulo frontend do projeto 园区V2H5 que lida com o uso de fundos de manutenção; sua camada de dados api.js passou de dados mock para chamadas de API reais.

## Endpoints
- O controlador backend é com.zhishu.maintenance.fundusage.controller.FundUsageController, com prefixo /v2.0/maintenance/fundusage/owner/
- GET /maintenance/fundusage/owner/selectHousePage consulta imóveis, saldo e estatísticas de solicitações
- GET /maintenance/fundusage/owner/selectMaintenanceApplyPage consulta solicitações de manutenção do imóvel atual por houseId
- GET /autonomy/publicity/owner/listProjectApply consulta solicitações elegíveis por projectId para links profundos de orçamento e finalização

## Contrato de Campos
- mapApplyRow mapeia maintenanceApplyNo → id, maintenanceName → applyName, displayState → status, sortName → objectType, facilityName → objectName, applyTime/createTime → applyTime
- Estados de exibição: settled é liquidado, terminated é encerrado, os demais são ing em andamento
- A lista é ordenada por tempo de solicitação decrescente, com empate na ordem andamento > liquidado > encerrado

## Códigos de Estágio
- G (orçamento estimado) corresponde a businessType 3 e sufixo de valor G
- Y (orçamento) corresponde a businessType 0 e sufixo de valor Y
- J (finalização) corresponde a businessType 1 e sufixo de valor J

## Entidade Backend
- MaintenanceApply fica em com.zhishu.maintenance.maintenanceApply.domain, mapeia a tabela maintenance_apply, foi criada em 2026-01-15 e estende BaseApprovalDO
- A entidade MaintenanceApply não possui os campos displayState nem applyTime

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "Módulo de software",
  "name": "sinking_fund",
  "source_extraction_id": "70994370e1eb41b38b245636040526c3",
  "version": 1,
  "memory_type": "entities"
}
-->