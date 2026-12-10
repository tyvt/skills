# Common 网关
统一入口网关，基于 Spring Cloud Gateway（WebFlux 响应式）实现，独立部署且不依赖内部模块，仅依赖 Nacos 和 Redis。

## 技术栈
- 使用 Spring Boot 3.2.4、Spring Cloud Gateway 2023.0.1、Spring Cloud Alibaba 2023.0.1.0 和 Java 21。
- 注册中心与配置中心均为 Nacos，并配套使用 Redis。

## 启动配置
- 默认端口为 8080，服务名为 common-gateway。
- bootstrap.yml 中 Nacos discovery 与 config 的 server-addr 均为 192.168.1.110:18848，namespace 均为 zscloud，config 的 file-extension 为 yml。
- 路由规则、鉴权白名单等运行配置从 Nacos 配置中心加载，启动前需在 Nacos 准备对应 dataId。

## 功能
- 功能包括统一鉴权（AuthFilter 校验 JWT Token 并传递用户上下文）、验证码校验（CaptchaValidateFilterFactory 配合 Redis）、黑名单拦截（BlackListFilterFactory 按 IP/请求特征）、请求体缓存（CacheRequestFilterFactory，供后续过滤器重复读取）。
- 功能还包括 XSS 防护、基于 Redis 令牌桶的接口限流（RequestRateLimiter、RateLimitKeyResolver、RateLimitExceptionHandler）、版本路由（VersionFilter 支持按版本号路由/灰度）、下游服务 OpenAPI 文档聚合、网关层统一异常响应。
- 公共支撑包括网关侧响应模型、常量、登录信息与 Redis 配置；鉴权白名单通过 security.ignore 配置项维护（IgnoreProperties）。

## 路由与配置用法
- 自定义 GatewayFilterFactory 在路由配置中按类名去后缀引用，例如 CacheRequest、CaptchaValidate、BlackList。
- 示例路由 id 为 business-route，uri 为 lb://data-property，predicate 为 Path=/building/**，filters 包含 CacheRequest 与 CaptchaValidate。
- README 源文件路径为 D:\repository\苏州市房地产检测V3后端仓库\common-gateway\README.md。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "后端服务",
  "name": "common_gateway",
  "source_extraction_id": "14f926d229004d5aad44830685efbb3a",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "后端服务",
  "name": "common_gateway",
  "source_extraction_id": "14f926d229004d5aad44830685efbb3a",
  "version": 1,
  "memory_type": "entities"
}
-->