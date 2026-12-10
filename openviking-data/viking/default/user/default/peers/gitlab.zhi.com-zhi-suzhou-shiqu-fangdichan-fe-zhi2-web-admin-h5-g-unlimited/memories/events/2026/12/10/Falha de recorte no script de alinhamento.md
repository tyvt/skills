# Falha de recorte no script de alinhamento（记录）
Em 2026-12-10, o arquivo C:\Users\Administrator\AppData\Local\Temp\mm-align2.js foi criado, atualizado e executado, mas a execução terminou com código de saída 1 e erro "bitblt reading outside image" em PNG.bitblt chamado por crop, usando Node.js v22.23.2.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: <path>C:\Users\Administrator\AppData\Local\Temp\mm-align2.js</path>
<type>file</type>
<content>
Created file
</content>
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: [stderr]
D:\repository\门户\node_modules\pngjs\lib\png.js:138
    throw new Error("bitblt reading outside image");
          ^

Error: bitblt reading outside image
    at PNG.bitblt (D:\repository\门户\node_modules\pngjs\lib\png.js:138:11)
    at crop (C:\Users\Administrator\AppData\Local\Temp\mm-align2.js:23:7)
    at Object.<anonymous> (C:\Users\Administrator\AppData\Local\Temp\mm-align2.js:30:16)
    at Module._compile (node:internal/modules/cjs/loader:1781:14)
    at Object..js (node:internal/modules/cjs/loader:1913:10)
    at Module.load (node:internal/modules/cjs/loader:1505:32)
    at Function._load (node:internal/modules/cjs/loader:1309:12)
    at wrapModuleLoad (node:internal/modules/cjs/loader:254:19)
    at loadCJSModuleWithModuleLoad (node:internal/modules/esm/translators:335:3)
    at ModuleWrap.<anonymous> (node:internal/modules/esm/translators:235:7)

Node.js v22.23.2
[exit code: 1]
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: The file C:\Users\Administrator\AppData\Local\Temp\mm-align2.js has been updated successfully.
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: [stderr]
D:\repository\门户\node_modules\pngjs\lib\png.js:138
    throw new Error("bitblt reading outside image");
          ^

Error: bitblt reading outside image
    at PNG.bitblt (D:\repository\门户\node_modules\pngjs\lib\png.js:138:11)
    at crop (C:\Users\Administrator\AppData\Local\Temp\mm-align2.js:23:7)
    at Object.<anonymous> (C:\Users\Administrator\AppData\Local\Temp\mm-align2.js:30:16)
    at Module._compile (node:internal/modules/cjs/loader:1781:14)
    at Object..js (node:internal/modules/cjs/loader:1913:10)
    at Module.load (node:internal/modules/cjs/loader:1505:32)
    at Function._load (node:internal/modules/cjs/loader:1309:12)
    at wrapModuleLoad (node:internal/modules/cjs/loader:254:19)
    at loadCJSModuleWithModuleLoad (node:internal/modules/esm/translators:335:3)
    at ModuleWrap.<anonymous> (node:internal/modules/esm/translators:235:7)

Node.js v22.23.2
[exit code: 1]

<!-- MEMORY_FIELDS
{
  "event_name": "Falha de recorte no script de alinhamento",
  "goal": "depurar recorte",
  "summary": "Em 2026-12-10, o arquivo C:\\Users\\Administrator\\AppData\\Local\\Temp\\mm-align2.js foi criado, atualizado e executado, mas a execução terminou com código de saída 1 e erro \"bitblt reading outside image\" em PNG.bitblt chamado por crop, usando Node.js v22.23.2.",
  "ranges": "3,5-11,13,15-21",
  "source_extraction_id": "57ae19d5dac64d92a78e4736787f0c5b",
  "version": 1,
  "memory_type": "events"
}
-->