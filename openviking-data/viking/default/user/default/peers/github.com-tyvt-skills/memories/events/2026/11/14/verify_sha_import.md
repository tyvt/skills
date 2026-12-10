
# 摘要
github.com-tyvt-skills 于 2026-11-14 验证：在 cwd 设为 `dsh/langgraph-orchestrator` 时，`from src.verify import compute_content_sha` 可成功导入（会带出 langgraph 警告但成功）。这是对门禁进行字节级自检交叉核对的正确调用方式。
# 2026-11-14（星期六）聊天记录：
**assistant [peer=github.com-tyvt-skills]**: 已确认可用的导入方式：`cd dsh/langgraph-orchestrator` 然后 `from src.verify import compute_content_sha` 可用（导入会带出 langgraph 警告但成功）。字节级自检交叉核对的正确调用是：以 `cwd = dsh/langgraph-orchestrator` 运行 python，执行 `from src.verify import compute_content_sha`。

现在我来修正计划的第 5 步（P0）和验证部分（P1-3）。我会让 pwsh 分支严格由 `tool==="pwsh"` 独占，使用清晰的早返回语义且不触碰非 pwsh 工具，去掉有歧义的“写入优先于未知”（未知一律拒绝），并固定确切的 Python 导入。


<!-- MEMORY_FIELDS
{
  "event_name": "verify_sha_import",
  "goal": "Verify Python import path",
  "summary": "github.com-tyvt-skills verified on 2026-11-14 that `from src.verify import compute_content_sha` imports successfully with cwd set to `dsh/langgraph-orchestrator` (it pulls langgraph warnings but succeeds). This is the correct invocation for byte-level selftest cross-check of the gate.",
  "ranges": "3",
  "source_extraction_id": "02aeabaeb34741a4afdef7ba6f873d05",
  "version": 1,
  "memory_type": "events"
}
-->