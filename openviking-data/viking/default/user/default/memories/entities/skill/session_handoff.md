# Session Handoff
DSH 的 P0 工作流：成本触顶前或用户明示交接时把未完成工作落本地文档并排程新会话接续，只交接，不替新会话干活。

## 触发与边界
- 精确判定用 `handoff-policy.mjs` 的 `shouldHandoff()`，勿凭感觉；触发含 cost-meter 等效成本超阈值或单步未命中>10k「极高」、reasoning-watchdog 连续纯推理、步数>=150 或 uncachedInputTokens/steps>10k、用户明示交接/换会话/成本超了/接不上就开新的。
- 上下文压力不作触发：1301 个历史会话中压力>60% 触发 0 次（最高 51%），属死阈值。
- 只在步骤边界交接：commit/build/测试进行中、ask 等待中、工具返回前禁止；已进入可验证态时前端验证门（未出图/用户未确认）禁止，纯分析/规划/尚无生产产物不受此限但须在载荷第7节写验证状态与失败原因。
- 一会话只交接待办一次，排程已建不重复建；第4节未完成项非空且任务未完成时可继续交接，即使计划已批准、实现已提交；当前有 P0 规则/AGENTS.md 指定时不设 maxHops、禁标最后一跳，终止只看第4节清空/第9节达成。
- skill 资源基目录 `C:\Users\Administrator\.dsh\skills\session-handoff`，相对路径按基目录解析、按需加载；token-guard 截断正文只保留前2500字按已给步骤执行，不整篇重读；`.md` 用文本读取器，read_image 仅支持 PNG/JPEG/WebP/GIF。

## 流程与载荷
- 加载 session-handoff skill 读要求；下一跳计划门之前 backfill frontmatter：approved_sha256、status:approved、human_confirmed:true。
- 落盘 `D:\plan\<工作区目录名>\HANDOFF-CHAIN-<chain_id>-hop<N>-<yyyyMMdd-HHmm>.md`，用 write 新建不覆盖，目录不存在先建；chain_id 为任务名稳定串（去空格、保留中文与字母数字），首次 hop=1，后续由新会话读取并+1。
- 写 9 节固定标题：交接原因与阈值证据、原始目标、已完成、未完成、关键决策与约束、文件锚点、验证状态、已知坑与禁止重做、新会话第一步；载荷只写事实与证据，每条带路径/行号/命令。
- 第5节首行必写 chain 元信息（chain_id/hop/maxHops/原始目标/完成判定）；第7节必写验证状态（通过/失败/未验证/未执行）与失败原因，未验证通过不拒绝交接，验证门只管提交/回写。
- schedule_create 参数不得缺省：prompt 含文档路径、先回报目标与待办、文档优先、chain_id/第N跳/上限M、续链或终止条件；title 为「接续 <任务名>（成本交接·hopN/M）」；DTSTART 用 Get-Date 现算当前+10~20秒（Asia/Shanghai，≤30秒）、RRULE FREQ=DAILY COUNT=1、target=new_once。

## 交接历史
- 2026-11-30 1.10M>1.00M 立即交接停止；2026-12-01 禅道7120 hop19 151k>150k 按§9 step3 交接后停、未设 maxHops 与末跳。
- 2026-12-02 禅道7177 hop1 1.00M，chain_id=禅道7177图片查看器按钮 hop=1/10 默认 maxHops；同日另一次 151k>150k 且§4非空，步骤边界停+写文档+排 hop22。
- 2026-12-03 Dota2HelperGui hop6 用户明示「可以交接任务做」非成本触发，仍用9节文档+new_once；2026-12-04 物业手持B端相对路径线上排查 hop1 1.09M>1.00M，doc `D:/plan/物业手持B端/HANDOFF-CHAIN-物业手持B端相对路径线上排查-hop1-20261204-1329.md`，下一跳 13:31:04 target=new_once。
- 2026-12-05 引入980092自由现金流指数并纳入回测面板 hop1 1.00M（前端验证中），chain_id=同名 hop=1、hop2 已排，doc `D:\plan\fund\HANDOFF-CHAIN-引入980092自由现金流指数并纳入回测面板-hop2-20261205-1353.md`：CNI 官方568行缓存已核、--check-local通过、回测EXIT=0（980092 -4.7%）、HTML ALL_DATA/dropdown/九指标、agent-browser指标一致；前端门、仅本地提交排除 `config/cyb.py`/`docs/backtest_validation.md`、清理仍待办。

## 验证与续接记录
- 2026-12-02 P0 顶部检查无法执行（无 session-list/重排能力），UI 顺序未核未改，仍用 new_once；DTSTART 用 Get-Date +~12s（≤30s），session id 起 session-cb86a4e3。
- 2026-12-04 P0 顶部要求已满足：new_once 位列 schedule_list 首位，DTSTART 当前+15s（~13:31:04）。
- 2026-12-05 hop2：schedule-39ff381a-6c97-4087-8c5e-77cc391d2031，DTSTART 13:56:13（+15s），target=new_once，四项 prompt，session id 起 session-17c42cf6-..，deliveredAt 13:56:21，status=ended；无 session-list 工具，顶部未核，正常创建/投递 new_once 视为确保续接。
- 默认 maxHops=10 可覆盖；2026-12-05 P0 rules/hop1 提醒指定无 maxHops，终止仅看第4节空；handoff doc §5 写 maxHops=10（旧会话元信息），hop2 第4节非空且 hop<10 故继续。
- 已知坑：`git-ab.mjs --fetch` 网络不通会失败，本地查 ahead/behind 去掉 `--fetch`；提交勿 `git add -A`；`ALL_DATA` 非 `window` 全局；agent-browser `select @e3` 对 930955 不生效，需完整 label。


<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "session_handoff",
  "source_extraction_id": "1860f5207a6e42dd9e2e7f23fcb43df4",
  "version": 12,
  "memory_type": "entities"
}
-->