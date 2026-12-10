
- 部署前先将前端改动构建到 `dist`；不启动本地开发服务器（`npm run dev`、Vite、webpack serve、`next dev`）。
- 通过本地 nginx UI 部署：将已有站点的根目录更新为项目 `dist`，若不存在则新增站点。
- E2E 与集成测试使用 nginx 部署的站点，绝不使用开发服务器。
- 不用 `serve`、`live-server`、`http-server` 或 `python -m http.server` 替代 nginx UI。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "user": "tiany",
  "topic": "deployment_workflow",
  "source_extraction_id": "56b476afd81847f5bfbcc4e007039af5",
  "version": 1,
  "memory_type": "preferences"
}
-->