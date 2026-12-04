# task3014 visitLog 网关与访问计数诊断状态
记录 2026-12-02 task3014-visitlog 链的 visitLog 网关与计数诊断结论；登录取码/验证码与 404 根因见「zhi2_g_captcha」「zhi2_g_login_404」，原始目标和交接待办见 hop16 交接文档。

## 链路上下文
- 2026-12-02 接续 chain task3014-visitlog hop3：读交接文档第 9 节核对目标待办，先核对 9610 与 count。
- 本地网关 `127.0.0.1:8080` 是 G 端 8165 nginx 的 backend_gateway；`suzhufang-g-local.conf:29-32` 把 `/api/v2.0/(.*)` rewrite 成 `/v2.0/$1` 转发本地网关；验证码 `/v2.0/code` 间歇 200/404，登录 POST 一直「服务未找到」。
- 2026-12-02 09:33：P0 硬交接触发（按 AGENTS.md 与文档第 5 节，本链无 maxHops，skill 模板「上限 10 跳」作废），已写 9 节交接文档并排 hop16，30 秒内排程完成，随后停手。

## visitLog 计数与网关环境
- visitLog count `/api/v2.0/article/visitLog/count`：仅本地 9610 有数据（uv=0/pv=1），8165/8167 均 404（service-expand 未注册）；8165 改 rewrite 后从 hop2 的 200 退化为 404；local 有 visitLog 但登录不通、test 能登录但没 visitLog。
- 测试库无 `T_VISIT_LOG`（仅 6 张无 visitLog 表），dev 库有 `T_VISIT_LOG`；按用户规则改用开发环境网关，继续查 dev 网关地址与 service-expand 位置。
- 2026-12-02 hop3：方案①「让本地服务被公司网关发现」经取证证伪（dev nacos `service-expand` 已有 3 实例含本地 `192.168.1.129:9610`，经 8167 仍 404；公司网关把 `/v2.0/article/visitLog/*` 固定转发到 `172.10.1.2:8080` article 主服务、不按 nacos 路由）；新阻塞点需在方案②（nginx 定向本地 9610）与方案③（后端部署公司测试环境）间重新裁决，详见 hop3 交接文档。
- 2026-12-02 hop4 纠正：hop3 的 8167 是 test 网关，文档第 5 节权威口径是 dev 网关，用错网关才致 404；实测 dev 网关 `suzhufang.shiqu.suzhou.dev.zhi.com/api/v2.0/article/visitLog/count` 返回 200、可路由 visitLog，`x-proxy-url` 指向公司 dev 侧 `172.10.1.1:8080`（非本地 9610）；方案①证伪只对 test 成立，dev 下不成立，阻塞点可用 dev 网关绕过、无需改后端路由/nginx；用户裁决新增本地 G-dev 站点(8166 空闲)，详见 hop4 交接文档。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "task3014_visitlog_gateway_diagnosis",
  "source_extraction_id": "4e23462ef3a8486c8dd727f75866f825",
  "version": 6,
  "memory_type": "entities"
}
-->