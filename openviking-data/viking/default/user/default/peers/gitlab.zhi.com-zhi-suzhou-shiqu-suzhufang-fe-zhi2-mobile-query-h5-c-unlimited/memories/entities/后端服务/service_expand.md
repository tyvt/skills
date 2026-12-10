# service-expand（实体记录）
业务扩展模块后端服务，本地运行于 9610 端口，负责文章访问日志埋点。

## 接口
- POST /v2.0/article/visitLog/record：记录访问埋点。
- GET /v2.0/article/visitLog/count：查询访问数量。
- 前端 API 层请求 /article/visitLog/record 与 /article/visitLog/count，baseURL 取自构建时环境变量 VITE_APP_BASE_API。

## 注册与配置
- Nacos namespace 为 suzhou-shiqu-suzhufang-v2，分组 DEFAULT_GROUP，注册名 DEFAULT_GROUP@@service-expand。
- 已知实例：192.168.1.129:9610、192.168.1.116:9610。
- 数据源来自 dataId service-expand（无 .yml 后缀），引用 liquibase/service-expand-master.xml；shared-druid.yml 仅含连接池参数、无 url。

## 本地启动要点
- Windows 下 JVM 必须加 -Dfile.encoding=UTF-8：否则 Nacos 配置按 GBK 严格解码失败（MalformedInputException: Input length = 1），动态数据源加载 0 个并触发 CannotFindDataSourceException。
- 不能加 -Dsun.jnu.encoding=UTF-8：否则含中文的 jar 路径（如「苏住房」）经 Start-Process 传参会乱码，导致找不到 jar。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "后端服务",
  "name": "service_expand",
  "source_extraction_id": "00e0b08ff93d4d8484c0aba67ac88880",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "后端服务",
  "name": "service_expand",
  "source_extraction_id": "00e0b08ff93d4d8484c0aba67ac88880",
  "version": 1,
  "memory_type": "entities"
}
-->