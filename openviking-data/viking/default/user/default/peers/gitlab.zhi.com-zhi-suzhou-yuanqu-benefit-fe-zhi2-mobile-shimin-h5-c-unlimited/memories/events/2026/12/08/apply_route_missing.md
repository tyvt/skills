# Summary
On 2026-12-08, while debugging why 园区V2H5's maintenance/sinking-fund application list showed a network error, projectId=1 was found invalid (HTTP 404); the real community complexId was 156 (东湖大郡花园一期), but even projectId=156 made /api/v2.0/autonomy/publicity/owner/listProjectApply return a Spring Boot 404 whose error path was /v2.0/autonomy/publicity/owner/listProjectApply without the /api prefix, so the failure was diagnosed as a backend gateway routing issue rather than a frontend defect.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ..."[\n {\n  \"url\": \"./api/v2.0/property/complex/listComplexCommunitySubdistrictByToken\",\n  \"status\": 200,\n  \"body\": \"{\\\"code\\\":200,\\\"msg\\\":\\\"操作成功\\\",\\\"data\\\":[{\\\"regionCode\\\":\\\"320571\\\",\\\"regionName\\\":\\\"工业园区\\\",\\\"subdistrictCode\\\":\\\"320571054\\\",\\\"subdistrictName\\\":\\\"金鸡湖街道\\\",\\\"communityCode\\\":\\\"320571401001\\\",\\\"communityName\\\":\\\"东湖大郡社区居委会\\\",\\\"complexId\\\":\\\"156\\\",\\\"complexName\\\":\\\"东湖大郡花园一期\\\",\\\"address\\\":\\\"已脱敏\\\",\\\"complexPhoto\\\":null}]}\"\n }\n]"

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: **找到了真实的 projectId：`complexId: "156"`**——也就是东湖大郡花园一期，与你看到的一致。

现在让我用 `projectId=156` 测试真正的深链。
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
"#/pages_sinking_fund/apply-list?projectId=156&stage=Y"
"[\n {\n  \"url\": \"./api/v2.0/autonomy/publicity/owner/listProjectApply?projectId=156\",\n  \"status\": 404,\n  \"body\": \"{\\\"timestamp\\\":\\\"2026-12-08T13:54:34.881+08:00\\\",\\\"status\\\":404,\\\"error\\\":\\\"Not Found\\\",\\\"path\\\":\\\"/v2.0/autonomy/publicity/owner/listProjectApply\\\"}\"\n }\n]"

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 关键发现：接口返回 **404**，响应格式是 Spring Boot 的 “Not Found” 错误，而且路径是 `/v2.0/...`，没有 `/api` 前缀。

这是**后端路由问题**，不是前端的问题。前端请求的是 `/api/v2.0/autonomy/publicity/owner/listProjectApply`，但网关没有这条路由。让我拿到你的截图作对比；你看到的那份列表用的是哪个接口来加载？

<!-- MEMORY_FIELDS
{
  "event_name": "apply_route_missing",
  "goal": "Diagnose maintenance list API failure",
  "summary": "On 2026-12-08, while debugging why 园区V2H5's maintenance/sinking-fund application list showed a network error, projectId=1 was found invalid (HTTP 404); the real community complexId was 156 (东湖大郡花园一期), but even projectId=156 made /api/v2.0/autonomy/publicity/owner/listProjectApply return a Spring Boot 404 whose error path was /v2.0/autonomy/publicity/owner/listProjectApply without the /api prefix, so the failure was diagnosed as a backend gateway routing issue rather than a frontend defect.",
  "ranges": "69-73",
  "source_extraction_id": "4b227f1418804fb992cc3e4516775089",
  "version": 1,
  "memory_type": "events"
}
-->