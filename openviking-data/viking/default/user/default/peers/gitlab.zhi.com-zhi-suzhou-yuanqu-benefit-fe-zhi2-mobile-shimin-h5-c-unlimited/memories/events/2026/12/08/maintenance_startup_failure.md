# Summary
On 2026-12-08, the rebuilt zhi2-maintenance server failed to start with `UnsatisfiedDependencyException` while creating `TMfAccDealDetailController` because field `tMfAccDealDetailService` could not be satisfied. The application log timestamp was 2026-12-08 14:20:37.979.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
started background job bash-65ec741c5557429d ("Verify namespace and restart maintenance")
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
128:2026-12-08 14:20:37.979 [main] ERROR - traceId[] parentSpanId[] spanId[] - o.s.boot.SpringApplication [reportFailure,821] - Application run failed
=== port 9605 ===

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 命名空间已正确显示为 `suzhou-yuanqu-benefit`。现在看启动失败原因：
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
2026-12-08 14:20:37.979 [main] ERROR - traceId[] parentSpanId[] spanId[] - o.s.boot.SpringApplication [reportFailure,821] - Application run failed
org.springframework.beans.factory.UnsatisfiedDependencyException: Error creating bean with name 'TMfAccDealDetailController': Unsatisfied dependency expressed through field 'tMfAccDealDetailService'; nested exception is
	at org.springframework.beans.factory.annotation.AutowiredAnnotationBeanPostProcessor$AutowiredFieldElement.resolveFieldValue(AutowiredAnnotationBeanPostProcessor.java:659)
	at org.springframework.beans.factory.annotation.AutowiredAnnotationBeanPostProcessor$AutowiredFieldElement.inject(AutowiredAnnotationBeanPostProcessor.java:639)
	at org.springframework.beans.factory.annotation.InjectionMetadata.inject(InjectionMetadata.java:119)
	at org.springframework.beans.factory.annotation.AutowiredAnnotationBeanPostProcessor.postProcessProperties(AutowiredAnnotationBeanPostProcessor.java:399)
	at org.springframework.beans.factory.support.AbstractAutowireCapableBeanFactory.populateBean(AbstractAutowireCapableBeanFactory.java:1431)
	at org.springframework.beans.factory.support.AbstractAutowireCapableBeanFactory.doCreateBean(AbstractAutowireCapableBeanFactory.java:619)
	at org.springframework.beans.factory.support.AbstractAutowireCapableBeanFactory.createBean(AbstractAutowireCapableBeanFactory.java:542)
	at org.springframework.beans.factory.support.AbstractBeanFactory.lambda$doGetBean$0(AbstractBeanFactory.java:335)
	at org.springframework.beans.factory.support.DefaultSingletonBeanRegistry.getSingleton(DefaultSingletonBeanRegistry.java:234)
	at org.springframework.beans.factory.support.AbstractBeanFactory.doGetBean(AbstractBeanFactory.java:333)
	at org.springframework.beans.factory.support.AbstractBeanFactory.getBean(AbstractBeanFactory.java:208)
	at org.springframework.beans.factory.support.DefaultListableBeanFactory.preInstantiateSingletons(DefaultListableBeanFactory.java:953)
	at org.springframework.context.support.AbstractApplicationContext.finishBeanFactoryInitialization(AbstractApplicationContext.java:918)
	at org.springframework.context.support.AbstractApplicationContext.refresh(AbstractApplicationContext.java:583)
	at org.springframework.boot.web.servlet.context.ServletWebServerApplicationContext.refresh(ServletWebServerApplicationContext.java:145)
	at org.springframework.boot.SpringApplication.refresh(SpringApplication.java:732)
	at org.springframework.boot.SpringApplication.refreshContext(SpringApplication.java:414)
	at org.springframework.boot.SpringApplication.run(SpringApplication.java:302)
	at org.springframework.boot.SpringApplication.run(SpringApplication.java:1303)
	at org.springframework.boot.SpringApplication.run(SpringApplication.java:1292)
	at com.zhishu.maintenance.ZhishuMaintenanceApplication.main(ZhishuMaintenanceApplication.java:18)

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "maintenance_startup_failure",
  "goal": "Record startup failure",
  "summary": "On 2026-12-08, the rebuilt zhi2-maintenance server failed to start with `UnsatisfiedDependencyException` while creating `TMfAccDealDetailController` because field `tMfAccDealDetailService` could not be satisfied. The application log timestamp was 2026-12-08 14:20:37.979.",
  "ranges": "113-141",
  "source_extraction_id": "4252a95ee8594ebfb71a4bd88c5d67a5",
  "version": 1,
  "memory_type": "events"
}
-->