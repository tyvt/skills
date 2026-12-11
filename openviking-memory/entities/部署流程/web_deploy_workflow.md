# Web 部署工作流
Story1546 租赁 H5 的 web-deploy 工作流要求用构建产物和本地 nginx UI 做联调，不启动前端开发服务器。

## 环境约束
- 2026-12-11 `web-deploy` 技能要求不要启动本地前端开发服务器，包括 `npm run dev`、Vite、webpack serve、`next dev`。
- E2E 与联调检查访问 nginx 部署站点而非 dev server；不要用 `serve`、`live-server`、`http-server`、`python -m http.server` 替代 nginx UI。

## 部署步骤
- 改完先 build 产出 `dist`；用本地 nginx UI 将现有站点根目录更新到本项目 `dist`，无站点则新建。


<!-- MEMORY_FIELDS
{
  "category": "部署流程",
  "name": "web_deploy_workflow",
  "source_extraction_id": "2c5be9a9ede2402d9325c57d43f2fa3a",
  "version": 1,
  "memory_type": "entities"
}
-->