# Summary
On 2026-12-08, the developer confirmed that `fetchProjectApplyList` calls `/autonomy/publicity/owner/listProjectApply` and that the full dev URL `/api/v2.0/autonomy/publicity/owner/listProjectApply` was reachable but returned HTTP 500 with `缺少签名参数` when called without the app's signing layer.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
236:export const fetchProjectApplyList = async (projectId) => {
237-  if (!projectId) return []
238-  const res = await api.get('/autonomy/publicity/owner/listProjectApply', {
239-    params: { projectId },
240-  })
241-  const rows = res?.data || res?.rows || []
242-  return rows.map(mapApplyRow)
243-}
244-
245-/**
246- * 查询维修申请头部信息
247- * 对应接口：GET /maintenance/fundusage/owner/selectMaintenanceApplyDetail（默认概算阶段）
248- */
249-export const fetchApplyDetail = async (applyId) => {
250-  if (!applyId) return null
251-  const res = await api.get('/maintenance/fundusage/owner/selectMaintenanceApplyDetail', {
252-    params: { applyNo: applyId, businessType: stageMeta('G').businessType },
253-  })
254-  const data = res?.data
255-  if (!data) return null
256-  return mapApplyRow(data)

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 接口是 `/autonomy/publicity/owner/listProjectApply`。我在浏览器里带上登录后的 token，针对一个项目直接调用它，验证接口是否可用。
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
"{\"keys\":[\"__DC_STAT_UUID\",\"user\"]}"

[exit code: 0]
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
"{\n \"type\": \"object\",\n \"data\": \"OBJECT(37)\"\n}"

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 既然主流程已经验证通过，就不要再纠缠 token 相关的内部细节。改用应用本身的请求方式，通过执行一次 fetch 来验证接口能不能返回数据。
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
"{\"tokenKeys\":[\"token\"],\"sample\":[\"token:string:eyJhbGciOiJIUzU...\"]}"

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: token 在 `user.data.token` 里。现在直接调用按项目查询的接口，先找一个真实可用的 projectId。
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
"{\"status\":200,\"body\":\"<!doctype html><html><head><link rel=\\\"stylesheet\\\" href=\\\"./assets/uni.d9edd3f7.css\\\"><meta charset=\\\"UTF-8\\\"/><script>var coverSupport = 'CSS' in window && typeof CSS.supports === 'function' && (CSS.supports('top: env(a)') ||\\r\\n      CSS.supports('top: constant(a)'))\\r\\n    document.write(\\r\\n      '<meta name=\\\"viewport\\\" content=\\\"width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, m\"}"

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: nginx 对未匹配的 `/autonomy/...` 返回了 index.html 这个 SPA 回退，说明这个前缀没有走反向代理转发。我需要看实际的 conf 和是哪个基础路径。
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
20:    location ~* \.(js|css|png|jpg|jpeg|gif|ico|svg|woff|woff2|ttf|eot|map|json|xlsx)$ {
25:    location /api/v2.0/ {
27:        proxy_pass http://unlimited.c.h5.shimin.mobile.v2.benefit.yuanqu.suzhou.dev.zhi.com;
29:    location /api/v3.0/ {
31:        proxy_pass http://unlimited.c.h5.shimin.mobile.v2.benefit.yuanqu.suzhou.dev.zhi.com;
33:    location ^~ /zhi2/      { proxy_pass http://unlimited.c.h5.shimin.mobile.v2.benefit.yuanqu.suzhou.dev.zhi.com; }
34:    location ^~ /zhi2-dev/  { proxy_pass http://unlimited.c.h5.shimin.mobile.v2.benefit.yuanqu.suzhou.dev.zhi.com; }
35:    location ^~ /zhi2-test/ { proxy_pass http://unlimited.c.h5.shimin.mobile.v2.benefit.yuanqu.suzhou.dev.zhi.com; }
37:    location / { try_files $uri $uri/ /index.html; }
38:    location ~ /\. { deny all; }
=== baseUrl ===
.env.development:1:# 接口请求地址，会设置到 axios 的 baseURL 参数上
.env.development:2:VITE_APP_API_BASE_URL = /api/v2.0
.env.development:9:VITE_APP_API_PROXY = http://unlimited.c.h5.shimin.mobile.v2.benefit.yuanqu.suzhou.dev.zhi.com
.env.development:10:# VITE_APP_API_PROXY = https://sipps.sipac.gov.cn/homeland-test

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 基础 URL 是 `/api/v2.0`，所以真实接口路径是 `/api/v2.0/autonomy/publicity/owner/listProjectApply`。重新试探：
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
"{\"status\":500,\"body\":\"{\\\"code\\\":500,\\\"msg\\\":\\\"缺少签名参数\\\"}\"}"

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 接口可以访问，返回 500 的原因是“缺少签名参数”。这说明接口还需要签名请求头，而应用带签名头的请求逻辑本来就能处理这一点。与其手工补签名，不如直接用正确的深链 URL 驱动真实页面，让应用自己发请求。

先看公告页的 msgUrl 是怎么构造的，这样就能走完全一致的路径。

<!-- MEMORY_FIELDS
{
  "event_name": "api_signature_issue",
  "goal": "Verify signed API route",
  "summary": "On 2026-12-08, the developer confirmed that `fetchProjectApplyList` calls `/autonomy/publicity/owner/listProjectApply` and that the full dev URL `/api/v2.0/autonomy/publicity/owner/listProjectApply` was reachable but returned HTTP 500 with `缺少签名参数` when called without the app's signing layer.",
  "ranges": "27-58",
  "source_extraction_id": "131611c8fe374e44bc7eec1bcd3e158e",
  "version": 1,
  "memory_type": "events"
}
-->