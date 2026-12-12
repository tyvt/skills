# Summary
2026-12-11 18:37 左右，原为 cend-login-realuser 链 hop26 取证而保持运行的 presale 服务（PID 34224，监听端口 9213，temurin21 JDK21 启动，jar 为后端 story1546-cend worktree 的 zhi3-presale-3.0.0-SNAPSHOT.jar）作业异常退出，退出码 1。其输出日志尾部显示 2026-12-11 18:37:05.655 请求 /v2.0/zhi3-presale/version 时发生 NoResourceFoundException（No static resource v2.0/zhi3-presale/version），由 GlobalExceptionHandler 的 handleException 处理。该退出直接影响 hop26 登录链路取证。
# 2026-12-11 (Friday) ChatLog:
**assistant [peer=D--repository----------H5]**: 后台 presale 服务 job 异常退出（exit 1）。先读其输出尾部查明原因——这直接影响 hop26 取证。
**user [peer=D--repository----------H5]**: 2026-12-11 18:37:05.655 [http-nio-9213-exec-5] INFO  o.a.c.c.C.[.[.[/] - traceId[] parentSpanId[] spanId[] - [log,173] - Initializing Spring DispatcherServlet 'dispatcherServlet'
2026-12-11 18:37:05.682 [http-nio-9213-exec-5] ERROR c.z.c.w.h.GlobalExceptionHandler - traceId[] parentSpanId[] spanId[] - [handleException,243] - 请求地址'/v2.0/zhi3-presale/version',发生系统异常.
org.springframework.web.servlet.resource.NoResourceFoundException: No static resource v2.0/zhi3-presale/version.
	at org.springframework.web.servlet.resource.ResourceHttpRequestHandler.handleRequest(ResourceHttpRequestHandler.java:585)
	at org.springframework.web.servlet.mvc.HttpRequestHandlerAdapter.handle(HttpRequestHandlerAdapter.java:52)
	at org.springframework.web.servlet.DispatcherServlet.doDispatch(DispatcherServlet.java:1089)
	at org.springframework.web.servlet.DispatcherServlet.doService(DispatcherServlet.java:979)
	at org.springframework.web.servlet.FrameworkServlet.processRequest(FrameworkServlet.java:1014)
	at org.springframework.web.servlet.FrameworkServlet.doGet(FrameworkServlet.java:903)
	at jakarta.servlet.http.HttpServlet.service(HttpServlet.java:564)
	at org.springframework.web.servlet.FrameworkServlet.service(FrameworkServlet.java:885)
	at jakarta.servlet.http.HttpServlet.service(HttpServlet.java:658)
	at org.apache.catalina.core.ApplicationFilterChain.internalDoFilter(ApplicationFilterChain.java:205)
	at org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:149)
	at org.apache.tomcat.websocket.server.WsFilter.doFilter(WsFilter.java:51)
	at org.apache.catalina.core.ApplicationFilterChain.internalDoFilter(ApplicationFilterChain.java:174)
	at org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:149)
	at org.springframework.web.filter.RequestContextFilter.doFilterInternal(RequestContextFilter.java:100)
	at org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)
	at org.apache.catalina.core.ApplicationFilterChain.internalDoFilter(ApplicationFilterChain.java:174)
	at org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:149)
	at org.springframework.web.filter.FormContentFilter.doFilterInternal(FormContentFilter.java:93)
	at org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)
	at org.apache.catalina.core.ApplicationFilterChain.internalDoFilter(ApplicationFilterChain.java:174)
	at org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:149)
	at org.springframework.web.filter.CharacterEncodingFilter.doFilterInternal(CharacterEncodingFilter.java:201)
	at org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)
	at org.apache.catalina.core.ApplicationFilterChain.internalD

[...]

tContextFilter.doFilterInternal(RequestContextFilter.java:100)
	at org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)
	at org.apache.catalina.core.ApplicationFilterChain.internalDoFilter(ApplicationFilterChain.java:174)
	at org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:149)
	at org.springframework.web.filter.FormContentFilter.doFilterInternal(FormContentFilter.java:93)
	at org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)
	at org.apache.catalina.core.ApplicationFilterChain.internalDoFilter(ApplicationFilterChain.java:174)
	at org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:149)
	at org.springframework.web.filter.CharacterEncodingFilter.doFilterInternal(CharacterEncodingFilter.java:201)
	at org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)
	at org.apache.catalina.core.ApplicationFilterChain.internalDoFilter(ApplicationFilterChain.java:174)
	at org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:149)
	at com.zhishu.common.logtrace.filter.TraceWebMvcFilter.doFilter(TraceWebMvcFilter.java:44)
	at org.apache.catalina.core.ApplicationFilterChain.internalDoFilter(ApplicationFilterChain.java:174)
	at org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:149)
	at org.apache.catalina.core.StandardWrapperValve.invoke(StandardWrapperValve.java:167)
	at org.apache.catalina.core.StandardContextValve.invoke(StandardContextValve.java:90)
	at org.apache.catalina.authenticator.AuthenticatorBase.invoke(AuthenticatorBase.java:482)
	at org.apache.catalina.core.StandardHostValve.invoke(StandardHostValve.java:115)
	at org.apache.catalina.valves.ErrorReportValve.invoke(ErrorReportValve.java:93)
	at org.apache.catalina.core.StandardEngineValve.invoke(StandardEngineValve.java:74)
	at org.apache.catalina.connector.CoyoteAdapter.service(CoyoteAdapter.java:344)
	at org.apache.coyote.http11.Http11Processor.service(Http11Processor.java:391)
	at org.apache.coyote.AbstractProcessorLight.process(AbstractProcessorLight.java:63)
	at org.apache.coyote.AbstractProtocol$ConnectionHandler.process(AbstractProtocol.java:896)
	at org.apache.tomcat.util.net.NioEndpoint$SocketProcessor.doRun(NioEndpoint.java:1744)
	at org.apache.tomcat.util.net.SocketProcessorBase.run(SocketProcessorBase.java:52)
	at org.apache.tomcat.util.threads.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1191)
	at org.apache.tomcat.util.threads.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:659)
	at org.apache.tomcat.util.threads.TaskThread$WrappingRunnable.run(TaskThread.java:63)
	at java.base/java.lang.Thread.run(Thread.java:1583)
[status: completed, exit code: 1]

(Omitted 11970 bytes. Full formatted result stored at: C:\Users\ADMINI~1\AppData\Local\Temp\dsh-spill-E61XIZ\session-a7f460bec7c1\5570d1e098f4-job_output.txt. Use read with offset/limit, or grep this path to search within it.)

<!-- MEMORY_FIELDS
{
  "event_name": "presale服务异常退出",
  "goal": "记录服务退出",
  "summary": "2026-12-11 18:37 左右，原为 cend-login-realuser 链 hop26 取证而保持运行的 presale 服务（PID 34224，监听端口 9213，temurin21 JDK21 启动，jar 为后端 story1546-cend worktree 的 zhi3-presale-3.0.0-SNAPSHOT.jar）作业异常退出，退出码 1。其输出日志尾部显示 2026-12-11 18:37:05.655 请求 /v2.0/zhi3-presale/version 时发生 NoResourceFoundException（No static resource v2.0/zhi3-presale/version），由 GlobalExceptionHandler 的 handleException 处理。该退出直接影响 hop26 登录链路取证。",
  "ranges": "21-73",
  "source_extraction_id": "04df07f5fc674e00a13723936ca741c9",
  "version": 1,
  "memory_type": "events"
}
-->