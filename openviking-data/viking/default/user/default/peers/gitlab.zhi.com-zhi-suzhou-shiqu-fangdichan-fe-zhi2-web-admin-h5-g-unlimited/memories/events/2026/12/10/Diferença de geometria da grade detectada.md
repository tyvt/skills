# Summary
Em 2026-12-10, o mm-geom.js mediu barras esperadas em xClusters [[100,107],[683,688],[1264,1270],[1556,1562],[1575,1581],[1586,1591],[1596,1601]] e yRange [190,256], e barras atuais em xClusters [[25,78],[87,94],[103,107],[658,715],[722,730],[751,754],[1296,1345],[1351,1370],[1383,1387]] e yRange [212,269]. Em y=400, as faixas brancas esperadas foram [[101,153],[603,654],[705,735],[1185,1236],[1265,1316],[1766,1818]] e as atuais [[26,83],[572,628],[659,716],[1205,1260],[1291,1348],[1837,1893]]; a conclusão foi que a grade de referência é mais estreita e recuada, enquanto a atual é mais larga e cerca de 25 px mais alta.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: <path>C:\Users\Administrator\AppData\Local\Temp\mm-geom.js</path>
<type>file</type>
<content>
Created file
</content>
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: EXPECTED bars: {"xClusters":[[100,107],[683,688],[1264,1270],[1556,1562],[1575,1581],[1586,1591],[1596,1601]],"yRange":[190,256]}
ACTUAL bars: {"xClusters":[[25,78],[87,94],[103,107],[658,715],[722,730],[751,754],[1296,1345],[1351,1370],[1383,1387]],"yRange":[212,269]}
EXPECTED white runs @y=400: [[101,153],[603,654],[705,735],[1185,1236],[1265,1316],[1766,1818]]
ACTUAL white runs @y=400: [[26,83],[572,628],[659,716],[1205,1260],[1291,1348],[1837,1893]]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: Geometry shows the reference grid is inset ~75px each side and ~8% narrower than actual. Let me check the OpenViking memory for the original HTML's container CSS that was extracted earlier.
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: The grid geometry differs: reference is ~1750px wide inset ~100px; actual is ~1880px wide inset ~25px and ~25px higher. Let me locate the original reference HTML to get exact CSS rather than guess.

<!-- MEMORY_FIELDS
{
  "event_name": "Diferença de geometria da grade detectada",
  "goal": "medir grade",
  "summary": "Em 2026-12-10, o mm-geom.js mediu barras esperadas em xClusters [[100,107],[683,688],[1264,1270],[1556,1562],[1575,1581],[1586,1591],[1596,1601]] e yRange [190,256], e barras atuais em xClusters [[25,78],[87,94],[103,107],[658,715],[722,730],[751,754],[1296,1345],[1351,1370],[1383,1387]] e yRange [212,269]. Em y=400, as faixas brancas esperadas foram [[101,153],[603,654],[705,735],[1185,1236],[1265,1316],[1766,1818]] e as atuais [[26,83],[572,628],[659,716],[1205,1260],[1291,1348],[1837,1893]]; a conclusão foi que a grade de referência é mais estreita e recuada, enquanto a atual é mais larga e cerca de 25 px mais alta.",
  "ranges": "91-96,129",
  "source_extraction_id": "57ae19d5dac64d92a78e4736787f0c5b",
  "version": 1,
  "memory_type": "events"
}
-->