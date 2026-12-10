
- 不要启动本地前端开发服务器，包括 `npm run dev`、Vite、webpack serve 或 next dev。
- 修改前端代码后，先构建并产出 `dist`。
- 使用本地 nginx UI 部署：将已有站点根目录更新为项目的 `dist`，若不存在则新增站点。
- 使用 nginx 部署的站点进行 E2E 和集成测试；不要连接开发服务器。
- 不要用 `serve`、`live-server`、`http-server` 或 `python -m http.server` 替代 nginx UI。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "user": "default",
  "topic": "frontend_deployment",
  "source_extraction_id": "95a68cbbd9cd4929882bb47936ead08a",
  "version": 1,
  "memory_type": "preferences"
}
-->