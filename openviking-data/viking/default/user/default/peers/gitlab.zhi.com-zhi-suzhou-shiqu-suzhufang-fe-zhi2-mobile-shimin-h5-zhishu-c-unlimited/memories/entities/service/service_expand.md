# service-expand（实体记录）
service-expand is a backend module under the 苏住房C repository at `D:\repository\苏住房C` that is an independent git repository with its own `.git` directory.

## Repository Structure
- service-expand is a nested independent git repository, not a plain subdirectory, of the backend root `D:\repository\苏住房C`.
- Git status and commits for service-expand must be run from inside `D:\repository\苏住房C\service-expand`; the parent shows it only as a single modified entry.
- The backend root is a multi-module checkout that also contains common-flowable, common-framework, common-gateway, common-utils, data-property, zhi2-autonomy, zhi2-benefit-api, zhi2-benefit-server, zhi2-evaluation, zhi2-external, and zhi2-property.

## Visit Log Code
- Visit-log code in service-expand lives in the `com.zhishu.article.visitLog` package under `service-expand-server/src/main/java`.
- Controller path: `service-expand-server/src/main/java/com/zhishu/article/visitLog/controller/VisitLogController.java`.
- DTO path: `service-expand-server/src/main/java/com/zhishu/article/visitLog/domain/VisitLogRecordDto.java`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited",
  "category": "service",
  "name": "service_expand",
  "source_extraction_id": "5b02ebecec834ad6b6144fd92a8918e9",
  "version": 1,
  "memory_type": "entities"
}
-->