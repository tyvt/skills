# web-deploy 前端部署技能
前端改完先构建产出 dist，再用本地 nginx UI 部署，E2E 与联调只访问 nginx 站点而非 dev server。

## 部署流程
- 改完代码先构建产出 `dist`；已有站点更新 root 到项目 `dist`，没有则新增站点。
- E2E 与联调访问 nginx 部署后的站点，不连 dev server。
- 技能位置：`C:\Users\Administrator\.` + `dsh\skills\web-deploy`。

## 强制规则
- 不在本地启动前端开发服务器：禁止 `npm run dev`、Vite、webpack serve、`next dev`。
- 不用 `serve`、`live-server`、`http-server`、`python -m http.server` 替代 nginx UI。

## 本机验证
- 本地 `8167` 指向已有旧 `dist`，需先构建再验证（2026-12-11 发现旧 dist 仍是租赁备案页，非协议终止页）。


<!-- MEMORY_FIELDS
{
  "category": "DSH技能",
  "name": "web-deploy",
  "source_extraction_id": "db2b6190a456439290524360de897146",
  "version": 1,
  "memory_type": "entities"
}
-->