# 摘要
- Notes that `nginx` is not on PATH (`Get-Command nginx` returns NOT_FOUND) and is installed at `D:\nginx\nginx.exe` as v1.27.0.
- Treats the two projects' `deploy/nginx.conf` files as conf.d fragments without `http{}` wrappers, with top-level `upstream` blocks being normal.
- Avoids direct `nginx -c <Chinese path>` on Windows because Chinese paths and a missing prefix cause failure.
- Uses the verified `nginx -t` method: copy the conf to a pure-ASCII TEMP path, wrap it with an `http{}` skeleton, then run `nginx -p D:\nginx -c <wrap> -t`; both copies reported `test is successful`, fragments were generated, and the top-level include was written.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "nginx_testing",
  "source_extraction_id": "fc2a4516bbdd4beebb4baefe9428e670",
  "version": 1,
  "memory_type": "preferences"
}
-->