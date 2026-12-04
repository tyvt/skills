# session-handoff
DSH harness 在会话成本触顶 P0 档位时，通过 session-handoff 技能把未完成工作移交给下一会话继续执行的交接 workflow。

## 触发条件
- 会话成本触顶 P0 档位（2026-11-30 实测 1.10M > 1.00M）时触发交接并立即停手。
- 仅允许在未实施阶段交接：计划刚批准但尚未改动业务代码时视为 pre-implementation，可交接。
- On 2026-12-01 the 禅道7120 hop19 session hit the cost ceiling at 151k>150k and triggered a P0 handoff per chain-doc section 9 step 3, stopping immediately.
- 2026-12-02 禅道7177 hop1 会话在等效成本 1.00M 触顶时触发 P0 硬交接并立即停手，chain_id=禅道7177图片查看器按钮，hop=1/10（沿用默认 maxHops，未覆盖）。
- On 2026-12-02 another session reached 151k>150k with the plan's section 4 still non-empty, so it stopped at a step boundary and handed off to hop22; the handoff document was written and the next hop was scheduled with target=new_once.
- 2026-12-03 Dota2HelperGui hop6 由用户明确同意交接（'可以交接任务做'）触发，并非成本触顶；仍按同一流程写 9 节文档并排 target=new_once 的下一跳。
- 2026-12-04 物业手持B端相对路径线上排查 hop1 会话等效成本 1.09M 超过 1.00M 档位，按 P0 硬交接并立即停手，chain_id=物业手持B端相对路径线上排查、hop=1/10；交接文档 `D:/plan/物业手持B端/HANDOFF-CHAIN-物业手持B端相对路径线上排查-hop1-20261204-1329.md`（9 节完整），下一跳 13:31:04 以 target=new_once 排程。

## 交接步骤
- 立即加载 session-handoff 技能并读取交接要求。
- 先在计划 frontmatter 回填 `approved_sha256`、`status: approved`、`human_confirmed: true`，放行下一跳的 plan gate。
- 写交接文档（如 `D:\plan\苏住房G\HANDOFF-CHAIN-bug7097-electrocar-style-hop1-20261130-1146.md`），含 chain_id/hop/maxHops、未完成清单、文件锚点、验证状态、已知坑等 9 节。
- 取当前时间戳并 schedule 下一跳（target=new_once），prompt 仅四项：文档路径＋读第 9 节＋chain 元信息＋目标。
- On 2026-12-02 the next-hop DTSTART was computed live with Get-Date (+~12s, ≤30s); the created session id began with session-cb86a4e3.
- On 2026-12-02 P0 required verifying the new handoff session was at the top of the DSH session list, but no session-list/reorder capability was available in that session, so UI ordering could not be verified or corrected; target=new_once was used as required.
- 2026-12-04 P0 置顶要求已满足：下一跳 new_once 会话确认位于 DSH 会话列表最顶部（schedule_list 第一条）；DTSTART 为当前 +15 秒（约 13:31:04 触发）。
- The skill default maxHops=10 can be overridden by the chain doc; the 禅道7120 chain explicitly sets no maxHops and does not mark a last hop.

<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "session_handoff",
  "source_extraction_id": "165b815fe2d94f8887328d896fcbed6e",
  "version": 6,
  "memory_type": "entities"
}
-->