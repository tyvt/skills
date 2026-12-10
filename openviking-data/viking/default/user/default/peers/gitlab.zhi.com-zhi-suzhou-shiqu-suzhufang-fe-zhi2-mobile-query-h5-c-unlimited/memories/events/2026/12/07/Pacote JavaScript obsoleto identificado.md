# Pacote JavaScript obsoleto identificado（记录）
Em 2026-12-07, o navegador carregava `index-D1NLZ7a_.js` enquanto `dist/index.html` e o `index.html` servido apontavam `index-P5Q76_0m.js`; o assistente concluiu que o navegador usava um pacote JavaScript em cache obsoleto.
# 2026-12-07 (Monday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]
"[\"http://localhost:8150/assets/index-D1NLZ7a_.js\"]"
=== current dist chunk ===

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: The browser loaded `index-D1NLZ7a_.js` — need to compare with current dist. Let me check the actual served entry.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]
=== dist/index.html script refs ===
src="./assets/index-P5Q76_0m.js"
=== served index.html script refs ===
src="./assets/index-P5Q76_0m.js"
=== dist/index.html timestamp ===
-rwxrwxrwx 1 Administrators None     1095 Dec  7 11:16 D:/repository/苏住房防汛C端/dist/index.html

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: The browser is serving a stale cached bundle (`index-D1NLZ7a_.js` vs current `index-P5Q76_0m.js`). Let me hard-reload with a new cache-buster.

<!-- MEMORY_FIELDS
{
  "event_name": "Pacote JavaScript obsoleto identificado",
  "goal": "comparar pacote carregado",
  "summary": "Em 2026-12-07, o navegador carregava `index-D1NLZ7a_.js` enquanto `dist/index.html` e o `index.html` servido apontavam `index-P5Q76_0m.js`; o assistente concluiu que o navegador usava um pacote JavaScript em cache obsoleto.",
  "ranges": "152-157",
  "source_extraction_id": "64f2fb549e754d62a844f80d1427fcb7",
  "version": 1,
  "memory_type": "events"
}
-->