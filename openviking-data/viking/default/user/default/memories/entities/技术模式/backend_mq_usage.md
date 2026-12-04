# 苏住房后端 MQ 使用现状
苏住房后端仓库未使用任何外部 MQ 中间件，异步场景由进程内队列和 DB+Redis 轮询模拟。

## 现状结论
- 无 Kafka / RabbitMQ / RocketMQ / ActiveMQ / spring-cloud-stream 等外部 MQ 依赖
- 35 个 pom.xml、Java/yml/properties 注解与 broker 配置三类扫描均 0 命中
- 无现成 MQ 基础设施可复用，属于从零接入

## 队列式实现（非 MQ）
- 消息中心派发队列：UserMsgDispatchConsumerImpl、DeptMsgDispatchConsumerImpl 用 @PostConstruct 常驻线程轮询 DB+Redis 待派发消息
- 源码注释标明「单实例单进程，不可并发」，多实例需重构 DispatchState.DISPATCHING/RECOVERY 状态机
- 业务异步线程池：WorkOrderMsgAsyncConfig（队列 500）、4 个 appAnalytics 埋点（队列 12）、LogSaveUtil（队列 200）、分摊/身份识别/数据分享定时任务（队列 100/10000）
- 均为 JDK BlockingQueue + 线程池，非持久、重启即丢、仅削峰
- Redis opsForList().rightPushAll/range 只是普通 List 缓存读写，非消息队列

## 引入 MQ 代价与建议
- 代价主要在长期运维：broker 集群、磁盘规划、监控告警、扩容升级，5 套环境（local/dev/test/uat/prod）各部署
- 代码改造约 10 处进程内队列；一致性从同步变最终一致，需处理消息丢失、重复、乱序
- 建议按场景局部引入：仅迁消息中心派发 + 工单消息异步，埋点与日志保留进程内队列
- 更省方案：消息中心多实例痛点可用 DB 抢占（乐观锁/FOR UPDATE SKIP LOCKED）或 Redis Stream，成本远低于 MQ

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "backend_mq_usage",
  "source_extraction_id": "1e1bb82c3d1e4b85b94172fb94184450",
  "version": 1,
  "memory_type": "entities"
}
-->