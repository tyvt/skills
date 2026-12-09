# Session Handoff
DSH 的 P0 工作流：成本将尽或用户明示交接时，把未完成状态落本地文档并排定新会话；只交接，不替新会话干活。

## 触发与边界
- 用 `handoff-policy.mjs` 的 `shouldHandoff()` 精确判定；触发：cost-meter 等效成本超阈值或单步 uncachedInputTokens>10k「极高」、reasoning-watchdog 连续纯推理、步数>=150 或 uncachedInputTokens/steps>10k、用户明示交接/换会话/成本超了/接不上开新的；上下文压力非触发（1301 个历史会话压力>60% 触发 0 次，最高 51%）。
- 仅步骤边界交接；commit/build/测试进行中、前端验证门（截图未出/用户未确认）、ask 等待中、工具返回前禁止，先完成原子动作再下个边界交；前端门仅适用已进入可验证态（UI/页面/交互需出图确认），纯分析/规划无产物可交接但 §7 写验证状态与失败原因。
- 一会话只交一次、排程已建不重复建；§4 非空且任务未完成就继续交接，即使计划已批准或实现已提交。
- 默认 maxHops=10（cost-meter `maxHandoffHops`），hop>=maxHops 终止不排；P0/AGENTS.md 规定不设 maxHops 且无末跳标记时，仅以 §4 空或 §9 达成终止。
- 资源根 `C:/Users/Administrator/.dsh/skills/session-handoff`，相对路径据此解析、按需加载；token-guard 只留前 2500 字，按已给步骤执行勿整篇重读；`.md` 用文本读取器，`read_image` 仅支持 PNG/JPEG/WebP/GIF。

## 载荷与排程
- 先加载 skill；下一跳计划门前回填 frontmatter `approved_sha256`、`status:approved`、`human_confirmed:true`；`write` 落 `D:/plan/<workspace>/HANDOFF-CHAIN-<chain_id>-hop<N>-<yyyyMMdd-HHmm>.md`，不覆盖同名、目录缺失先建，chain_id 用去空格且保留中文/字母数字的稳定串，各跳共用，首跳 hop=1、下会话 +1。
- 九节固定序：交接原因与阈值证据/原始目标/已完成/未完成/关键决策与约束/文件锚点/验证状态/已知坑与禁止重做/新会话第一步；只写事实证据（路径/行号/命令），不写推理。
- §1 写触发类型+阈值原文，§2 写用户原话+验收口径，§3 写已完成并带文件:行号或命令，§4 写未完成待办按优先级，§5 首行写 chain 元信息（chain_id、hop、maxHops、原始目标、客观完成判定）并写已确认选项/P0 硬门/不可违背前提。
- §6 写已改/待改文件:行号与关联计划路径和 approved_sha256；§7 写 build/test/产物证据路径、未执行原因、验证状态（已通过/失败/未验证/未执行）与失败原因，未验证不阻止交接、门只管提交/回写；§8 写失败路径与勿重复宽搜/整读；§9 写先回报目标待办、≤3 条可执行命令、首动作读 §5 chain 元信息。
- §4 空或 hop>=maxHops 报「链路终止」不排；否则 `schedule_create` 排 hop+1，prompt 含文档路径、先报目标待办、不重跑已完成、文档冲突以文档为准并说明、chain_id/当前跳/max、继续或终止条件；title「接续 <任务名>（成本交接·hop<N>/<M>）」，DTSTART 用 Get-Date 取本地当前+10~20 秒（Asia/Shanghai，≤30 秒），RRULE `FREQ=DAILY;COUNT=1`，target `new_once`。

## 交接历史
- 2026-11-30：1.10M>1.00M 触发首次交接/停止；2026-12-01：禅道 7120 hop19 151k>150k，按 §9 第 3 步交接停止，不设 maxHops、标无末跳。
- 2026-12-02：禅道 7177 hop1 1.00M，chain_id `禅道7177图片查看器按钮`、hop1/10 默认 maxHops；再次 151k>150k、§4 非空，步骤边界停止、写文档、排 hop22。
- 2026-12-03：Dota2HelperGui hop6 用户明示交接（「可以交接任务做」）非成本触发，仍用 9 节文档 + new_once；2026-12-04：物业手持B端相对路径线上排查 hop1 1.09M>1.00M，文档 `D:/plan/物业手持B端/HANDOFF-CHAIN-物业手持B端相对路径线上排查-hop1-20261204-1329.md`，排下一跳 13:31:04 new_once。
- 2026-12-05：回测面板引入 980092 自由现金流指数 hop1 1.00M（前端验证门中），chain_id=任务名、hop=1，排 hop2；文档 `D:/plan/fund/HANDOFF-CHAIN-引入980092自由现金流指数并纳入回测面板-hop2-20261205-1353.md` 记录中证官网 568 行缓存已核、`--check-local` 通过、回测 EXIT=0（980092 -4.7%）、HTML ALL_DATA/下拉/九项指标、agent-browser 指标一致；该链前端门与清理待办，本地提交排除 `config/cyb.py` 与 `docs/backtest_validation.md`。
- 2026-12-05：P0/hop1 要求不设 maxHops、仅 §4 空才终止；交接文档 §5 仍留旧 maxHops=10，因 §4 非空且 hop<10 故 hop2 继续；2026-12-09：story1546 hop32 155k>150k，未进入可验证态仍可交接，不设 maxHops，运行 jar 不含 worktree C 端控制器导致 8080/9213 接口未加载。

## 验证与坑
- 已知坑：`git-ab.mjs --fetch` 无网络失败，本地 ahead/behind 检查省略 `--fetch`；勿用 `git add -A`；`ALL_DATA` 非 window 全局；agent-browser `select @e3` 对 930955 无效，需用完整标签；2026-12-09 credential location 的读写/复制/移动/替换/删除均被 dsh-ops 拒绝，不要重试或绕过，改 DSH 权限选择器也无效。
- 2026-12-02：P0 置顶检查无法执行（无会话列表/重排工具），UI 顺序未查未改，仍用 new_once，DTSTART Get-Date+~12s（<=30s），会话 id 以 session-cb86a4e3 开头。
- 2026-12-04：P0 置顶要求 new_once 排在 schedule_list 首位、DTSTART 当前+15s（~13:31:04）满足。
- 2026-12-05 hop2：排程 `schedule-39ff381a-6c97-4087-8c5e-77cc391d2031`、DTSTART 13:56:13（+15s）、target new_once、prompt 四项、会话 id 以 session-17c42cf6-.. 开头、deliveredAt 13:56:21、status=ended；无会话列表工具，置顶未查，以正常创建/投递确保续接。
- 2026-12-09：orchestrator-gate 要求会话内首次落盘前先 `todo_write` 列计划；门禁全项目覆盖（任何项目/cwd 首次落地改动前），会误伤 `D:/plan` 交接 `.md`（纯文档改动）与 nginx 配置编辑；先列 todo 再重试 write/edit，无需 build。


<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "session_handoff",
  "source_extraction_id": "0313eb11b63547a2b90abdeed7ccbdb0",
  "version": 19,
  "memory_type": "entities"
}
-->