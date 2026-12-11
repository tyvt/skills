# Browser Gateway ERR_BLOCKED_BY_CLIENT 诊断（bug7192）
agent-browser 访问 `*.zhi.com` 网关域名时出现 ERR_BLOCKED_BY_CLIENT 或静默超时，而 curl 返回 HTTP 200；最终采用本地路由代理作为可用方案。

## 环境与配置
- 网关 DNS 解析到 192.168.1.30，curl 立即返回 HTTP 200；无 hosts 条目，也无 Windows URLBlocklist 策略。
- agent-browser 配置使用 Edge（msedge.exe）；doctor 的 Chrome 二进制失败与本配置无关；CLI 启动测试忽略 `executablePath`；Chrome 进程/二进制现已存在；`timeout` 不可用（RC=126），改用 `timeoutMs`。
- 陈旧会话 `bug7192-1c38ac477320` 一直存活，hop6 杀掉两个卡住的 open 任务；后来卡住的守护进程（pid 14212）doctor 输出为空，需杀掉 agent-browser 进程与会话并干净重启守护进程。
- hop9 时除 `msedgewebview2` 外无守护进程残留；清理陈旧守护进程后 doctor 恢复响应，`get url` 返回 `about:blank`，仅两项 Chrome 相关 doctor 检查失败；更早的失败来自守护进程卡死状态。
- 后台任务可能因 agent-browser 守护进程继承 stdout 而持续运行；该任务持有守护进程时不要杀它。

## 诊断发现
- Edge 成功打开 example.com；`open` 保持附着守护进程属正常；Playwright Chromium 也能启动，但因配置 `executablePath` 优先，守护进程仍用 Edge 重启。
- 干净重启守护进程后 ERR_BLOCKED_BY_CLIENT 在 Edge 上依旧，故阻断不只是守护进程问题；Windows 代理/PAC 已禁用。
- HTTP 返回 307 跳 HTTPS；HTTPS 请求在本地被阻断/不可达（`curl -k` 21 秒后 HTTP=000），支持「网关强制跳到不可达 HTTPS 端点，而非扩展或守护进程问题」的方向。
- 专用会话以及「每条命令都传 --session」的常规建议均无效；`localhost:8193` 与 example.com 可用，只有特定 `*.zhi.com` 网关跨会话、路由、allowlist 尝试都被阻断。
- shell 重定向导致 `open data:` 失败、MSYS 破坏内联 JS；应改用 stdin/临时 eval 脚本，不要当作浏览器失败。

## 已失败尝试（勿重复）
- 新会话与新 profile（两条路径）、带显式 `--allowed-domains` 的 HTTPS、IP 加 Host 头、open 前 network unroute，均仍被阻断。
- 清除路由后重试无效；即使专用会话，域名阻断依旧。
- 旧结论「守护进程卡死 + Edge 侧阻断」在守护进程修复后阻断仍存在，已被推翻。

## 可用方案与后续
- 本地路由为新的可用形式：部署面板注册表 `backend_gateway` 从旧测试网关改指向新 dev 网关；因生成器有解析错误且会覆盖 WAF 的 `X-Forwarded-For ""`，直接编辑 nginx conf/Host 头；nginx 校验并 reload 通过。
- 该路由下浏览器从不接触被阻断域名；`http://localhost:8193/` 到达登录页并成功登录，`x-proxy-url` 确认 dev 网关代理到后端 `172.10.6.1:8080`。
- 早前交接文档：hop7 `D:/plan/无锡锡山V2/HANDOFF-CHAIN-bug7192-表决详情楼幢号模糊搜索-hop7-20261203-1023.md`、hop8 `D:/plan/无锡锡山V2/HANDOFF-CHAIN-bug7192-表决详情楼幢号模糊搜索-hop8-20261203-1029.md`；hop8 日程 `schedule-d693e27c-deb9-4ff4-8acb-cbdf8dbfb5cb`，DTSTART 2026-12-03 10:30:12 +08:00，仅在交付时创建，10:30:12 后状态需为 验证，用 job_kill 清理附着守护进程的后台 open，落地交接前需要 todo 列表。
- hop9 交接给 hop10，文档 `D:/plan/无锡锡山V2/HANDOFF-CHAIN-bug7192-表决详情楼幢号模糊搜索-hop10-20261203-1048.md`，日程 `schedule-2c329b83-c0ee-4f0c-8414-1cd39ed62a24`，时间 2026-12-03 10:49:05 +08:00，`new_once`。
- 下一跳应验证修复后的后端路径（运行本地修复后端或部署网关），搜索 `10` 显示 `10幢` 并附 API/SQL 证据，关闭 UI 中陈旧弹窗，截图并获用户确认，再提交/push、回写禅道 7192（含图片与面板）、清理产物；计划审批与编译 rc=0 已完成；更早的直连思路（查面板 frontend_url/port、拦截 307 Location、确认 443 可达）仅作诊断选项。


<!-- MEMORY_FIELDS
{
  "category": "browser_automation",
  "name": "bug7192_browser_block",
  "source_extraction_id": "d6fb0c613e764bd4bdd59a18b1b447e7",
  "version": 4,
  "memory_type": "entities"
}
-->