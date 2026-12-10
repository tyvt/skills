
- 接到前端部署任务时，先查注册表 (`query_env.py <project> <env>` or dashboard `/api/state`) 使用返回的 `frontend_url`/`backend_gateway`; 绝不猜端口，也不手改 `D:\nginx\conf\sites-enabled\*.conf`.
- 部署看板通过计划任务 `deploy-env-dashboard` 以 pythonw 静默自启，工作目录为仓库根；手动兜底为 `python dashboard/api.py` bound to `127.0.0.1:18098`, 被占用则回退 18099，两者都被占用则中止；页面 `/` 与状态 JSON `/api/state`.
- 安装或重建自启： `powershell -ExecutionPolicy Bypass -File install-autostart.ps1`.
- 看板显示三种 nginx 状态（nginx 命中 / 空 conf / 缺 conf）、前后端健康、近期事件，以及五个固定环境槽位（local、公司开发、公司测试、客户测试、生产）；未部署的槽位灰显。
- nginx UI 已退役；站点 conf 文件由仓库脚本维护，事件存放在 `deploy_events`.
- 收敛 nginx： `pwsh -File sync.ps1` (备份、生成片段、冲突感知归档, `nginx -t` 门禁、reload、降级健康检查回滚）；用 `-SimulateBadFragment` 做负向测试.
- 端口冲突的 conf 文件不归档也不重新生成，只记入事件供人工处理；密码不入库，token 位于 `dashboard/.token` （已 gitignore）.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "user": "Owner",
  "topic": "deploy_dashboard",
  "source_extraction_id": "4d8aa8ee0e8343f7b01c92abb7a2732b",
  "version": 1,
  "memory_type": "preferences"
}
-->