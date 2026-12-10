---
decision_id: -V3/zhi2-web-admin-98151e3f
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 98151e3f41679e4695a2e54bb0f4fca244e14f30
created: 2026-10-25
dedup_key: 02a4aee16d70e700
---

# fix(api): 删除接口统一为 POST + 裸数组 body



后端所有删除接口签名均为 @RequestBody List<Long>，以下 7 处却传了
带键名的对象，Jackson 反序列化失败（HttpMessageNotReadable）：

- capital/albuild.js        /prefund/noticeBuild/delete
- capital/jhdetail.js       /prefund/planDetail/delete
- capital/umbuild.js        /prefund/useMoneyBuild/delete
- capital/umbuild.js        /prefund/useMoneyBuildChange/delete
- capital/usedtl.js         /prefund/useMoneyDetail/delete
- finance/guarantee_building.js /prefund/bondBuilding/delete
- company/brand.js          /company/brandFranchise/delete

改为与其余 115 处一致的 data: Array.isArray(x) ? x : [x]。

同时给 vite 代理新增 VITE_APP_STRIP_API_SEGMENT 开关：本地联调
szfc-mgmt 网关（common-gateway）只认 /v3.0/** 入口，原逻辑会把
/api/v3.0 整段剥成空导致 404；新开关只剥 /api、保住 /v3.0。
默认关闭，不影响走环境网关的既有联调。

144 个删除接口全量探测：body 格式不兼容 0、路由不存在 0。
Playwright e2e project-modules-crud：61 通过 / 7 跳过 / 2 失败
（失败为本地缺 docx 模板，与删除接口无关）。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->