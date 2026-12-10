# company record agency audit（实体记录）
company_record_agency_audit documenta o fluxo de auditoria de registro de agências no zhi2-web-admin.

## Status de Auditoria
- 禅道2492 renomeia o status de negócio para "审核状态" (status de auditoria) na página de confirmação de entrada em rede; a redação desta página substitui a redação global (审核中→未审核).
- 禅道2553 usa 已确认 para linhas de locação e mantém 已入网 para linhas de agência (ver auditStateOptions); as cores das tags seguem o dicionário global biz_state, sem alterar dados do dicionário público.
- A entrada de auditoria foi antecipada para a barra de operações da lista, abrindo diretamente o cartão de aprovação.

## Componentes de Aprovação
- O ApprovalProcessDialog é usado na lista com url explícita /company/companyRecord/approval, alinhado a CompanyRecordController#approval, para evitar ambiguidade de fallback quando a meta approvalApi do menu não está configurada.
- O componente é o mesmo da página de detalhe (zs-approval), com module-name company e business-name companyRecord.

## Detalhe de Auditoria
- AgencyEntryNetworkAdminDetail.vue usa LeaseEntryNetworkSections para agências de locação, com a mesma estrutura de 「开业信息报送」 (licença comercial, escritório, representante legal, administrador, situação de locação e anexos).
- Para agências não-locação usa AgencyEntryNetworkSections; ambas são somente leitura com anexos não operáveis.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "code_repository",
  "name": "company_record_agency_audit",
  "source_extraction_id": "161853dce79140a59337661b583843e5",
  "version": 1,
  "memory_type": "entities"
}
-->