# zhi2-mobile-admin-h5-b-unlimited（门户H5）
苏州住房管理端 H5 项目，Vite/Vue 构建，GitLab 归属 `zhi-suzhou-shiqu-fangdichan-fe`，活跃分支 `main`，为独立仓库而非子模块。

## 构建与部署
- 构建命令为 `npm run build`；2026-12-04 修复后构建 exit 0，产物确认含 `font-size:16px`。
- 部署面板原本无本项目注册；2026-12-04 为实机验证注册 local 环境，端口 8200，需填 `backend_gateway`。
- `portal` 环境指向另一个项目（门户）的 dist，非本项目（门户H5），不得触碰。
- nginx 同步曾因预存垃圾注册 `http://localhost:127` 探测失败而回滚，但 `门户H5` 配置与软链已生效，8200 实际提供 HTTP 200。

## 验证与样式约束
- agent-browser 须在单个脚本内串行执行 open→操作→截图→close，中途 job_kill 会终止守护进程，导致后续 eval 在 `about:blank` 重启。
- `src/styles/theme.css` 是唯一全局样式（`src/App.vue:13` 引入），`src` 内无其他 `!important` 竞争声明。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-mobile-admin-h5-b-unlimited",
  "category": "项目",
  "name": "zhi2_admin_h5",
  "source_extraction_id": "dd63482ec4434916878e53b539d9a967",
  "version": 1,
  "memory_type": "entities"
}
-->