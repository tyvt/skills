---
decision_id: -C--c1ca8f3e-bug_fix
source_repo: 苏住房防汛C端
commit_sha: c1ca8f3eb34fbd4f4a0c75e4a7096dc913293d16
created: 2026-11-16
dedup_key: bug_fix:a39271c392b78801
memory_type: bug_fix
---

# 数智页对齐新参考稿：关键数据导航卡替换+chips对齐+E2E接口mock



- ref-assets.ts: REF_SEC1 换新稿关键数据导航卡（3,780/221,000.80/177/177,817.10）
- index.vue: chips 首项「全市数据」+行尾 more_horiz 钮；main 补 pt-16（修复64px高度差）；满意度%字符串透传
- shuzhi-visual.spec.ts: 基准页/断言随新稿更新；5个统计接口按设计稿值 route mock
- e2e 3/3 通过，默认态 main 逐像素 diff=0（390x3629, DELTA24/MAX_RATIO 0.001）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->