# deploy-env（实体记录）
deploy-env 是用于多环境部署查询与登录的技能，按访问端口切分接口目标并让前端零环境感知。
## 设计
- 一份 dist 按访问端口切接口目标（同源、前端零环境感知）。
- 项目×环境二维，每项目独占端口段；切换环境等于换端口，零代码改动、零 nginx 重启。
- 基目录是 C:\Users\Administrator\.；相对路径 dsh\skills\deploy-env 需按该基目录解析。
- 环境定位按 project+env 进行，前端无需感知环境差异。
## Nginx配置
- D:\nginx\conf\env-sites\*.conf 是 gen_nginx_sites.ps1 从注册表生成的 nginx 片段，每个 project×env 一个 server{}。
- 顶层 include 写入 D:\nginx\conf\nginx.conf，配置不放在本仓项目目录内。
- 归档片段在 D:\nginx\conf\sites-archive\。
## 密码处理
- 密码绝不入库：secret_ref 只存占位符；单环境账号格式为 {{ov_privacy:deploy_env/<project>/<env>/password}}。
- 多角色账号占位符格式为 {{ov_privacy:deploy_env/<project_key>/<env>/<role>/password}}。
- 真实密码由 agent 经 ov_privacy 解析后通过 POST /api/secrets/inject 注入看板进程内存，采用本地+token+白名单鉴权且不落盘。
- 看板默认显示 ****；点击“显示”通过 POST /api/account/reveal 取明文，未注入返回 need_reload。
## 维护
- 迁移脚本 migrate_projects.py 具备幂等、备份和审计能力。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "部署技能",
  "name": "deploy_env",
  "source_extraction_id": "9f3c16ab3bb04cb99b5e8dab276e9c85",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "部署技能",
  "name": "deploy_env",
  "source_extraction_id": "9f3c16ab3bb04cb99b5e8dab276e9c85",
  "version": 1,
  "memory_type": "entities"
}
-->