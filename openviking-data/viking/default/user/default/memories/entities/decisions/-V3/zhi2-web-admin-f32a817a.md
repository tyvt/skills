---
decision_id: -V3/zhi2-web-admin-f32a817a
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: f32a817a2fc904627b3a3ac6c865404bcf729c75
created: 2026-11-02
dedup_key: 1a25220be71f0bec
---

# fix(certificate): 修正规划/施工许可证正证新增保存接口路径(bug6018)



正证新增/修改误用不存在的 /presale/conEngPlanLic、/presale/conEngConsLic 路径，
后端实际接口为 /presale/planLic、/presale/consLic(与 detail 一致)，
导致保存时请求命中不到处理器异常，前端提示服务器异常。改为正确路径。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->