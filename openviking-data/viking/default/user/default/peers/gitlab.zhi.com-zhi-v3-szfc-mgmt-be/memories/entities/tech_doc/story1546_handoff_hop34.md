# HANDOFF-CHAIN-story1546-fe-be-dev-hop34（实体记录）
2026-12-09 的续接会话读取 hop33 交接文档，将 API 基址改为 9213 并重跑前端构建。

## 链路续接
- chain_id=story1546-fe-be-dev；本会话读取 `D:/plan/苏州市房地产检测V3后端仓库/HANDOFF-CHAIN-story1546-fe-be-dev-hop33-20261209-1806.md`（曾误把 .md 当图片读取失败，应使用文本读取器）。
- 无 maxHops（AGENTS.md P0）：仅当第 4 节清空且第 9 节目标达成才终止；再次触顶时排下一跳，prompt 禁带 maxHops。
- 原始目标（用户原话逐字）：同步开始前后端开发；验收＝后端 7 项编译、前端 12 页验证门、3.1–3.11 接口联调。

## 基址变更与构建
- `.env`（`D:/repository/苏州市区租赁一件事H5/.env`）改为 `VITE_BASE_API=http://127.0.0.1:9213`（面板确认 backend_gateway），取代 hop31 登记的 8080。
- build:h5 重跑（job bash-ece06e79d60c44df「重跑前端 build:h5 固化 9213 基址」）EXIT=0；bundle `dist/build/h5/assets/leaseContract.BjUby4RC.js` 含 127.0.0.1:9213（grep count=1），取代 leaseContract.L4AlWXrv.js（8080）。
- 这绕过 hop31 阻断：8080 网关对 `/leaseContract/c/*` 返回 404（把前缀当静态资源），基址现直连 presale 9213。

## 服务状态
- presale PID 21976 监听 9213；gateway（common-gateway-3.0.0-SNAPSHOT.jar）PID 29508 监听 8080；nginx PID 30760 监听 8202——全部存活。
- PID 12368/33816/37696 是 DBX 的达梦 agent（agent.jar），非业务服务；勿终止。
- 勿重启、勿 job_kill；用 `curl -w "%{http_code}"` 或 wmic 确认存活；仅端口变 000 时按命令重启。

## API 与坑
- `src/api/leaseContract.js`（34 行）：前缀 `/leaseContract/c`，数据按登录隔离，前端不发 userId；函数 loginByTicket、propertyRightVerification、verificationInfo、save、detail、mine、submit、certificate、extensionSave、lessee(list/add/update/delete)、lessor(list/add/update/delete)、coOwner(save/list)。
- worktree 内对 login/captcha 的宽泛 grep 得 609 条并被截断——优先直接路径而非全仓扫描。
- token-guard 把粘贴的 skill 截断到 2500 字符；按已显示步骤继续，勿重读整份文档。

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "story1546_handoff_hop34",
  "source_extraction_id": "483fa8a267de4c54b69473b2d6b74fa2",
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "version": 2,
  "memory_type": "entities"
}
-->