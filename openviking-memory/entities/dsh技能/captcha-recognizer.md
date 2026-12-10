# captcha-recognizer（实体记录）
Skill DSH para reconhecer CAPTCHA de imagem, aritmético ou alfanumérico, usada por Playwright/E2E e login automatizado.

## Local e scripts
- Base: `C:\Users\Administrator\.` + `dsh\skills\captcha-recognizer`; no DSH Web, junction sem reinício `C:\Users\Administrator\.dsh\skills\captcha-recognizer` → `D:\repository\skills\captcha-recognizer`.
- `solve-captcha.mjs` é o núcleo; `fetch-captcha.mjs` tem `pickImageField` para `data`/`img`/`image`; `captcha-login.mjs` é o fluxo fechado recomendado.
- Gateway `http://127.0.0.1:3425/v1/chat/completions`, modelo `auto/deepseek-v4.1-flash`; nunca `auto/hy3` (sem visão). `MAGPIE_GATEWAY_KEY`=`magpie`; Node ≥ 18 com `fetch`.
- Alvo: 苏州市房地产综合服务平台 (商品房); `/api/v3.0/code` retorna `{ code, data: base64图片, captchaOnOff:true, uuid }`; CAPTCHA `a+b=?` exige resultado e `uuid`.
- Em Node/Windows, MSYS `/tmp` ≠ `C:\tmp`: `readFileSync('/tmp/ab-dom.txt')` deu ENOENT em 2026-12-09; usar caminho nativo Windows (ex.: `D:/repository/物业手持B端/.cap8182.jpg`) ou base64 via stdin.

## Reconhecimento
- Aritmética (`5+4=?`, `12-3=?`, `6×7=?`) e texto alfanumérico; operadores `+ - * / × ÷`; texto sensível a caixa.
- Entrada: arquivo, stdin base64 com `data:` opcional ou captura seletor+jpeg (ex.: `1×7=?`).
- `--json`: `answer`, `raw`, `confidence` (`high` calcula expressão; `medium` resultado/texto; `low` valor absurdo, `answer` pode vazio); exit 0 sucesso, 1 falha com motivo no stderr.
- Padrões `--vote=3`, `--upscale=2`; K votos escolhem maioria, `temperature=0.3` se K>1, empate por `confidence`; upscale aplica `vote=max(vote,N)`; `--model=NAME` substitui modelo.

## Login
- `captcha-login.mjs`: coleta→reconhecimento→login→verificação de token→saída num comando; uuid/imagem do mesmo `/code`, uuid reusado, base64 por stdin sem disco, resposta vazia troca imagem; detecta `data`/`img`/`image`.
- Prefira HTTP a formulário agent-browser; em uni-app use `type`, não `fill` (`v-model` não reage); se inevitável, clique DOM nativo porque `.login-button` pode ser coberto.
- Variáveis: `CAPTCHA_VISION_MODEL` (`auto/deepseek-v4.1-flash`), `CAPTCHA_GATEWAY_URL` (`http://127.0.0.1:3425/v1/chat/completions`), `MAGPIE_GATEWAY_KEY` (`magpie`).
- Credenciais exigem URI owner-bound completo; forma curta dá `INVALID_ARGUMENT` (2026-12-01). Handoff §8: curl no gateway, `normalizeAnswer` ou patch temporário do guard da CLI.

## Avaliação e incidentes
- 2026-11-14: `auto/hy3` confirmado em 2026-11-09 sem visão, mas ainda default na linha 21 de `solve-captcha.mjs`; SKILL.md dizia o contrário.
- Teste magpie: ruído normal 24 imagens, hy3 70,8% (17/24), deepseek 100% (24/24); ruído extremo 30 imagens, ambos ~53-57%; K=5 maioria 73,3%.
- Alavancas: P0 default deepseek (70,8%→100% sem custo); P1 maioria K=3, validação e upscale 2-3×; P2 nova imagem e fallback multi-modelo. Relatório `D:\nepository\skills\.tmp_cap\captcha-evaluation.md`; só avaliação, mudança exige plano→revisão→confirmação.
- 2026-12-01: lista de modelos incluiu `auto/hy4flash-free`; solver manteve `auto/deepseek-v4.1-flash`.
- 2026-12-01: `solve-captcha.mjs` saiu sem output (exit=0) após hop16; suspeita de guard final da CLI em caminho Windows.
- 2026-12-09: causa confirmada — o guard de CLI `import.meta.url === new URL('file://${process.argv[1]}').href` falha com caminho Windows, então `main()` nunca executa (exit=0, sem output) mesmo com gateway HTTP 200; o script exporta `normalizeAnswer`/`parseArgs`; contorno: chamar o gateway de visão diretamente ou importar essas funções.
- 2026-12-09: visão direta reconheceu CAPTCHA `6-6=?` como `0` no H5 de teste 8182 após o solver falhar; formulário uni-app preenchido com `type` (não `fill`).
- 2026-12-07: `solve-captcha.mjs` teve HTTP 400 do gateway (`invalid_request_error`/fornecedor `400101`); visão direta da imagem funcionou.

<!-- MEMORY_FIELDS
{
  "category": "DSH技能",
  "name": "captcha-recognizer",
  "source_extraction_id": "65e4187c547a4546a61e3a4a3b19d331",
  "version": 6,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "DSH技能",
  "name": "captcha-recognizer",
  "source_extraction_id": "65e4187c547a4546a61e3a4a3b19d331",
  "version": 6,
  "memory_type": "entities"
}
-->