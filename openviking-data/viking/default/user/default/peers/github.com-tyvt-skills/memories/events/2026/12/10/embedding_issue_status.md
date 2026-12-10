# Summary
On 2026-12-10, the user reported recurring OpenViking embedding crashes and suspected the Ollama vector model. Verification showed that the earlier max_concurrent=2 mitigation and bge-m3-ov LiteLLM embedding config were already active, while service checks did not identify a root cause or fix.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: 我发现我的ollama的向量模型可能有问题，openving在embding的时候很容器挂了，你排查一下是不是，看看有没有什么解决方法，因为我感觉模型占用的CPU和内存并不高，有没有提升空间？
...
**user [peer=github.com-tyvt-skills]**: === ollama version ===
ollama version is 0.40.16
=== ollama list ===
NAME                ID              SIZE      MODIFIED
bge-m3-ov:latest    fe46cd7338fe    1.2 GB    5 weeks ago
bge-m3:latest       790764642607    1.2 GB    5 weeks ago
=== process ===

Name          Id    CPU
----          --    ---
ollama      6120 552.75
ollama app 13040 968.52
...
**user [peer=github.com-tyvt-skills]**: OpenViking is healthy (service initialized, storage: VikingFS)
...
**user [peer=github.com-tyvt-skills]**: <path>C:\Users\Administrator\.openviking\ov.conf</path>
<type>file</type>
<content>
1: {
2:   "server": {
3:     "host": "127.0.0.1",
4:     "port": 1933,
5:     "observability": {
6:       "usage_audit": {
7:         "enabled": true
8:       }
9:     }
10:   },
11:   "storage": {
12:     "workspace": "~/.openviking/data"
13:   },
14:   "retrieval": {
15:     "enable_intent": false,
16:     "recall_intent_timeout_s": 2.0
17:   },
18:   "embedding": {
19:     "allow_metadata_override": true,
20:     "max_concurrent": 2,
21:     "dense": {
22:       "provider": "litellm",
23:       "api_base": "http://127.0.0.1:11434",
24:       "api_key": "[REDACTED]",
25:       "model": "ollama/bge-m3-ov",
26:       "dimension": 1024
27:     }
28:   },
29:   "vlm": {
30:     "provider": "openai",
31:     "api_base": "http://127.0.0.1:3425/v1",...
...
**user [peer=github.com-tyvt-skills]**: <path>C:\Users\Administrator\.openviking\bge-m3-ov.Modelfile</path>
<type>file</type>
<content>
1: FROM bge-m3
2: PARAMETER num_ctx 8192
3: PARAMETER num_batch 1024

(End of file - total 3 lines)
</content>
...
**assistant [peer=github.com-tyvt-skills]**: Config shows `max_concurrent: 2` is already applied — so the old mitigation is in place, yet crashes persist. Let me get exact log line counts and inspect the most recent entries.

<!-- MEMORY_FIELDS
{
  "event_name": "embedding_issue_status",
  "goal": "Track unresolved embedding crashes",
  "summary": "On 2026-12-10, the user reported recurring OpenViking embedding crashes and suspected the Ollama vector model. Verification showed that the earlier max_concurrent=2 mitigation and bge-m3-ov LiteLLM embedding config were already active, while service checks did not identify a root cause or fix.",
  "ranges": "0,78-80,82,103-110,122,124",
  "source_extraction_id": "6c620cd74f3543f0a6d9ed70b4e31f06",
  "version": 1,
  "memory_type": "events"
}
-->