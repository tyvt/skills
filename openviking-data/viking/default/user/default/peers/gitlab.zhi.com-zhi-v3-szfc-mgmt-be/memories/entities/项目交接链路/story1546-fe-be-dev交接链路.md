# story1546-fe-be-dev交接链路
`story1546-fe-be-dev` 是苏州市房地产检测V3后端仓库围绕 C 端租赁前后端同步开发（story1546）的交接链路。

## 链路状态
- chain_id=story1546-fe-be-dev，hop=5，maxHops=10；2026-12-09 因 hop4 会话成本触顶交接进入 hop5。
- 交接证据：[cost-meter] 上一步未命中 27k tokens（>10k）极高；本会话等效成本 160k（>150k，含 cache 重读）；交接发生在步骤边界。
- hop4 已完成（勿重做）：后端 B1–B5 编译通过（mvn -pl zhi3-presale compile EXIT=0）、npm install EXIT=0（477 包）、F4 easycom+全局样式、设计稿定位、12 页 UI 还原（build:h5 EXIT=0）、页面数核对、dist 产物确认、部署面板排查。
- hop4 边界状态：页面数核对/dist 确认/面板排查完成，F5 验证门未启动（无截图、无 ask 等待、无 build/commit），护栏允许交接。

## 未完成项与门
- F5 前端验证门（P0）：先按「部署必注册」注册前端仓 local 8202 → gen conf + reload nginx → HTTP 200 → agent-browser 逐页验证 12 页 → 截图落 $env:TEMP 带时间戳 → analyze_image 自检 → 正文 present+正斜杠内嵌 → 用户确认 → 才提交/推送/回写 → 最后清产物；图确认前禁删。
- 接口联调：后端网关地址经面板注入 VITE_BASE_API（当前 src/api/request.js 基址 import.meta.env.VITE_BASE_API || '' 未注入），实测登录→核验→暂存→回填→提交→证明下载（3.1–3.11）。
- C 端 mine/进度节点深化：Controller 层轻量拼装（mine 空统计、progress 4 节点），B2 可按 APPLICANT_USER_ID 隔离做真实统计与节点时间。
- 提交：后端 worktree + 前端新仓均未提交；后端 feature/story1546-cend 随前端验证后统一处理。
- 禅道任务验证门通过即默认提交推送+回写，禁二次问（唯一例外：用户明示暂不提交）。

## 部署面板与脚本
- 部署面板 D:/repository/skills/deploy-env/registry.sqlite 现有 26 项目；前端新仓未注册（无 project key/env）、8202 空闲；nginx.conf 已 include D:/nginx/conf/env-sites/*.conf。
- 注册脚本 upsert_env.py --project <key> --env local --port 8202 --frontend-url ... --backend-gateway ... --dist-root ... --project-display ...（CLI 见 upsert_env.py:139-162）。
- gen_nginx_sites.ps1 由注册表全量生成 conf；注册表含垃圾端口 127（2334-registration/local）不冲突，勿删。
- bug 复现/验证先查面板 query_env.py <project> <env> 或看板 /api/state 取地址/账号/密码，禁猜；部署必注册，禁绕过面板直改 nginx。

## 计划与流程
- 批准计划 D:/plan/苏州市房地产检测V3后端仓库/session-20261209-fe-be-dev.md，approved_version=2，approved_sha256=587d16cbfb5a8e080d961fb96ae2edb8a8239b1472a2ba3a914e0667d48eef55，human_confirmed=true。
- 落地门槛：新会话改代码前先 todo_write 列计划 + 跑基线 build（或写明未执行+原因）。
- 新会话第一步：读本文件第 5 节 chain 元信息并回报目标与未完成项；启动 F5；验证门过后再联调/深化/提交；未完成项非空且再触顶则按 hop=6 交接；hop≥10 或已完成为空则链路终止。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "项目交接链路",
  "name": "story1546-fe-be-dev交接链路",
  "source_extraction_id": "9a71d1b6f6204943b4d44682597fdbaa",
  "version": 1,
  "memory_type": "entities"
}
-->