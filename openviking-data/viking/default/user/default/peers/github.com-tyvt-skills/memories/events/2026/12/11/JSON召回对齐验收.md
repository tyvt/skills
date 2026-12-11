# Summary
2026-12-11，四个召回锚点 data-property、delete-id、zs-table、decision-range 在 JSON find 诊断中均为 OK_NARROW，narrow_pool 约 19-30，read_ok 与 text_grep_ok 均为 true。
# 2026-12-11 (Friday) ChatLog:
**user [peer=github.com-tyvt-skills]**: {
  "anchors": [
    {
      "id": "data-property",
      "uri": "viking://user/default/memories/entities/bug_root_cause/estate-manage/data-property-2aea534b-bug_root_cause.md",
      "query": "RLockUtil �ֲ�ʽ�� ���� redisson",
      "label": "OK_NARROW",
      "reason": "anchor in bug_root_cause find pool",
      "narrow_pool": 19,
      "wide_pool": 25,
      "grep_hits": 1,
      "rank_narrow": 1,
      "rank_wide": 1,
      "stderr_narrow": null,
      "stderr_wide": null,
      "read_ok": true,
      "text_grep_ok": true
    },
    {
      "id": "delete-id",
      "uri": "viking://user/default/memories/entities/bug_root_cause/ɾ��_ID_��ƥ��.md",
      "query": "AppropriateTable planDetailId fundPlanDetailId ɾ�� null",
      "label": "OK_NARROW",
      "reason": "anchor in bug_root_cause find pool",
      "narrow_pool": 19,
      "wide_pool": 30,
      "grep_hits": 1,
      "rank_narrow": 1,
      "rank_wide": 1,
      "stderr_narrow": null,
      "stderr_wide": null,
      "read_ok": true,
      "text_grep_ok": true
    },
    {
      "id": "zs-table",
      "uri": "viking://user/default/memories/entities/bug_root_cause/-2-0/zhi2-web-admin-666278cd-bug_root_cause.md",
      "query": "zs-table fill-height ����ײ��հ�",
      "label": "OK_NARROW",
      "reason": "anchor in bug_root_cause find pool",
      "narrow_pool": 20,
      "wide_pool": 30,
      "grep_hits": 1,
      "rank_narrow": 1,
      "rank_wide": 25,
      "stderr_narrow": null,
      "stderr_wide": null,
      "read_ok": true,
      "text_grep_ok": true
    },
    {
      "id": "decision-range",
      "uri": "viking://user/default/memories/entities/bug_root_cause/-G/zhi1-web-admin-0ae4ef90-bug_root_cause.md",
      "query": "DecisionRangeTable rowSelectable ������Χ",
      "label": "OK_NARROW",
      "reason": "anchor in bug_root_cause find pool",
      "narrow_pool": 20,
      "wide_pool": 30,
      "grep_hits": 0,
      "rank_narrow": 1,
      "rank_wide": 6,
      "stderr_narrow": null,
      "stderr_wide": null,
      "read_ok": true,
      "text_grep_ok": true
    }
  ],
  "scopes": {
    "narrow": "viking://user/default/memories/entities/bug_root_cause/",
    "wide": "viking://user/default/memories/entities/"
  }
}

<!-- MEMORY_FIELDS
{
  "event_name": "JSON召回对齐验收",
  "goal": "确认召回恢复",
  "summary": "2026-12-11，四个召回锚点 data-property、delete-id、zs-table、decision-range 在 JSON find 诊断中均为 OK_NARROW，narrow_pool 约 19-30，read_ok 与 text_grep_ok 均为 true。",
  "ranges": "24-40",
  "source_extraction_id": "afa60056817a4265993edac1b932f133",
  "version": 1,
  "memory_type": "events"
}
-->