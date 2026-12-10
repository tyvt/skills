# H5 administrativo zhi3 (8098): login com CAPTCHA（记录）
Pontos estáveis do login real com conta distrital no H5 administrativo de imóveis de Suzhou.

## Fluxo de login
- `POST /api/v3.0/security/auth/userLogin` faz login; `POST /api/v3.0/code` obtém o CAPTCHA.
- HTTP 200 com corpo `code=500` e mensagem `验证码错误` significa CAPTCHA errado.
- O envio exige senha criptografada pelo front-end (ex.: `NE3Cqwy3nFw3Nna6VXxScQ==`); senha em texto puro gera `密码格式错误`.
- O CAPTCHA é imagem aritmética (ex.: `6*9=?`); imagem e uuid pertencem à mesma rodada e expiram rápido se o reconhecimento demorar.
- Sucesso leva a `http://localhost:8098/#/home/todo`; a sessão fica em `sessionStorage` como `Admin-Token`.

## Obtenção e envio
- `getCode()` (`login.vue:430`, `this.$post('/code')`, `skipCrypto`) retorna base64; caminho real `/api/v3.0/code` (`VITE_APP_BASE_API='/api/v3.0'`); clicar no placeholder inicial `.login-code-placeholder` não adianta.
- Não chamar `fetch('/code')` manualmente: o backend gera uuid=B, a página mantém uuid=A e enviar `code(X)+uuid(A)` falha; recarregue a página para seguir o fluxo nativo.
- CAPTCHA, usuário e senha devem usar MCP `fill` para disparar eventos Vue; `setter` nativo é ignorado.
- Leituras visuais erradas: `6*0=0` lido como 10; a ondulação em `6*9=?` é igual manuscrito. Use `read_image` ampliado sem buscar novo código; se o script não imprime ou recorta só a borda superior, recorte na posição real sem buscar novo código.
- Sessão inválida redireciona para login; atualizar a página troca o CAPTCHA na hora e invalida resposta antiga.

## Ambiente e navegação
- Salto para 8101 não é falha de link: é redirecionamento de erro após login falhado; com proxy para backend utilizável, 8098 `/code` e `userLogin` funcionam.
- Em 2026-12-02, gateway vazio em `127.0.0.1:8080` fazia 8098 `/api/v3.0/code` retornar 404 do gateway e `data` sem imagem; causa era backend central local não iniciado, não o login.
- Em 2026-12-02, `http://localhost:8082/api/v3.0/code` retornou `404 NOT_FOUND "No static resource v3.0/code."` via proxy `unlimited.g.h5.admin...dev.zhi.com`; login por script ficou sem CAPTCHA e três itens de UI da tabela de imóveis não puderam ser validados.
- Link direto para rota hash ignora menu/sessão e deixava tela branca; entre pela página de login pela entrada de negócio. Se aspas em `agent-browser eval` forem consumidas pelo shell, use script em base64.

## Casos observados
- Respostas de CAPTCHA já vistas: `6*0=0`, `3+2=5`, `6*9=54`, `3*8=24`, `6+7=13`, `3+3=6`, `8×7=56`.
- Em 2026-12-03 (8103): `img.login-code-img` em data URL (160×60); arquivo de script + `eval --stdin` evitou escaping do shell, decodificação para arquivo e leitura por visão deram resposta `2`, enviada na mesma rodada com sucesso.
- Em 2026-12-07 (8103): usuário e senha preenchidos primeiro; `img.login-code-img` em base64 (160×60) decodificado e lido por visão, `0-0=?` respondeu `0`, enviado na mesma rodada com sucesso; sessão nova não reproduziu travamento de snapshot antigo; falha 400 do gateway em `solve-captcha.mjs` caiu para visão direta.
- On 2026-12-09, in workspace D:/repository/苏州市房地产监测V3, CAPTCHA code endpoint checks returned: POST /v3.0/code code=405, POST /api/v3.0/code code=200, POST /code code=405, GET /v3.0/code code=200; only the /api-prefixed path accepted POST.
- On 2026-12-10, CAPTCHA login attempts submitted answers 1 and 0; the sequence ended with a 验证码错误 (verification code error) dialog after a wrong-code submission.

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "zhi3_h5_captcha_login",
  "source_extraction_id": "33c766c9a36f41b0afdbda1d66cff78e",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "version": 10,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "zhi3_h5_captcha_login",
  "source_extraction_id": "33c766c9a36f41b0afdbda1d66cff78e",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "version": 10,
  "memory_type": "entities"
}
-->