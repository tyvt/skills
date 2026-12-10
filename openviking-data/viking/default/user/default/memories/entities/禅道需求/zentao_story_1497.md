# Demanda 1497 do 禅道 (leitura de anúncios e salto para detalhes de orçamento/finalização)
A demanda 1497 do ZenTao (storyID=1497) é uma requisição de publicidade do 家园区一网通办 (estate-manage v2.6.2-yuanqu-wg; frontend `D:\repository\园区V2H5`, agora na branch `develop/v2.6.2-yuanqu-wg`, antes `dev-v2`) cujo escopo mudou em 2026-12-08 para frontend e backend juntos, com replanejamento, revisão e aprovação.

## Escopo
- Após aprovação de 公示 no backend, o push para o C-end vai para 「个人中心-消息、小区公告」: anúncio na lista e mensagem do sistema por negócio na lista de mensagens; o filtro já está implementado, mas oculto no frontend.
- Leitura/não leitura de anúncios: o backend adiciona campo e interface; a lista de anúncios do frontend deve implementar ponto vermelho, filtro e marcação em lote como lida.
- 公示 de orçamento(1)/finalização(3): o ID de negócio enviado pode ser o projeto de manutenção; o C-end deve criar interface semelhante à do G-end para consultar aplicações por projeto, mostrar popup e saltar para a aba correspondente em 「维修资金使用详情」 (screenshot1=popup de seleção, screenshot2=detalhe com três abas).
- 概算(15): `clickItem` ganha branch por `pathname` para ir direto à aba G do detalhe; ①概算 degradado já foi implementado no hop7 e `npm run build` passou.

## Decisões E Status
- O backend ficou em zhi2-property sobre `origin/develop/v2.6.2-yuanqu-wg`, alinhado ao gitlink pai `9da35e3b`; a troca de branch ocorreu sem alterações rastreadas e sem stash.
- A leitura ficou no domínio property; os detalhes técnicos estão em `zt1497_msg_read_contract`. A antiga restrição 「backend não muda/não commita」 foi revogada e não se deve perguntar novamente se B é feito, nem sobre branch do backend ou abordagem de leitura.
- O código B1 de leitura já foi implementado localmente e não está commitado; `mvn compile` falhou antes de alcançar as mudanças por dependências pré-existentes ausentes (`com.zhishu.be.core.domain.BaseEntity`, `zhi2-property-api`), sem relação com esta alteração; é preciso补全 dependências e recompilar.
- O plano foi rejeitado inicialmente por P0 porque a API de leitura estava apenas local/não commitada; depois foi corrigido. Desde a confirmação anterior, as duas mudanças foram correções de exatidão: uso de `relBusinessId` e inclusão do backend de leitura já escrito; detalhes de vínculos e APIs ficam em `zt1497_publicity_relation`.
- Em 2026-12-08, o plano `园区V2H5/zt1497-msgurl-select-apply-20261208-1115.md` foi aprovado com `approved_sha256=a52cb1b4c87ab69bb44e287f7fbceb7b4036a26de82d018bdea0da64b646d077`, `approved_version=2`, `verdict=pass`, nota 86/100 e 0 bloqueios P0; avaliador `workbuddy/hy4flash-free`. O assistente registrou aprovação (`status: approved`, `human_confirmed: true`) com base na confirmação anterior e em 「一并做」.

## Pendências
- A revisão manteve três itens P1: limite de entrega do zhi2-property ambíguo, marcado como área cinzenta; faltam testes de `msgUrl` e de filtro de permissão por `projectId`; faltam detalhes de falha de leitura, idempotência de duplo clique e consistência de `readFlag` após refresh.
- B2/B3 de interface e F1/F2/F3 de frontend continuam pendentes; a alteração B no frontend não começou; o retorno ao ZenTao não foi feito; o local das branches B2/B3 (zhi2-autonomy detached `40e9e956` vs zhi2-maintenance Huishan `bd7278e` vs novo yuanqu-wg) ainda precisa de uma checagem clarify-first antes da implementação.
- A implementação começou após a aprovação; a lista de tarefas foi atualizada; a branch `develop/v2.6.2-yuanqu-wg` foi configurada para rastrear a origem e ativada; a âncora de detalhe de 公示 do C-end foi inspecionada, com detalhes técnicos em `zt1497_publicity_relation`.
- Restrições reutilizáveis de frontend/build e documentos de handoff estão em `zt1497_build_notes`; não refazer as análises lá listadas.


<!-- MEMORY_FIELDS
{
  "category": "禅道需求",
  "name": "zentao_story_1497",
  "source_extraction_id": "eda5fd6812734ec5a5fa9cfc8e74be9f",
  "version": 3,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "禅道需求",
  "name": "zentao_story_1497",
  "source_extraction_id": "eda5fd6812734ec5a5fa9cfc8e74be9f",
  "version": 3,
  "memory_type": "entities"
}
-->