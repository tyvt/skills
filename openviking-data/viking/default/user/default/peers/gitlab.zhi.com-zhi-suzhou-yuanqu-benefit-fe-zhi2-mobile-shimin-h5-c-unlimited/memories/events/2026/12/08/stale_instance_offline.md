# Summary
On 2026-12-08, the user said the stale `172.10.12.20` maintenance instance had been taken offline; a subsequent Nacos check showed `zhi2-autonomy` with only `192.168.1.129:9606` and `zhi2-maintenance` with only `192.168.1.129:9605`, both healthy and enabled.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 172.10.12.20我下线了
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 用户已下线 `172.10.12.20` 陈旧实例——正好命中我查明的根因。让我核实 Nacos 实例列表并重新验证 ②③。
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
=== zhi2-autonomy ===
192.168.1.129:9606 healthy=True enabled=True
=== zhi2-maintenance ===
192.168.1.129:9605 healthy=True enabled=True

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: Now only the good local instances remain. Let me reload ②③ (Y and J) multiple times to confirm the 500 errors are gone and data is stable.

<!-- MEMORY_FIELDS
{
  "event_name": "stale_instance_offline",
  "goal": "remove stale maintenance instance",
  "summary": "On 2026-12-08, the user said the stale `172.10.12.20` maintenance instance had been taken offline; a subsequent Nacos check showed `zhi2-autonomy` with only `192.168.1.129:9606` and `zhi2-maintenance` with only `192.168.1.129:9605`, both healthy and enabled.",
  "ranges": "63-66",
  "source_extraction_id": "e1f7dac799844477bb4f5221767d6ccc",
  "version": 1,
  "memory_type": "events"
}
-->