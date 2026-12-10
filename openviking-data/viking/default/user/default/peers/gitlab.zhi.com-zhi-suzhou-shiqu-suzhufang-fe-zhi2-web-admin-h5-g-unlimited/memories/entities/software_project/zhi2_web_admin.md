# Zhi2 Web Admin（记录）
Zhi2 Web Admin is the Suzhou housing front-end project in the current peer workspace.

## Repository
- The repository root is D:\repository\苏住房G\zhi2-web-admin.
- Agent tooling required narrower glob paths under that repository root instead of scanning the root.
- The parent repository tracks zhi2-web-admin as a git submodule via a gitlink, on branch develop/v2.6.2-suzhufang.

## Application
- The running platform title shown in the browser was "ST苏住房智慧物业管理平台ST".
- The homepage URL observed was http://localhost:8166/#/index.

## Architecture
- Static router options did not show all injected admin routes, but the router matcher did.
- Article Vue views exist under src\views\article, including components, problem, video, and multiple richText folders.
- components/index.vue defines a component named RichText and uses listMixins and ListTemplate.js.
- Reading-count statistics use src/mixins/visitLogMixin.js, which imports recordVisit and getVisitCount from @/api/article/visitLog, reads the count in detail view mode and records a visit only when the article is published.

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "zhi2_web_admin",
  "source_extraction_id": "216762b19a1d4d21ad7ed967d1e7c05a",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->