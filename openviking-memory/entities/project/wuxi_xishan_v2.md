# 无锡西山 V2 zhi2-web-admin
无锡西山 V2 zhi2-web-admin 是用于修复前后端缺陷并把结果写入禅道的房地产管理子模块。

## 构建与工具链
- 后端编译命令为 `mvn -pl zhi2-autonomy/zhi2-autonomy-server -am compile -DskipTests`，使用 Maven 3.9.16 和 Java 8；不存在 `mvnw` wrapper；构建门禁中的 `npm run build` 映射到这个 Maven 基线。
- 生产改动需要批准的基线；2026-12-03 10:09:32 的基线为 rc=0/BUILD SUCCESS，复核 exitCode 0；不存在 watchdog 脚本，因此使用 `pwsh run_in_background` 并配合独立的 `.task-state` 文件。
- 修改后的 `DecisionRangeMapper.xml` 编译 rc=0；hop9 的 nginx 改动不需要前端重建，因为 `dist` 已构建并以静态方式提供。

## 验证环境
- agent-browser 通过移除陈旧守护进程恢复，doctor 有响应；Chrome 相关失败无关，因为配置使用 Edge；`localhost:8193` 和 `example.com` 可达，而 `*.zhi.com` 网关在会话、路由和 allowlist 中持续显示 `ERR_BLOCKED_BY_CLIENT`。
- 本地路由中，部署面板 `backend_gateway` 从旧测试网关改为新开发网关；因生成器解析失败且会覆盖手工调好的 WAF `X-Forwarded-For ""`，直接编辑 `nginx.conf` 和 Host 头，nginx 验证并重载，`x-proxy-url` 显示开发网关代理到 `172.10.6.1:8080`。
- 通过 `http://localhost:8193/` 登录成功；solver 的 MSYS CLI 自动检测失败后，验证码由视觉工具识别；data URI 声明 GIF 但实际是 JPEG；页脚遮住登录按钮，需要一次 JavaScript 点击。
- 后端需要 Nacos `192.168.1.110:18848`。

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "wuxi_xishan_v2",
  "source_extraction_id": "1043fc494a4d4671b3140f136aa648cc",
  "version": 10,
  "source_extraction_ids": [
    "b454ff581b6940e7af3e1eb4140b6491",
    "ce2cb4f86f97488d9503708017853232"
  ],
  "memory_type": "entities"
}
-->