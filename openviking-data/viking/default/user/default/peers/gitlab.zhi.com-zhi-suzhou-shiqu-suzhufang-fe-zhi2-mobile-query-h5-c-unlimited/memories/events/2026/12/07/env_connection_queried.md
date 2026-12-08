# Summary
On 2026-12-07, the deploy panel query for 苏住房防汛C端 returned local port 8150 at http://localhost:8150/ and test port 8152 at http://localhost:8152.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: I have enough to understand the fix. Let me query the deploy panel to get the local URL for reproduction.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]
('��ѴC��', 'local', 8150, 'http://localhost:8150/', '')
('��ѴC��', 'test', 8152, 'http://localhost:8152', '')

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: Local deployment is at `http://localhost:8150/`. Let me reproduce the bug in the browser before writing the plan.

<!-- MEMORY_FIELDS
{
  "event_name": "env_connection_queried",
  "goal": "Get environment URLs",
  "summary": "On 2026-12-07, the deploy panel query for 苏住房防汛C端 returned local port 8150 at http://localhost:8150/ and test port 8152 at http://localhost:8152.",
  "ranges": "18-20",
  "source_extraction_id": "d7216ee4fbd44436ae329010ef4634cf",
  "version": 1,
  "memory_type": "events"
}
-->