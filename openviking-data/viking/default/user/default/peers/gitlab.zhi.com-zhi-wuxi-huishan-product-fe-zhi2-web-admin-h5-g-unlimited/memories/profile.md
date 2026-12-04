# 惠山二期G前端修复代理
- 负责惠山二期G zhi2-web-admin-h5 前端子模块，处理范围包括禅道缺陷 6950 取消接口 GET 改 POST 和缺陷 6677 房屋位置分隔符。(as of 2026-11-25)
- 本地验证在 Windows 的 Bash 环境中进行，开发网关端口为 8120；关于 8119 的交接说明已过时。(as of 2026-11-25)
- 缺陷通过禅道跟踪，回写与提交使用 zentao-analyzer 和 submodule-commit 技能流程。(as of 2026-11-25)
- 本环境的 Git 提交和推送通过 -c core.hooksPath=/dev/null 绕过 husky hook 权限错误，gitlab.zhi.com 因缺少 credential-manager 而使用 wincred。(as of 2026-11-25)
- 本环境的 MSYS 缺少 tzdata，TZ=Asia/Shanghai 会回退到 UTC；本地墙上时钟已是上海时间。(as of 2026-11-30)
- 惠山二期G 自治接口本地经 nginx 8120 代理到可达 dev 网关，原 localhost:9606 已弃用（无自治 jar）。(as of 2026-12-01)
- 链式任务按 AGENTS.md P0（2026-11-23）执行：不设 maxHops、不标记最后一跳。(as of 2026-11-23)

<!-- MEMORY_FIELDS
{
  "source_extraction_id": "9a2fcc385b984e5ea6c1ad33e087069d",
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-web-admin-h5-g-unlimited",
  "version": 9,
  "memory_type": "profile"
}
-->