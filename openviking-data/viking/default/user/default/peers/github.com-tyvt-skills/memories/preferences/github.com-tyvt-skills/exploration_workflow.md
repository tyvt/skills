- Prefere orientações rígidas de guardrail pré-execução para exploração do host, em vez de depender apenas de avisos posteriores, texto persistente de regras e autodisciplina do modelo.
- Prefere circuit breaking preventivo previsível no ponto de interceptação agent-guard ctx.tools.guard, como buscas cegas repetidas, tentativa e erro em raiz desconhecida e leituras completas sem escopo, em vez de esperar um limite absoluto de cobrança.
- Prefere terceirizar a exploração para um subagente read-only dsh-explore, com conclusões limitadas a 30 linhas, em vez de mover a exploração para a cadeia principal do orquestrador; o pwsh cego do modelo principal é fallback porque pwsh não é bloqueado pelo agent-guard e sua latência e crescimento de contexto devem ser suportados por subagentes.
- Segue P0-2: antes da primeira exploração em uma sessão, despacha um subagente read-only dsh-explore; raízes desconhecidas, buscas entre módulos e lotes de três ou mais itens devem ser despachados primeiro; ignora este lembrete se um subagente já tiver sido despachado.
- O controlador principal recebe conclusões de no máximo 30 linhas e usa leituras locais com offset/limit; sondas exatas de read ou pwsh especificadas explicitamente pelo usuário estão isentas.

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "探索_工作流",
  "source_extraction_id": "1bcf45a51b84461c9a9ef39b061b0794",
  "source_抽取ion_id": "c2199faad5d74e5f812f40fbd8298135",
  "peer_id": "github.com-tyvt-skills",
  "version": 3,
  "memory_type": "preferences"
}
-->