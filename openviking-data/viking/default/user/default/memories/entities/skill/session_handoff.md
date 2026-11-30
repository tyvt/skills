# session-handoff
DSH harness 在会话成本触顶 P0 档位时，通过 session-handoff 技能把未完成工作移交给下一会话继续执行的交接 workflow。

## 触发条件
- 会话成本触顶 P0 档位（2026-11-30 实测 1.10M > 1.00M）时触发交接并立即停手。
- 仅允许在未实施阶段交接：计划刚批准但尚未改动业务代码时视为 pre-implementation，可交接。

## 交接步骤
- 立即加载 session-handoff 技能并读取交接要求。
- 先在计划 frontmatter 回填 `approved_sha256`、`status: approved`、`human_confirmed: true`，放行下一跳的 plan gate。
- 写交接文档（如 `D:\plan\苏住房G\HANDOFF-CHAIN-bug7097-electrocar-style-hop1-20261130-1146.md`），含 chain_id/hop/maxHops、未完成清单、文件锚点、验证状态、已知坑等 9 节。
- 取当前时间戳并 schedule 下一跳（target=new_once），prompt 仅四项：文档路径＋读第 9 节＋chain 元信息＋目标。


<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "session_handoff",
  "source_extraction_id": "48c625f22b904237886b0dd465b45a5f",
  "version": 1,
  "memory_type": "entities"
}
-->