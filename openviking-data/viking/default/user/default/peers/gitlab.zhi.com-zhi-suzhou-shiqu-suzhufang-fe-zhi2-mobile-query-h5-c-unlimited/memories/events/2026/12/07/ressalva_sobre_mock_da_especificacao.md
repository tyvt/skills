# Summary
Em 2026-12-07, a revisão apontou que o novo spec apenas interceptava /inspection/template e não informava a rota da página de preenchimento, os parâmetros kind/eventId nem os mocks das interfaces event/options necessários no fluxo sem login; por isso, os casos podiam não acionar fetchTemplate durante o redirecionamento de login. A sugestão foi documentar esses detalhes no spec.
# 2026-12-07 (Monday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: ...页面打不开则请求断言不会执行，验证按现状会失败。（灰区，待人确认）
2. [P1] 新增 spec 只写拦截 /inspection/template，未给出填报页路由、kind/eventId 传参，以及免登录需 mock 的 event/options 等前置接口，登录跳转时用例打不中 fetchTemplate。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: ...### 修改建议（suggestions）
1. E2E 用 webServer 拉起本地 H5，或先确认 8150 可访问再写 baseURL。
2. spec 写明填报页路径、kind/eventId，并列出免登录要 mock 的接口。
3. 为 fetchTemplate 补单测：pre 缺省 subject=property，mid/post 不带 subject，空 eventId 有明确结果。

> 审核通过：人工确认后设置 status: approved / human_confirmed: true，并绑定本响应的 approved_sha256 与 approved_version。

[Tokens] Prompt: 2869, Completion: 4125

<!-- MEMORY_FIELDS
{
  "event_name": "ressalva_sobre_mock_da_especificacao",
  "goal": "registrar lacunas do spec",
  "summary": "Em 2026-12-07, a revisão apontou que o novo spec apenas interceptava /inspection/template e não informava a rota da página de preenchimento, os parâmetros kind/eventId nem os mocks das interfaces event/options necessários no fluxo sem login; por isso, os casos podiam não acionar fetchTemplate durante o redirecionamento de login. A sugestão foi documentar esses detalhes no spec.",
  "ranges": "2,4-5",
  "source_extraction_id": "95dbadddb409471e89806d974b7a6de9",
  "version": 1,
  "memory_type": "events"
}
-->