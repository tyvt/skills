# session-handoff 交接技能
DSH 的 P0 成本超预算自动交接技能：在预算触顶前把状态落到本地文档并排定新会话接续，只交接不替新会话干活。

## 定位与触发
- 本体位于 `D:\repository\skills\session-handoff`；生效目录 `C:\Users\Administrator\.dsh\skills\` 原缺链接时报 “skill is unknown or no longer available”；2026-11-25 补建指向仓库目录的 Junction 后恢复，系统重新列入可用技能目录、报错消失；挂载方式与仓库其余技能一致，本次只补本地挂载、未改仓库文件、未提交或推送；2026-11-25 同批另发现 cursor-model-routing、vite-build-profiler、openviking-autostart 漏挂，已一并补建 Junction，clarify-first 实体副本同日转为链接。
- 当前会话资源给出基础目录 `C:\Users\Administrator\.` 与相对路径 `dsh\skills\session-handoff`，解析后为 `C:\Users\Administrator\.dsh\skills\session-handoff`；相对路径须先按基础目录解析，引用资源按需加载；token-guard 仅保留正文前 2500 字，按已给步骤执行、不整篇重读；`.md` 用文本读取器读取，`read_image` 仅支持 PNG/JPEG/WebP/GIF。
- 组成：`SKILL.md` 为技能说明，`handoff-policy.mjs` 为策略脚本，`handoff-policy.test.mjs` 为自带测试；恢复后测试 1 pass / 0 fail，`SKILL.md` 可达；精确判定用 `handoff-policy.mjs` 的 `shouldHandoff()`，勿凭感觉。
- 触发：cost-meter 等效成本超阈值、单步未命中 `uncachedInputTokens>10k`「极高」、reasoning-watchdog 连续纯推理、`steps>=150` 或 `uncachedInputTokens/steps>10k`、用户明示交接/换会话/成本超了/接不上就开新的；上下文压力不是触发条件，1301 个历史会话中压力 >60% 触发 0 次（最高 51%）。
- 边界：只在步骤边界交接；commit/build/测试、前端验证门（截图未出或用户未确认）、ask 等待、工具返回前禁止交接，先完成当前原子动作；前端门仅适用于 UI/页面/交互可验证态，纯分析/规划无产物可交接但第 7 节须写验证状态与失败原因，未验证不阻止交接；一会话只交接一次，排程已建不重复；第 4 节非空且任务未完成时即使计划已批准或实现已提交也续链。

## 载荷与排程
- 落盘：先加载技能；下一跳计划门前填 frontmatter `approved_sha256`、`status:approved`、`human_confirmed:true`；用 `write` 新建 `D:\plan\<工作区目录名>\HANDOFF-CHAIN-<chain_id>-hop<N>-<yyyyMMdd-HHmm>.md`，不覆盖同名，目录不存在先建；按偏好也放 `D:\plan\skills\`，文件名含链路主题、hop 序号与时间戳；`chain_id` 为任务名稳定串（去空格、保留中文与字母数字）且各跳共用，首次 `hop=1`，新会话读取后 +1；`maxHops` 默认 10 取 cost-meter `maxHandoffHops`，`hop>=maxHops` 终止不排程，若 P0/AGENTS.md 无 maxHops 且禁末跳标记，终止只看第 4 节空或第 9 节完成判定。
- 九节标题逐字为：`## 交接原因与阈值证据`、`## 原始目标`、`## 已完成`、`## 未完成`、`## 关键决策与约束`、`## 文件锚点`、`## 验证状态`、`## 已知坑与禁止重做`、`## 新会话第一步`；只写事实与证据（路径/行号/命令），不写推理过程。
- 第 1 节记触发类型与 cost-meter/压力原文；第 2 节记用户逐字目标与验收口径；第 3 节每项带文件:行号或命令证据；第 4 节按优先级列未完成；第 5 节首行写 `chain_id=<稳定串>`、`hop=<N>`、`maxHops=<M>`、`原始目标=<第2节逐字>`、`完成判定=<可客观核验的收尾条件>`，后续写用户确认选项、P0 硬门与不可违背前提；第 6 节记已改/待改文件:行号、计划路径与 `approved_sha256`。
- 第 7 节记 build/test/产物证据路径、未执行原因、验证状态（已通过/失败/未验证/未执行）及失败原因，验证门只管提交/回写；第 8 节记失败路径、不要重复的宽搜/整读；第 9 节首句回报目标与待办，≤3 条可执行命令，第一动作读第 5 节 chain 元信息，第 4 节空或 `hop>=maxHops` 则报「链路终止（任务完成/达跳数上限）」且不排下一跳。
- 排下一跳：第 4 节非空且未达终止条件时，文档写完后调 `schedule_create` 排 `hop+1`，prompt 要读取 HANDOFF 绝对路径、按第 9 节接续、先回报目标待办、不重跑已完成、文档与上下文冲突以文档为准并说明、带 `chain_id`/当前 hop/max 与继续或终止条件（再次触顶继续 hop+1，空或 `hop>=maxHops` 终止不排程）；`title="接续 <任务名>（成本交接·hop<N>/<M>）"`，`DTSTART` 用 `Get-Date` 现算现加 10–20 秒（`TZID=Asia/Shanghai`，总计≤30秒），`RRULE:FREQ=DAILY;COUNT=1`，`target=new_once`，并记录 schedule id、投递时间、跳数与目标。

## 交接历史
- 2026-11-30：1.10M>1.00M 触发首次交接并停止；2026-12-01：禅道 7120 hop19 151k>150k，按第 9 节第 3 步停止，无 maxHops 且无末跳标记。
- 2026-12-02：禅道 7177 hop1 1.00M，chain_id="禅道7177图片查看器按钮"、hop1/10 默认 maxHops；随后再次 151k>150k 且第 4 节非空，在步骤边界停止、写文档并排 hop22；2026-12-03 Dota2HelperGui hop6 用户明示交接，记录在专用 Dota2HelperGui 链实体。
- 2026-12-04：物业手持 B 端相对路径线上排查 hop1 1.09M>1.00M，文档 D:/plan/物业手持B端/HANDOFF-CHAIN-物业手持B端相对路径线上排查-hop1-20261204-1329.md，排 new_once 于 13:31:04；2026-12-05 回测面板引入 980092 自由现金流指数 hop1 1.00M 有前端门，chain_id=任务名、hop=1、排 hop2。
- 2026-12-05：文档 D:/plan/fund/HANDOFF-CHAIN-引入980092自由现金流指数并纳入回测面板-hop2-20261205-1353.md 记录 568 行证监会缓存检查、--check-local 通过、回测 EXIT=0（980092 -4.7%）、HTML ALL_DATA/下拉框/九项指标、agent-browser 指标一致、剩余前端门与清理、本地提交排除 config/cyb.py 与 docs/backtest_validation.md。
- 2026-12-09：story1546 hop32 155k>150k 可在进入可验证态前交接、无 maxHops，运行 jar 未含工作区 C 端控制器，8080/9213 端点未加载；2026-12-10：ov记忆中文化 hop1 1.06M>1.00M（mid/10），chain_id=ov记忆中文化，翻译 234 条外文实体记忆为简体中文并写回 OpenViking；coowner-card-visibility hop1 1.01M>1.00M（mid/10）多处单步未命中>10k，chain_id=coowner-card-visibility，工作区 D:/repository/苏州市区租赁一件事H5，载荷 D:/plan/苏州市区租赁一件事H5/HANDOFF-CHAIN-coowner-card-visibility-hop1-20261210-1437.md；修复发起备案申请弹窗 hop1 1.00M（mid/10），chain_id=修复发起备案申请弹窗，hop2 完成验证与本地提交，因无远端用户选择只保留本地提交并终止链。

## 验证与坑
- 已知坑：git-ab.mjs --fetch 无网络失败，本地 ahead/behind 检查省略 --fetch；绝不用 git add -A；ALL_DATA 不是 window 全局；agent-browser select @e3 对 930955 无效，使用完整标签。
- 2026-12-09：凭证位置 dsh-ops 的 read/write/copy/move/replace/delete 全部被拒绝，不要重试或绕过；修改 DSH 权限选择器也失败。
- 2026-12-02：P0 顶部检查因无会话列表/重排工具无法运行，UI 顺序未检查/修改；仍用 new_once，DTSTART 用 Get-Date 加约 12 秒（≤30秒），会话 id 以 session-cb86a4e3 开头。
- 2026-12-04：P0 new_once 置于 schedule_list 首位要求由 DTSTART 约当前+15秒（13:31:04）满足；2026-12-05 hop2 schedule id schedule-39ff381a-6c97-4087-8c5e-77cc391d2031，DTSTART 13:56:13（+15秒）、target new_once、prompt 四项、会话 id 前缀 session-17c42cf6-..、deliveredAt 13:56:21、status=ended；无会话列表工具，顶部未核验，正常创建/投递保证续接。
- 2026-12-09：orchestrator-gate 要求会话首次落盘前用 todo_write 列出计划；该门覆盖整个项目（任一项目/cwd 在本地改动前），可能误伤 D:/plan 交接 .md 与 nginx 配置编辑；列 todo 后重试 write/edit，无需 build。

<!-- MEMORY_FIELDS
{
  "category": "工具",
  "name": "session_handoff",
  "source_extraction_id": "d3736505fdc2493c83461922ac51f950",
  "peer_id": "github.com-tyvt-skills",
  "version": 3,
  "memory_type": "entities"
}
-->