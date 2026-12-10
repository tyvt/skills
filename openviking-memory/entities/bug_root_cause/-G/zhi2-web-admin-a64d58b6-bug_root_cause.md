---
decision_id: -G/zhi2-web-admin-a64d58b6-bug_root_cause
source_repo: 苏住房G/zhi2-web-admin
commit_sha: a64d58b67719bdb21d07770236af8a0d0c201115
created: 2026-10-27
dedup_key: bug_root_cause:8e3b8a5cab11112c
memory_type: bug_root_cause
source_issue: 5758,5767
changed_files: src/views/home/index-b2.vue,src/views/home/v2/studyNav.js,tests/e2e/bug-5767-study-default-tab.spec.mjs
---

# ﻿bug 5767 【苏住房本地测试环境】首页-B端用户登录，学习园地默认显示暂无内容但实际点击每一项都有数据



根因：bug 5758 修复时 studyTab 初始值被误写成业务通知的 '0'，学习园地只有 1~5 号 Tab，
首屏请求打到 /msg/businessNotice/page，且 5 个 Tab 全不高亮，列表区渲染为「暂无内容」。

修复：新增 STUDY_DEFAULT_TAB='1' / isStudyTab()，默认 Tab 改用常量；
loadStudyList 对非法 Tab 兜底回落默认 Tab，onStudyTabChange 增加合法性校验与同值去重。
补充回归用例 tests/e2e/bug-5767-study-default-tab.spec.mjs。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->