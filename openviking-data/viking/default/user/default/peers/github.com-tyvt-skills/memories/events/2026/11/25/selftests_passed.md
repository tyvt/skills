
# 摘要
2026-11-25 更新了过时的自检断言—— selftest_dashboard.py 的 no-plaintext-in-state、缺失 portal/local 账号和过时的 8098 端口映射检查，以及 selftest.py 中硬编码的斜杠格式 secret_ref 路径——之后两套自检均通过（selftest.py 2/2、selftest_dashboard.py 13/13）。
# 2026-11-25（星期三）聊天记录：
**assistant [peer=github.com-tyvt-skills]**：现在按已批准的新设计更新 selftest（按 `index.html:57` 所述，state 中出现明文是有意的；过时的 portal/local + 端口断言）。
**assistant [peer=github.com-tyvt-skills]**：selftest_dashboard.py 现通过。selftest.py 在 `secret_ref_path` 上失败——它期望的是我刚修复的旧斜杠格式。我来检查其断言。
**assistant [peer=github.com-tyvt-skills]**：selftest.py 硬编码了我已修复的旧斜杠格式引用。我来检查 query_env.py 以了解 `secret_ref_path` and `password` 是如何派生的，然后再更新测试。
**assistant [peer=github.com-tyvt-skills]**：selftest.py 仅在 `secret_ref_path` 上失败，因为我把斜杠引用转换成了规范的 viking 格式。我来核对数据库中确切的新引用，然后更新测试期望。
**assistant [peer=github.com-tyvt-skills]**：引用现为规范格式。更新 selftest.py 中硬编码的期望路径以匹配。
**assistant [peer=github.com-tyvt-skills]**：两套自检均通过。我来更新待办并用新代码重启看板。


<!-- MEMORY_FIELDS
{
  "event_name": "selftests_passed",
  "goal": "Green selftests after update",
  "summary": "On 2026-11-25 the stale selftest assertions were updated — selftest_dashboard.py's no-plaintext-in-state, missing portal/local account and obsolete port 8098 mapping checks, plus selftest.py's hardcoded slash-format secret_ref paths — after which both suites passed (selftest.py 2/2 and selftest_dashboard.py 13/13).",
  "ranges": "66-80",
  "source_extraction_id": "1cd7bf829d0948d992256f29a6174125",
  "version": 1,
  "memory_type": "events"
}
-->