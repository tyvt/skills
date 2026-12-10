# LeaseContractServiceImpl（实体记录）
É o serviço de aplicação que implementa verificação e salvamento de contratos de locação.

## Métodos observados
- propertyRightVerification(LeaseContractVerificationDto dto) fica em LeaseContractServiceImpl.java:183.
- entity.setApplicantType(dto.getApplicantType()) fica em LeaseContractServiceImpl.java:251; o DTO do lado administrativo não envia o campo, ele fica vazio e não afeta a cadeia existente.
- new LeaseContractSaveDto() fica em :402; save(LeaseContractSaveDto dto) em :721; validateSaveDto(LeaseContractSaveDto dto) em :1472.
- extensionSave(LeaseContractExtensionSaveDto dto) fica em LeaseContractServiceImpl.java:780 e usa @Transactional(rollbackFor = Exception.class).
- toPageVo(LeaseContract entity) fica em LeaseContractServiceImpl.java:1180 e converte entidades em LeaseContractPageVo agregando nomes de locador/locatário separados por "、".

## Save e validação
- save exige leaseContractId não nulo ("主数据ID不能为空,请先完成产权核验"), verifica existência ("备案主数据不存在") e só permite edição em PENDING_SUBMIT ou ApproveState.REJECT ("当前状态不可编辑").
- save executa validateSaveDto e checkAttachmentsComplete com AttachmentBusCode.LEASE_CONTRACT_ENTRY; calcula leaseEndDate a partir de dto.getLeaseEndDate() ou calcLeaseEndDate(leaseStartDate, leaseMouths).
- O update da tabela principal altera apenas dados de locação, sem aceitar substituição das informações de imóvel vindas da verificação: signDate, leaseStartDate, leaseEndDate, leaseMouths, monthlyRent, contractAmount, paymentMethodPay, paymentMethodLock, leaseType, rentalArea e remark.
- contractAmount é calculado no backend como scale2(monthlyRent * leaseMouths), sem exigir contractAmount do frontend.
- lessorList/lesseeList do LeaseContractSaveDto (禅道2555) são listas completas editadas localmente e substituídas em grupo no save por exclusão e inserção; null mantém compatibilidade, com assertLessorCountAllowedByOrgan, replaceLessorList e replaceLesseeList na mesma transação e rollback em qualquer falha.

## Outros pontos
- O código verifica o estado FINISHED de Flowable nas linhas 788, 1376 e 1388 e atualiza BizState/ApproveState em BaseApprovalDO nas linhas 1362–1363.
- O filtro de bizState em consultas aparece nas linhas 1154–1155; o VO recebe bizState na linha 1198; verificações de PENDING_SUBMIT aparecem nas linhas 1248 e 1278.
- O trecho de anexos com busCode=zlhtba ficou comentado; locador/locatário são mantidos por interfaces de sub-tabela independentes.
- extensionSave exige sourceId não nulo e source existente, aceita apenas BizState.FINISHED e cria o novo contrato em PENDING_SUBMIT; segundo o comentário, vai de "源合同（已备案）" para novo contrato copiando partes e requisitos retidos, sem rascunho separado, com rollback integral; copia só dados do imóvel, canal e companyRecordId, e limpar companyRecordId faz o novo documento "desaparecer" no filtro da empresa.
- A paginação filtra por companyRecordId do login quando presente, não adiciona esse filtro sem companyRecordId, usa applyRegionScope e ordena por createTime decrescente; em toPageVo, o comentário de 禅道7269 define "录入时间" como createTime sem alteração e updateTime após a alteração mais recente, enquanto recordTime é o tempo de备案.

<!-- MEMORY_FIELDS
{
  "category": "serviço Java",
  "name": "lease_contract_service",
  "source_extraction_id": "f7eec83797de4c6dbcc520ea730277db",
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "version": 2,
  "memory_type": "entities"
}
-->