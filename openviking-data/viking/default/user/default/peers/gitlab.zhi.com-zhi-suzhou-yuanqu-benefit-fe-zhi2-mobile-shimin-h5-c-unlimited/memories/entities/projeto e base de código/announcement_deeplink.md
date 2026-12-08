# 园区V2H5 公告深链跳转
Roteamento C-end após clique em anúncios/mensagens entre o frontend 园区V2H5 e o backend zhi2-autonomy.

## Projeto e caminhos
- Repositório frontend `D:\repository\园区V2H5`, tabela de rotas em `src/pages.json`
- Repositório backend `D:\repository\estate-manage\zhi2-autonomy`

## Escrita de msgUrl no backend
- Eleição do comitê de proprietários: `DecisionServiceImpl.java:1329` escreve `/pages_owner/elect/ResultStatistics?id=`; `sendDeptMsg` também define `msgUrlSource=MsgUrlSourceConstant.C`
- Solicitação de elevador e resultado de votação: `DecisionManageServiceImpl.java:1095-1099` e `DecisionServiceImpl.java:1344-1349` escrevem `/pages_owner/decision/{common,sort,optional}/ResultStatistics?id=`
- Publicidade de fundos de manutenção: `PublicityMaintenanceCallBackServiceImpl.java` define `sourceType=MAINTENANCE`; 概算(15) usa stage=G em `/pages_sinking_fund/detail?applyId=&stage=G`, 预算(1) e 决算(3) usam stage=Y/J em `/pages_sinking_fund/apply-list?projectId=&stage=`
- `msgUrl` de 概算 vem de `relBusinessCode` (número da solicitação); `projectId` de 预算/决算 vem de `relBusinessId`, porque `relBusinessCode` deixou de ser o ID do projeto após 2021

## Constantes de tipo
- `PublicityCallBackBeanType`: 维修资金预算=1, 维修资金方案=2, 维修资金决算=3, 维修资金概算=15; callback `publicityMaintenanceCallbackService`
- `PreparatoryStageConstant.java:13`: T_OWNER_COMMITTEE_VERSION deve ter SOURCE_TYPE='0'; '1' é registro de arquivamento, fora do fluxo de preparação

## Landing no frontend
- `pages.json` contém `elect/ResultStatistics`, `decision/common|multiple|optional|sort/ResultStatistics`, `publicNotice/publicityDetail`, `publicIncome/publicityDetail` e o subpacote `pages_sinking_fund`
- `message/index.vue:193-217` clickItem converte qualquer msgUrl (ex.: /pages/ → /pages_common/) e chama goto; sem msgUrl abre `detail?id=rangeId`


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "Projeto e base de código",
  "name": "announcement_deeplink",
  "source_extraction_id": "b4aa476befee4624a2d835433a296dbc",
  "version": 1,
  "memory_type": "entities"
}
-->