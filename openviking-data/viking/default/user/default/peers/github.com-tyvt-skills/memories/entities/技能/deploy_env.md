# deploy-env
多环境部署查询与登录 skill，给定 project+env 从 registry.sqlite 取端口、前端 URL、后端网关、账号和密码引用，resolve 密码后用 agent-browser 登录目标环境。

## 用途与触发
- 用于按环境切换端口、查询某项目某环境的访问地址、自动化登录某环境后台
- 一份 dist 按访问端口切换接口目标，同源、前端零环境感知
- 项目 × 环境二维，每个项目独占端口段
- 切换环境等于换端口，零代码改动、零 nginx 重启

## 数据与流程
- 从 registry.sqlite 读取端口、前端 URL、后端网关、账号和密码引用
- resolve 密码后使用 agent-browser 登录目标环境

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技能",
  "name": "deploy_env",
  "source_extraction_id": "8b7846bce0754efd8395149745e83986",
  "version": 1,
  "memory_type": "entities"
}
-->