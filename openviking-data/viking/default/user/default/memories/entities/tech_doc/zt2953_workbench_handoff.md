# Zendao 2953 工作台交接
Zendao 2953/story1548 工作台与防汛 C 端 H5 的交接记录，涵盖排程、验证、渲染阻塞和收尾。

## 审计与链路目标
- 审计有效，last_checked 2026-11-29T06:34:17+08：77,794 个真实源文件，13/22 核心符号命中（59%）；命中 checkTypeTitles、audit_status、fromCharCode、complexName、PowerShell；相关文件存在。
- 未命中项是 session ID、治理字段或工具名，因此描述与代码一致。
- 2026-11-27T17:53:41+08 裁定确认 `D:\plan\物业手持B端` 含 hop16 交接文档。
- `chain_id=禅道2953工作台新增入口及跳转`；无 maxHops/终跳标记；完成以清空 §4 为准。
- 目标：落地四项需求，用 agent-browser 实机截图请用户确认，提交推送两个仓库，并把截图回写 Zendao 2953。

## 排程与成本
- 路径模板 `D:\plan\物业手持B端\HANDOFF-CHAIN-禅道2953工作台新增入口及跳转-hop<N>-<时间戳>.md`；hop1（20261126-160042）用 `schedule-2c7e02eb…` 于 16:01:28 new_once，hop2（20261126-161130）`session-8a4bf12c…` 于 16:12:12，hop4 16:19:09，hop7 16:44:08，hop13 17:06:46。
- 2026-11-26 17:43:03 +08 通过 `schedule 350cdd19…` 从 hop15→hop16；hop16 文档 `hop16-20261126-1818.md` 有 9 节，剩余工作在 §4。
- hop17 用 `schedule-a5d59b47…`，2026-11-26 18:20:30 +08 以 `session-8624b93f…` new_once 投递；四个 prompt：文档路径、读 §9、链路元信息、一行目标。
- 成本交接：1.01M 越过 1.00M、158k 超过 150k；hop7 157k、hop13 152k；hop7 读 §5（hop=6）、排 hop7、触顶交接 hop8、继续 §4 并保留 chain_id。
- 勿重跑两仓 build、凭证 upsert、gateway 配置修复/重载、新登录 token、10 项参数检查、gateway/H5_BASE 常量改动、验证码识别；登录排障已修/重载 gateway conf 并排除；XHR `__netlog` 补丁刷新后失效；重开页面后三项输入无 DOM id（hop6），按账号/密码/验证码固定顺序引用。

## 验证结果
- req2 起始页带 `complexId`/`complexName`；2026-11-26 以 `嘉樾时代花园`、URL `complexId=667585159348728` 通过；同日本地 loopback 托管 built dist，完成 req2/3/4 实机验证。
- req3“更多”筛选隐藏行政区划通过（`from=handheld`，division idx=-1 隐藏，control idx=96 可见）。
- req4 checkType 2/3/4 隐藏“发起检查”通过（checkType=1 物业自查 idx=60 可见，2/3/4 idx=-1 隐藏）；锚点 `src/pages/project-check/records/index.vue`、`src/pages/project-check/start/index.vue`；`checkTypeTitles['1']=物业自查`，checkType 2=街镇检查。
- 四项需求均为 onLoad 客户端 URL 参数守卫（`from=handheld`、`checkType`、`complexId`/`complexName`）；`$env:TEMP\zentao-2953\`（时间戳 `20261126-180604`）四张截图完成自检、展示、内嵌，只有 API 数据调用返回 404。

## 渲染与收尾
- 根因是 Edge 对 `.test` 请求返回 `net::ERR_BLOCKED_BY_CLIENT`，不是 hop14 的 shell/截断假设；证据：curl HTTP 200、裸 IP `192.168.1.31` 在 Edge 可渲染、openresty 返回 404、系统 DNS 将 `.test` 解析到 `192.168.1.31`。
- 失败绕过：heredoc eval 导航、hosts+flushdns、`--host-resolver-rules`、Host 头注入、会话 `z2953-h5b`、禁用 HTTPS-First、干净 profile（`--cdp`/`--profile`）均 chrome-error；`python -m http.server 8188` 经 loopback 托管生产 dist，SPA 渲染，同包满足 req2/3/4 DOM 守卫。
- 提交停在 1.00M 阈值强制 P0 交接；代码提交推送和 Zendao 回写未完成；环境回滚移除 hosts 项、恢复配置、结束常驻任务，无全局污染。
- 预期仓库 `main-suzhufang`（B）和 `dev`（H5），`ahead=0/behind=0`；脏文件为 3 个 B 侧 intent、1 个新 webview、2 个 H5 intent；零字节 shell 重定向产物和生成的 `bun.lock` 需排除。
- hop17 TODO：修 `webview/index.vue:17` 换行正则，提交推送两仓（4+2 文件），用截图回写 Zendao 2953，清理临时产物与任务。


<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "zt2953_workbench_handoff",
  "source_extraction_id": "b23afd85619a47a18cbe3cee586b55cf",
  "version": 17,
  "memory_type": "entities"
}
-->