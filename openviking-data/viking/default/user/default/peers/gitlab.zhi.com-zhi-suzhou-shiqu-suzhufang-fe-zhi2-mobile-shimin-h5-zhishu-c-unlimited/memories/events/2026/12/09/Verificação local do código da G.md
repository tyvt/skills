# Verificação local do código da G（记录）
Em 2026-12-09, a verificação do arquivo D:/repository/苏住房G/zhi2-web-admin/src/api/article/visitLog.js mostrou que recordVisit chama POST `${BASE}/record` com { bizType, bizId } no corpo, indicando que o código local da G já usava body; a suspeita ficou no código implantado.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: [cwd: resolvedFrom=D:\repository\苏住房C; cwdSource=workingDirectory.]
=== FILE: D:\repository\苏住房G\zhi2-web-admin\src\api\article\visitLog.js (Lines 1-13 of 13) ===
[Notice: revision=a1ea9b19bafaccb25907a7638b0fd3cf7f57bba8362d4829e4aded6c5d0df721; bytes=409.]
1 | import { GET, POST } from '@/api'
2 |
3 | const BASE = '/article/visitLog'
4 |
5 | /** 埋点：仅已发布详情查看态调用（userId 服务端从登录态取） */
6 | export function recordVisit(bizType, bizId) {
7 |   return POST(`${BASE}/record`, { bizType, bizId })
8 | }
9 |
10 | /** 查询阅读统计：{ pv, uv } */
11 | export function getVisitCount(bizType, bizId) {
12 |   return GET(`${BASE}/count`, { bizType, bizId })
13 | }
[Notice: 13 items displayed; complete=true; TruncatedBy: none; nextOffset=14; omitted=0; matched=13; failed=0.]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: 本地 G 端代码已是 body 传参（`visitLog.js:7`），问题在部署代码。查面板登记和该域名对应的站点配置。

<!-- MEMORY_FIELDS
{
  "event_name": "Verificação local do código da G",
  "goal": "Checar código local",
  "summary": "Em 2026-12-09, a verificação do arquivo D:/repository/苏住房G/zhi2-web-admin/src/api/article/visitLog.js mostrou que recordVisit chama POST `${BASE}/record` com { bizType, bizId } no corpo, indicando que o código local da G já usava body; a suspeita ficou no código implantado.",
  "ranges": "80-86",
  "source_extraction_id": "d5c359b8cf3b40158098f29814bb0094",
  "version": 1,
  "memory_type": "events"
}
-->