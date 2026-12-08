# Summary
Em 2026-12-07, a revisão apontou que eventId vazio e subject vazio em pre tinham formato de URL indefinido e que URLSearchParams poderia codificar a query de modo diferente da concatenação atual. A sugestão foi acrescentar testes unitários de fetchTemplate cobrindo pre com subject padrão property, mid/post sem subject e eventId vazio com resultado explícito.
# 2026-12-07 (Monday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: ...3. [P1] eventId 为空或 pre 的 subject 为空串时 URL 形态未定义；改用 URLSearchParams 会编码 query，可能与现有字符串拼接不一致，边界未覆盖。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: ...3. 为 fetchTemplate 补单测：pre 缺省 subject=property，mid/post 不带 subject，空 eventId 有明确结果。

> 审核通过：人工确认后设置 status: approved / human_confirmed: true，并绑定本响应的 approved_sha256 与 approved_version。

[Tokens] Prompt: 2869, Completion: 4125

<!-- MEMORY_FIELDS
{
  "event_name": "ressalva_sobre_casos_limite_de_url",
  "goal": "registrar testes de borda",
  "summary": "Em 2026-12-07, a revisão apontou que eventId vazio e subject vazio em pre tinham formato de URL indefinido e que URLSearchParams poderia codificar a query de modo diferente da concatenação atual. A sugestão foi acrescentar testes unitários de fetchTemplate cobrindo pre com subject padrão property, mid/post sem subject e eventId vazio com resultado explícito.",
  "ranges": "3,5",
  "source_extraction_id": "95dbadddb409471e89806d974b7a6de9",
  "version": 1,
  "memory_type": "events"
}
-->