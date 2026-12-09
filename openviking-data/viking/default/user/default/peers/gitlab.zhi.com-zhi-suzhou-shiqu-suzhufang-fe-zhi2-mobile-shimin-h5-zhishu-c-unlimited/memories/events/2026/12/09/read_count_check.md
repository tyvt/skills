# Summary
On 2026-12-09, the new 苏住房C/dist build generated at 2026-12-09 09:19:31+08:00 no longer contained the "阅读次数（共阅读人数）" text, while nginx was still serving 2026-12-02 artifacts in zhi2-mobile-shimin/dist before synchronization.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: 关键：build 脚本输出目录是 `../dist`（父仓根 `苏住房C/dist`），而 nginx serving 的是 `zhi2-mobile-shimin/dist`（旧产物）。我刚才 grep 的是旧目录。先杀掉滞留 job，检查新构建产物 `苏住房C/dist`：
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: requested cancellation of job bash-b77d72f363224f2c
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房C"; cwdSource="workingDirectory"]
=== 新构建产物残留文案检查 ===
=== 新产物时间 ===
2026-12-09 09:19:31.528057000 +0800 index.html
=== 对比:nginx serving旧产物 ===
2026-12-02 18:57:36.908461300 +0800 D:/repository/苏住房C/zhi2-mobile-shimin/dist/index.html

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: 新构建产物（09:19）已无该文案，改动生效。但 nginx 指向的是 12-02 旧产物。需同步新产物到 serving 目录才能实机验证。同时查详情路由与后端状态：

<!-- MEMORY_FIELDS
{
  "event_name": "read_count_check",
  "goal": "Verify removed text",
  "summary": "On 2026-12-09, the new 苏住房C/dist build generated at 2026-12-09 09:19:31+08:00 no longer contained the \"阅读次数（共阅读人数）\" text, while nginx was still serving 2026-12-02 artifacts in zhi2-mobile-shimin/dist before synchronization.",
  "ranges": "79-84",
  "source_extraction_id": "cb37c129d22e4201a1768a606e497030",
  "version": 1,
  "memory_type": "events"
}
-->