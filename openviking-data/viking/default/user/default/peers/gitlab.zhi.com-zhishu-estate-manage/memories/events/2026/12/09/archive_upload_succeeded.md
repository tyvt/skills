# Summary
On 2026-12-09 during Pipeline #25047, after a cp missing file operand error, the build script listed 26 api/server jars under target/lib, created develop-v2.6.2.tar.gz containing target/lib/ and ./bootstraps.lst, and uploaded it to devops.zhi.com with response code 0, deploymentId 1097, and size 171.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: ...apache.org/confluence/display/MAVEN/UnresolvableModelException
cp: missing file operand
Try 'cp --help' for more information.
common-flowable common-framework common-gateway data-property service-expand zhi2-autonomy zhi2-benefit-api zhi2-benefit-server zhi2-credit zhi2-evaluation zhi2-external zhi2-maintenance zhi2-property
target/lib/common-flowable.jar
target/lib/common-flowable-server.jar
target/lib/common-framework.jar
target/lib/common-framework-server.jar
target/lib/common-gateway.jar
target/lib/common-gateway-server.jar
target/lib/data-property.jar
target/lib/data-property-server.jar
target/lib/service-expand.jar
target/lib/service-expand-server.jar
target/lib/zhi2-autonomy.jar
target/lib/zhi2-autonomy-server.jar
target/lib/zhi2-benefit-api.jar
target/lib/zhi2-benefit-api-server.jar
target/lib/zhi2-benefit-server.jar
target/lib/zhi2-benefit-server-server.jar
target/lib/zhi2-credit.jar
target/lib/zhi2-credit-server.jar
target/lib/zhi2-evaluation.jar
target/lib/zhi2-evaluation-server.jar
target/lib/zhi2-external.jar
target/lib/zhi2-external-server.jar
target/lib/zhi2-maintenance.jar
target/lib/zhi2-maintenance-server.jar
target/lib/zhi2-property.jar
target/lib/zhi2-property-server.jar
---bootstraps---

---tar develop-v2.6.2.tar.gz---
target/lib/
./bootstraps.lst
--- upload develop-v2.6.2.tar.gz ---
---推送到 devops.zhi.com ---
upload zs devops result: {"code":0,"data":{"deploymentId":1097,"size":171}}
Build End.
Uploading artifacts...
Runtime platform                                    arch=amd64 os=linux pid=32713 revision=656c1943 version=16.9.0...

<!-- MEMORY_FIELDS
{
  "event_name": "archive_upload_succeeded",
  "goal": "Record devops upload",
  "summary": "On 2026-12-09 during Pipeline #25047, after a cp missing file operand error, the build script listed 26 api/server jars under target/lib, created develop-v2.6.2.tar.gz containing target/lib/ and ./bootstraps.lst, and uploaded it to devops.zhi.com with response code 0, deploymentId 1097, and size 171.",
  "ranges": "317-329",
  "source_extraction_id": "142f4d21639349729a671cd9d87e7432",
  "version": 1,
  "memory_type": "events"
}
-->