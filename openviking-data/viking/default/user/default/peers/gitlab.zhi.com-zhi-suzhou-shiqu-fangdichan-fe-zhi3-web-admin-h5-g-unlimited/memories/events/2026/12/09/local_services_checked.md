# Summary
On 2026-12-09, the assistant verified that gateway PID 25652 was listening on 0.0.0.0:8080 and local backend PID 8644 was listening on 0.0.0.0:9214 and [::]:9214, and noted that the gateway must not be killed.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产监测V3"; cwdSource="workingDirectory"]
=== 8080 gateway ===
  TCP    0.0.0.0:8080           0.0.0.0:0              LISTENING       25652
  TCP    127.0.0.1:63639        127.0.0.1:8080         TIME_WAIT       0
  TCP    127.0.0.1:63640        127.0.0.1:8080         TIME_WAIT       0
  TCP    127.0.0.1:63642        127.0.0.1:8080         TIME_WAIT       0
  TCP    127.0.0.1:63643        127.0.0.1:8080         TIME_WAIT       0
=== 9214 backend ===
  TCP    0.0.0.0:9214           0.0.0.0:0              LISTENING       8644
  TCP    192.168.1.129:9214     192.168.1.10:54248     TIME_WAIT       0
  TCP    [::]:9214              [::]:0                 LISTENING       8644
=== pid 25652 ===
java.exe                     25652 Console                    1    464,324 K

[exit code: 0]
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: 事实核实完成：网关 PID 25652（8080）、本地后端 PID 8644（9214）均存活；nginx 第 34 行 `proxy_pass` 仍指向远程域名。现在执行头号待办——备份后把 `/api/v3.0/` 收敛到本地网关。

<!-- MEMORY_FIELDS
{
  "event_name": "local_services_checked",
  "goal": "Confirm services alive",
  "summary": "On 2026-12-09, the assistant verified that gateway PID 25652 was listening on 0.0.0.0:8080 and local backend PID 8644 was listening on 0.0.0.0:9214 and [::]:9214, and noted that the gateway must not be killed.",
  "ranges": "29-34,48",
  "source_extraction_id": "e1f17110175340588f294cb12badf2ff",
  "version": 1,
  "memory_type": "events"
}
-->