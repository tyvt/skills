# session-handoff 交接技能
session-handoff 是 DSH 的成本超预算 P0 自动交接机制：把状态写入本地文档并排定新会话接续，只交接，不替新会话干活。

## 身份与设置
- 它是 DSH 技能，路径为 D:\repository\skills\session-handoff，含 SKILL.md、handoff-policy.mjs、handoff-policy.test.mjs；2026-11-25 修复后测试为 1 通过/0 失败且 SKILL.md 可达，精确触发用 shouldHandoff() 而非直觉。
- 生效目录 C:\Users\Administrator\.dsh\skills\ 原缺链接并报 "skill is unknown or no longer available"；2026-11-25 用 Junction 指向仓库目录恢复，未改仓库文件、未提交、未推送；同日 cursor-model-routing、vite-build-profiler、openviking-autostart 也缺目录并建 Junction，clarify-first 的实体副本改为链接。
- 资源基址 C:\Users\Administrator\. 加相对路径 dsh\skills\session-handoff 解析到该生效目录；相对路径须按基址解析，资源按需加载，token-guard 只保留前 2500 字，按已列步骤执行而不整篇重读，.md 用文本读取器，read_image 仅支持 PNG/JPEG/WebP/GIF。
- 触发条件是 cost-meter 阈值、单步 uncachedInputTokens>10k“极高”、reasoning-watchdog 连续纯推理、步数>=150 或 uncachedInputTokens/steps>10k、用户明示交接/换会话/成本超了/接不上开新会话；上下文压力不是触发条件，1301 个历史会话中压力>60%触发 0 次、最高 51%。
- 只在步骤边界交接；commit/build/测试、截图未出或用户未确认的前端验证门、ask 等待、工具返回前禁止交接；验证门只适用于可验证 UI/页面/交互态，纯分析可交接但第 7 节须写验证状态与失败原因；一会话只交接一次，已建排程不重复，第 4 节非空即使计划已批准或实现已提交仍续链。

## 文档与调度载荷
- 下一跳计划门之前，frontmatter 必须含 approved_sha256、status:approved、human_confirmed:true；用 write 新建 D:\plan\<workspace>\HANDOFF-CHAIN-<chain_id>-hop<N>-<yyyyMMdd-HHmm>.md，不覆盖同名文件，目录不存在先建，按用户偏好优先 D:\plan\skills\，文件名含链主题/hop/时间戳，chain_id 为去空格且保留中文与字母数字的任务稳定串，首次 hop=1、读取后递增，maxHops 默认 10 取 cost-meter maxHandoffHops；hop>=maxHops 终止，若 P0/AGENTS.md 省略 maxHops 并禁末跳标记，则只用第 4 节空或第 9 节完成判定终止。
- 九节标题逐字为 交接原因与阈值证据、原始目标、已完成、未完成、关键决策与约束、文件锚点、验证状态、已知坑与禁止重做、新会话第一步；载荷只写路径、行号、命令等事实与证据，不写推理。
- 第 1 节写触发类型与 cost-meter/压力原文；第 2 节写用户逐字原话与验收口径；第 3 节每项带文件:行号或命令证据；第 4 节按优先级列未完成项；第 5 节首行写 chain_id、hop、maxHops、原始目标、完成判定，后接用户选项、P0 硬门和不可违背前提；第 6 节写已改/待改文件:行号、计划路径与 approved_sha256。
- 第 7 节写 build/test/产物证据路径、未执行原因、已通过/失败/未验证/未执行状态及失败原因，验证门只管提交/回写；第 8 节写已试错失败路径和不要重复的宽搜/整读；第 9 节先回报目标与待办、最多 3 条可执行命令、第一动作读第 5 节 chain 元信息，并在第 4 节空或 hop>=maxHops 时不排程直接报链路终止。
- 第 4 节非空且未终止时，文档写完后调用 schedule_create 排 hop+1，prompt 含 HANDOFF 绝对路径、第 9 节接续、先回报目标与待办、不重跑已完成项、文档冲突时以文档为准、chain_id/hop/max 和继续/终止条件；title 为“接续 <任务名>（成本交接·hop<N>/<M>）”，DTSTART 用 Get-Date 现算现加 10–20 秒且 TZID=Asia/Shanghai、总计≤30 秒，RRULE:FREQ=DAILY;COUNT=1，target=new_once，并记录 schedule id、投递时间、hop 与目标。

## 交接历史
- 2026-11-30：1.10M>1.00M 触发首次交接并停止；2026-12-01 Zentao 7120 hop19 151k>150k 按第 9 节第 3 步停止，无 maxHops 和末跳标记；2026-12-02 Zentao 7177 hop1 1.00M，chain_id 为“禅道7177图片查看器按钮”，hop1/10 默认 maxHops。
- 2026-12-02：稍后 151k>150k 且第 4 节非空，在步骤边界停止、写文档并排 hop22；2026-12-03 Dota2HelperGui hop6 为用户明示交接并记入专门实体；2026-12-04 物业手持 B 端相对路径线上排查 hop1 为 1.09M>1.00M，文档 D:/plan/物业手持B端/HANDOFF-CHAIN-物业手持B端相对路径线上排查-hop1-20261204-1329.md，new_once 在 13:31:04。
- 2026-12-05：基金 980092 回测面板引入 hop1 为 1.00M，带前端验证门，chain_id 为任务名、hop=1 并排 hop2；载荷 D:/plan/fund/HANDOFF-CHAIN-引入980092自由现金流指数并纳入回测面板-hop2-20261205-1353.md 记录 568 行证监会缓存检查、--check-local 通过、backtest EXIT=0 且 980092 -4.7%、HTML ALL_DATA/下拉框/九项指标、agent-browser 指标一致、剩余前端门与清理，以及不含 config/cyb.py 和 docs/backtest_validation.md 的本地提交。
- 2026-12-09：story1546 hop32 155k>150k 可在进入可验证态前交接，无 maxHops，运行 jar 不含工作区 C 端控制器，故 8080/9213 端点未加载。
- 2026-12-10：ov 记忆中文化 hop1 1.06M>1.00M、mid/10、chain_id=ov记忆中文化，翻译 234 条外部实体记忆为简体中文并写回 OpenViking；coowner-card-visibility hop1 1.01M>1.00M、mid/10且多个单步未命中>10k，chain_id=coowner-card-visibility，工作区 D:/repository/苏州市区租赁一件事H5，载荷 D:/plan/苏州市区租赁一件事H5/HANDOFF-CHAIN-coowner-card-visibility-hop1-20261210-1437.md；repair-filing-popup hop1 1.00M、mid/10，hop2 完成验证和本地提交，因未选远端保留本地提交并终止链。

## 验证与坑
- 已知坑：git-ab.mjs --fetch 无网络会失败，因此本地 ahead/behind 检查省略 --fetch；绝不用 git add -A；ALL_DATA 不是 window 全局；agent-browser select @e3 对 930955 无效，须用完整标签。
- 2026-12-09 所有 dsh-ops 凭据位置的 read/write/copy/move/replace/delete 被拒绝，不要重试或绕过；修改 DSH 权限选择器也失败。
- 2026-12-02 P0 顶层检查因无 session list/reorder 工具无法运行，UI 顺序未检查也未修改；仍用 new_once，DTSTART 用 Get-Date 加约 12 秒且在 30 秒内，session id 前缀 session-cb86a4e3。
- 2026-12-04 P0 new_once-first-in-schedule_list 以约当前+15秒的 DTSTART 13:31:04 满足；2026-12-05 hop2 schedule id 为 schedule-39ff381a-6c97-4087-8c5e-77cc391d2031，DTSTART 13:56:13（+15 秒），target=new_once，四个 prompt 条目，session id 前缀 session-17c42cf6-..，deliveredAt 13:56:21，status ended；无 session list 工具时顶层未核验，正常创建/投递即视为保证续接。
- 2026-12-09 orchestrator-gate 要求首次落盘写入前先 todo_write；该门在任何项目/工作目录的本地改动前覆盖整个项目，可能影响 D:/plan 交接 .md 和 nginx 配置编辑，列出待办后无需 build 重试 write/edit。

<!-- MEMORY_FIELDS
{
  "category": "工具",
  "name": "session_handoff",
  "source_extraction_id": "86b8487f40a248b2a96915ea7055b09e",
  "peer_id": "github.com-tyvt-skills",
  "version": 6,
  "memory_type": "entities"
}
-->