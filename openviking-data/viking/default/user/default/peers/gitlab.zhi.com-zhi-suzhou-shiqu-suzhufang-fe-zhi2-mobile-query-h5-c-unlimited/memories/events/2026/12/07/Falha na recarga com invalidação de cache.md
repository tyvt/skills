# Falha na recarga com invalidação de cache（记录）
Em 2026-12-07, a tentativa de recarga com cache-buster para `http://localhost:8150/?v=7303d#/pages/home/index` terminou em `chrome-error://chromewebdata/`, com scripts e eixos vazios; o assistente disse que tentaria abrir novamente.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: The browser is serving a stale cached bundle (`index-D1NLZ7a_.js` vs current `index-P5Q76_0m.js`). Let me hard-reload with a new cache-buster.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]
"http://localhost:8150/?v=7303d#/pages/home/index"
chrome-error://chromewebdata/
"{\"scripts\":[],\"axes\":[]}"

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: `chrome-error://chromewebdata/` — the navigation failed. Let me retry the open.

<!-- MEMORY_FIELDS
{
  "event_name": "Falha na recarga com invalidação de cache",
  "goal": "registrar falha de recarga",
  "summary": "Em 2026-12-07, a tentativa de recarga com cache-buster para `http://localhost:8150/?v=7303d#/pages/home/index` terminou em `chrome-error://chromewebdata/`, com scripts e eixos vazios; o assistente disse que tentaria abrir novamente.",
  "ranges": "157-160",
  "source_extraction_id": "64f2fb549e754d62a844f80d1427fcb7",
  "version": 1,
  "memory_type": "events"
}
-->