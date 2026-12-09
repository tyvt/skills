# Summary
On 2026-12-09, the zhi2-autonomy launch with namespace `wuxi-xishan-benefit` failed after Nacos login returned 403 `unknown user!`, Nacos config loads failed, and dynamic-datasource could not find a primary datasource.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
=== key markers ===
1:2026-12-09 16:35:27.520 [main] ERROR - traceId[] parentSpanId[] spanId[] - c.a.n.client.security.SecurityProxy [login,149] - login failed: {"code":403,"message":"unknown user!","header":{"header":{"Accept-Charset":"UTF-8","Connection":"keep-alive","Content-Length":"13","Content-Type":"text/html;charset=UTF-8","Date":"Wed, 09 Dec 2026 08:35:28 GMT","Keep-Alive":"timeout=60"},"originalResponseHeader":{"Connection":["keep-alive"],"Content-Length":["13"],"Content-Type":["text/html;charset=UTF-8"],"Date":["Wed, 09 Dec 2026 08:35:28 GMT"],"Keep-Alive":["timeout=60"]},"charset":"UTF-8"}}
30:2026-12-09 16:35:28.454 [main] ERROR - traceId[] parentSpanId[] spanId[] - c.a.c.n.c.NacosPropertySourceBuilder [loadNacosData,101] - get data from Nacos error,dataId:application.yml
31:com.alibaba.nacos.api.exception.NacosException: http error, code=403,msg=unknown user!,dataId=application.yml,group=DEFAULT_GROUP,tenant=wuxi-xishan-benefit
60:2026-12-09 16:35:28.461 [main] ERROR - traceId[] parentSpanId[] spanId[] - c.a.c.n.c.NacosPropertySourceBuilder [loadNacosData,101] - get data from Nacos error,dataId:shared-druid.yml
61:com.alibaba.nacos.api.exception.NacosException: http error, code=403,msg=unknown user!,dataId=shared-druid.yml,group=DEFAULT_GROUP,tenant=wuxi-xishan-benefit
90:2026-12-09 16:35:28.466 [main] ERROR - traceId[] parentSpanId[] spanId[] - c.a.c.n.c.NacosPropertySourceBuilder [loadNacosData,101] - get data from Nacos error,dataId:shared-redis.yml
91:com.alibaba.nacos.api.exception.NacosException: http error, code=403,msg=unknown user!,dataId=shared-redis.yml,group=DEFAULT_GROUP,tenant=wuxi-xishan-benefit
120:2026-12-09 16:35:28.470 [main] ERROR - traceId[] parentSpanId[] spanId[] - c.a.c.n.c.NacosPropertySourceBuilder [loadNacosData,101] - get data from Nacos error,dataId:shared-seata.yml
121:com.alibaba.nacos.api.exception.NacosException: http error, code=403,msg=unknown user!,dataId=shared-seata.yml,group=DEFAULT_GROUP,tenant=wuxi-xishan-benefit
150:2026-12-09 16:35:28.474 [main] ERROR - traceId[] parentSpanId[] spanId[] - c.a.c.n.c.NacosPropertySourceBuilder [loadNacosData,101] - get data from Nacos error,dataId:zhi2-autonomy
151:com.alibaba.nacos.api.exception.NacosException: http error, code=403,msg=unknown user!,dataId=zhi2-autonomy,group=DEFAULT_GROUP,tenant=wuxi-xishan-benefit
179:2026-12-09 16:35:28.478 [main] ERROR - traceId[] parentSpanId[] spanId[] - c.a.c.n.c.NacosPropertySourceBuilder [loadNacosData,101] - get data from Nacos error,dataId:zhi2-autonomy.yml
180:com.alibaba.nacos.api.exception.NacosException: http error, code=403,msg=unknown user!,dataId=zhi2-autonomy.yml,group=DEFAULT_GROUP,tenant=wuxi-xishan-benefit
208:2026-12-09 16:35:28.483 [main] ERROR - traceI

[...]

 nested exception is org.springframework.beans.factory.BeanCreationException: Error creating bean with name 'dataSource' defined in class path resource [com/baomidou/dynamic/datasource/spring/boot/autoconfigure/DynamicDataSourceAutoConfiguration.class]: Initialization of bean failed; nested exception is com.baomidou.dynamic.datasource.exception.CannotFindDataSourceException: dynamic-datasource can not find primary datasource
364:Error starting ApplicationContext. To display the conditions report re-run your application with 'debug' enabled.
365:2026-12-09 16:35:34.173 ERROR 18244 --- [           main] o.s.boot.SpringApplication               : Application run failed
367:org.springframework.beans.factory.UnsatisfiedDependencyException: Error creating bean with name 'sqlSessionUtil': Unsatisfied dependency expressed through field 'sqlSessionFactory'; nested exception is org.springframework.beans.factory.UnsatisfiedDependencyException: Error creating bean with name 'sqlSessionFactory' defined in class path resource [com/baomidou/mybatisplus/autoconfigure/MybatisPlusAutoConfiguration.class]: Unsatisfied dependency expressed through method 'sqlSessionFactory' parameter 0; nested exception is org.springframework.beans.factory.BeanCreationException: Error creating bean with name 'dataSource' defined in class path resource [com/baomidou/dynamic/datasource/spring/boot/autoconfigure/DynamicDataSourceAutoConfiguration.class]: Initialization of bean failed; nested exception is com.baomidou.dynamic.datasource.exception.CannotFindDataSourceException: dynamic-datasource can not find primary datasource
397:Caused by: org.springframework.beans.factory.UnsatisfiedDependencyException: Error creating bean with name 'sqlSessionFactory' defined in class path resource [com/baomidou/mybatisplus/autoconfigure/MybatisPlusAutoConfiguration.class]: Unsatisfied dependency expressed through method 'sqlSessionFactory' parameter 0; nested exception is org.springframework.beans.factory.BeanCreationException: Error creating bean with name 'dataSource' defined in class path resource [com/baomidou/dynamic/datasource/spring/boot/autoconfigure/DynamicDataSourceAutoConfiguration.class]: Initialization of bean failed; nested exception is com.baomidou.dynamic.datasource.exception.CannotFindDataSourceException: dynamic-datasource can not find primary datasource
413:Caused by: org.springframework.beans.factory.BeanCreationException: Error creating bean with name 'dataSource' defined in class path resource [com/baomidou/dynamic/datasource/spring/boot/autoconfigure/DynamicDataSourceAutoConfiguration.class]: Initialization of bean failed; nested exception is com.baomidou.dynamic.datasource.exception.CannotFindDataSourceException: dynamic-datasource can not find primary datasource
=== 9606 LISTENING ===
=== java procs ===

[exit code: 0]

(Omitted 1930 bytes. Full formatted result stored at: C:\Users\ADMINI~1\AppData\Local\Temp\dsh-spill-6CAIQG\session-74d1862fcb0e\3944b26e1b7f-ops_bash.txt. Use read with offset/limit, or grep this path to search within it.)
...
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 403 `unknown user!` 是根因——我没传 nacos 凭据，用了 bootstrap.yml 里默认的 `Nacos_qSMhGU8iktWi2TZx`（在 dev 环境无效），导致所有配置加载失败→数据源缺失。加交接文档里的正确凭据重启；redis 那套我不再碰。

<!-- MEMORY_FIELDS
{
  "event_name": "nacos_auth_failure",
  "goal": "Diagnose startup failure",
  "summary": "On 2026-12-09, the zhi2-autonomy launch with namespace `wuxi-xishan-benefit` failed after Nacos login returned 403 `unknown user!`, Nacos config loads failed, and dynamic-datasource could not find a primary datasource.",
  "ranges": "89-130,132",
  "source_extraction_id": "1642ae07611b437fa2099b306c72212e",
  "version": 1,
  "memory_type": "events"
}
-->