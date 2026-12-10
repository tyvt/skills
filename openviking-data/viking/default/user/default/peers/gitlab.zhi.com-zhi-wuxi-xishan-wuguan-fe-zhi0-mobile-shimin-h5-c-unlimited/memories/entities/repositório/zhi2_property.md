# zhi2-property（实体记录）
Módulo backend do projeto 无锡锡山业主决策H5 usado para propriedade, contratos e mensagens.

## Alterações pendentes
- Em 2026-12-09, o módulo estava em `develop/v2.6.2-yuanqu-wg` e atrasado 3 commits em relação ao remoto.
- O WIP tinha 6 arquivos com +140/-31 linhas e incluía `MsgReadRecord`, `MsgReadRecordMapper`, `AnnouncementVo` e SQL liquibase, com 5 arquivos novos não rastreados.
- A intenção era a tarefa ZenTao 1497 sobre leitura/não leitura de anúncios: nova tabela `T_MSG_READ_RECORD`, marcação de anúncio como lido e preenchimento retroativo do estado de leitura.
- Os arquivos locais citados incluíam `RemotePropertyContractService.java`, `RemotePropertyContractFallbackFactory.java`, `MsgController.java`, `MsgService.java`, `MsgServiceImpl.java`, `master.xml`, `msg/domain/`, `msg/mapper/`, `v2.6.2-zt1497-msg-read.sql` e `_review.json`.

## Contexto de sincronização
- Em 2026-12-09, o pull ff-only deste módulo foi ignorado porque alterações locais seriam sobrescritas.
- O arquivo `_review.json` apareceu como arquivo não rastreado no meio do WIP.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited",
  "category": "repositório",
  "name": "zhi2_property",
  "source_extraction_id": "51db0d1acaee488c8931a3606a4af76a",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited",
  "category": "repositório",
  "name": "zhi2_property",
  "source_extraction_id": "51db0d1acaee488c8931a3606a4af76a",
  "version": 1,
  "memory_type": "entities"
}
-->