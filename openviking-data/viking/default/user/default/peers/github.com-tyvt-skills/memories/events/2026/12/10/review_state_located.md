# 摘要
On 2026-12-10, code inspection located the orchestrator source under `dsh/langgraph-orchestrator/src/` and identified `plan_versions.py:118` as the source of `review state changed during review; retry`, an optimistic-lock check that rejects state changes during review.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: Found 2 matches

dsh\langgraph-orchestrator\src\plan_versions.py
Line 118:         raise ValueError('review state changed during review; retry')

dsh\langgraph-orchestrator\tests\test_plan_versions_p0.py
Line 302: def test_record_writes_review_state_to_global_plan_dir(tmp_path, monkeypatch):
...
**assistant [peer=github.com-tyvt-skills]**: 找到了根因代码行：`plan_versions.py:118`。我读它和它的调用方，看竞态判定到底比对了什么。
**user [peer=github.com-tyvt-skills]**: <path>D:\repository\skills\dsh\langgraph-orchestrator\src\plan_versions.py</path>
<type>file</type>
<content>
85:         for change in delta:
86:             if not isinstance(change, dict) or set(change) != {'old', 'new'}:
87:                 raise ValueError('delta items require exactly old/new')
88:             old, new = change['old'], change['new']
89:             if not isinstance(old, str) or not old or not isinstance(new, str) or text.count(old) != 1:
90:                 raise ValueError('delta old must match exactly once')
91:             text = text.replace(old, new, 1)
92:     elif base_sha or base_version is not None:
93:         raise ValueError('base fields require delta')
94:     # plan_path 契约：text 为空且无 delta 时，从 resolve_plan 解析出的 target 读文件（受全局计划目录边界+.md 约束）。
95:     # digest 一致性：直接赋 read_text 原值，不 strip 不改写；plan_sha 内 canonical_plan 已统一 CRLF/BOM→\n，
96:     # 故「文件读入」与「内联同内容」digest 必然一致，approved_sha256 版本比对不漂移。
97:     if (not isinstance(text, str) or not text.strip()) and delta is None:
98:         if target.exists() and target.is_file():
99:             # 先按字节 stat 粗筛（避免大文件整读进内存），read 后再按字符数复核上限。
100:             if target.stat().st_size > MAX_PLAN_CHARS * 4:
101:                 raise ValueError('plan exceeds review size limit; shorten before review')
102:             text = target.read_text(encoding='utf-8')
103:     if not isinstance(text, str) or not text.strip():
104:         raise ValueError('plan is empty')
105:     if len(text) > MAX_PLAN_CHARS:
106:         raise ValueError('plan exceeds review size limit;...


<!-- MEMORY_FIELDS
{
  "event_name": "review_state_located",
  "goal": "locate review race",
  "summary": "On 2026-12-10, code inspection located the orchestrator source under `dsh/langgraph-orchestrator/src/` and identified `plan_versions.py:118` as the source of `review state changed during review; retry`, an optimistic-lock check that rejects state changes during review.",
  "ranges": "89-90,105-118",
  "source_extraction_id": "3462ad30486f4d37a0060c33ffe39e38",
  "version": 1,
  "memory_type": "events"
}
-->