# 摘要
On 2026-12-10, after considering a global toolchain fix that would raise the wrapper timeout and add unique review-state keys or expiry under `~/.dsh`, the user selected the recommended direct call-entry path: keep machine review but use `run_plan_review.py` or `python -m src.jsonbridge` instead of `op: plan_review`, with no global toolchain or configuration changes.
# 2026-12-10 (Thursday) ChatLog:
**assistant [peer=github.com-tyvt-skills]**: 可以修，但我先 stops 探索（本会话成本已偏高，继续盲搜不划算）。基于已确认的事实给你结论和方向选择。

**能修，而且不用放弃机器审核。** 但要分清修哪一层：

- 竞态报错本身来自编排器服务端的 review state 管理（我在 orchestrator 插件 JS 里没搜到该字符串，说明在网关 Python 侧）。这解释了为什么历史上换文件名、改 frontmatter 都没用——根因不在你的调用参数。
- 触发链是老问题：包装层约 120s 硬超时 < grok 审核一份 2.5k 计划实际 ~150s → 审核被中断 → state 悬挂 → 后续送审撞上悬挂态报竞态。历史还叠过 Flash 兜底模型空返回（那次用户已改人工确认）。

有两条修复路径，代价和影响面差很多，需要你定方向：

- **改调用入口（推荐）**：机器审核照常先跑，但入口从 `op:plan_review` 换成已验证可用的直连桥接（`run_plan_review.py` / `python -m src.jsonbridge`，无 120s 限制，历史 grok 审核 27–174s 都能出 verdict）。你审完再看。不碰全局工具链、不改配置。
- **修根因（工具链侧）**：提高包装层超时上限 + 给 review state 加唯一 key/超时回收。要改 `~/.dsh` 全局插件并重启 Web 才生效，影响所有会话，风险高。

另外有个绕不开的事实：修 plan_review 通道这件事，没法再用 plan_review 来审它自己的修复计划（鸡生蛋）。所以无论哪条路，这一步的"人工确认"得由你直接给，而不是机器审。
**user [peer=github.com-tyvt-skills]**: {"answers":[{"id":"fix_path","selected":["改调用入口走直连（推荐）"]}]}


<!-- MEMORY_FIELDS
{
  "event_name": "direct_bridge_selected",
  "goal": "select direct bridge",
  "summary": "On 2026-12-10, after considering a global toolchain fix that would raise the wrapper timeout and add unique review-state keys or expiry under `~/.dsh`, the user selected the recommended direct call-entry path: keep machine review but use `run_plan_review.py` or `python -m src.jsonbridge` instead of `op: plan_review`, with no global toolchain or configuration changes.",
  "ranges": "51-52",
  "source_extraction_id": "3462ad30486f4d37a0060c33ffe39e38",
  "version": 1,
  "memory_type": "events"
}
-->