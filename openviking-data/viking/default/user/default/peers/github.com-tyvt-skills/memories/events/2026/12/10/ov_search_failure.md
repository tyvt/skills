
# 摘要
ov search 因 OpenViking API 上游 LiteLLM HTTP 500 错误而失败，因此 _ov_search_dup 保守地返回 False 且未阻塞写回；这并不是 zhi2-property 跳过的原因。
# 2026-12-10（星期四）聊天记录：
**user [peer=github.com-tyvt-skills]**: deadbeefdeadbeef => False
0000000000000000 => False
ffffffffffffffff => False
--- 原始 ov search 样本 ---
[stderr]
Traceback (most recent call last):
  File "<string>", line 5, in <module>
  File "D:\repository\skills\scripts\memory-pipeline\write_memory.py", line 33, in ov
    raise RuntimeError(f"ov ʧ��: {' '.join(args[:3])} :: {p.stderr[:200]}")
RuntimeError: ov ʧ��: search dedup_key:deadbeefdeadbeef --limit :: ov search dedup_key:deadbeefdeadbeef --limit 3

�q�� OpenViking API Error �����������������������������������������������������������������������������������������������r
�� [UNAVAILABLE] Upstream model service unavailable (HTTP 500): LiteLLM ��
�� embe
[exit code: 1]
**assistant [peer=github.com-tyvt-skills]**: `ov search` 失败（上游 LiteLLM HTTP 500），因此 `_ov_search_dup` 返回 False（保守策略）——这不是跳过的原因。 这 10 次跳过必定来自 `check()`. 我来检查一下 `check()` 并加上跳过原因的探查。


<!-- MEMORY_FIELDS
{
  "event_name": "ov_search_failure",
  "goal": "Diagnose dedup search failure",
  "summary": "ov search failed with an OpenViking API upstream LiteLLM HTTP 500 error, so _ov_search_dup conservatively returned False and did not block writes; this was not the cause of the zhi2-property skips.",
  "ranges": "107-111",
  "source_extraction_id": "7b2ef46722824409a94801757a22a514",
  "version": 1,
  "memory_type": "events"
}
-->