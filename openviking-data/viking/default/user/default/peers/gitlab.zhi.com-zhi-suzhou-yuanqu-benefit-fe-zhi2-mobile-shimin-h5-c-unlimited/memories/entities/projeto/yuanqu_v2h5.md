# yuanqu-v2h5（实体记录）
yuanqu-v2h5 é o projeto frontend H5 localizado em `D:\repository\园区V2H5` e usado para telas de fundos de manutenção e consultas de proprietário.

## APIs de aplicações
- `src/pages_sinking_fund/api.js:216-228` define `fetchApplyList`, que exige `houseId`, chama `GET /maintenance/fundusage/owner/selectMaintenanceApplyPage` com `pageNum: 1` e `pageSize: DEFAULT_PAGE_SIZE`, e mapeia linhas com `mapApplyRow`.
- O comentário de `fetchApplyList` diz que o backend ordena por tempo de aplicação decrescente e, em empate, `进行中>已结算`.
- `fetchProjectApplyList(projectId)` retorna lista vazia sem `projectId`, chama `GET /autonomy/publicity/owner/listProjectApply` com `params: { projectId }` e aceita `res?.data || res?.rows`.
- O comentário de `fetchProjectApplyList` diz que o backend valida o escopo de小区 e projeto do usuário atual; sem permissão ou com `projectId` vazio, retorna lista vazia sem erro.
- `fetchApplyDetail(applyId)` retorna `null` sem `applyId` e chama `GET /maintenance/fundusage/owner/selectMaintenanceApplyDetail` com `applyNo: applyId` e `businessType: stageMeta('G').businessType`, equivalente ao estágio padrão de estimativa.

## Ambiente e testes
- Em 2026-12-08, o cwd das consultas foi resolvido para `D:\repository\园区V2H5`.
- Em 2026-12-08, a rota A usada por `fetchProjectApplyList`, `GET /autonomy/publicity/owner/listProjectApply` com `projectId=64162`, retornou HTTP 400, `code=500`, `data=null`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "projeto",
  "name": "yuanqu_v2h5",
  "source_extraction_id": "853f119cf624473f867c95a1d8f4f5c5",
  "version": 1,
  "memory_type": "entities"
}
-->