# 苏住房G环境配置
苏住房G 前端项目的本地、测试、开发环境端口、网关与共享构建产物配置。

## 环境清单
- local：端口 8165，本地预览 http://localhost:8165/，后端网关 http://127.0.0.1:8080。
- test：端口 8167，本地预览 http://localhost:8167/，网关 http://unlimited.g.h5.admin.web.v2.maintain.gusu.suzhou.test.zhi.com/。
- dev：端口 8166，本地预览 http://localhost:8166/，网关 http://unlimited.g.h5.admin.web.v2.suzhufang.shiqu.suzhou.dev.zhi.com/。
- 三个环境均启用（enabled），且共用同一本地构建产物目录 D:/repository/苏住房G/dist。

## 网关可达性与登录影响
- 2026-12-10：local 网关 127.0.0.1:8080 连接被拒（TcpTestSucceeded=False），登录页取验证码接口报 502，登录无法进行。
- 2026-12-10：dev 远程网关可达（HTTP=200），因共享 dist，可用 dev 环境验证本地重建的前端。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "前端项目",
  "name": "苏住房G环境配置",
  "source_extraction_id": "800cc6805c2e40bbb49610a1ac018ec4",
  "version": 1,
  "memory_type": "entities"
}
-->