# common-gateway（实体记录）


# common-gateway
common-gateway 是苏州房产监测 V3 本地技术栈所使用的网关服务。

## 运行时
- 2026-12-09，本地 common-gateway 实例在 Nacos 中于 192.168.1.129:8080、DEFAULT_GROUP@@common-gateway 下健康。
- 第二个 common-gateway 实例在 Nacos 中于 192.168.1.134:8080、DEFAULT_GROUP@@common-gateway 下健康。
- 该网关通过 nacos.dev.zhi.com:8848 订阅了租户 suzhou-shiqu-fangchanzonghe、组 DEFAULT_GROUP 下的 Nacos 配置 common-gateway.yml、common-gateway-dev.yml 和 common-gateway。

## 路由
- 网关路由谓词以 /v3.0/ 前缀定义。
- /v3.0/security/**、/v3.0/system/**、/v3.0/print/**、/v3.0/msg/**、/v3.0/file/** 和 /v3.0/portal/** 路由到 common-framework。
- /v3.0/flowable/** 路由到 common-flowable。
- /v3.0/building/**、/v3.0/company/**、/v3.0/dataProperty/** 和 /v3.0/surveyingMapping/** 路由到 data-property。
- /v3.0/external/**、/v3.0/presale/**、/v3.0/prefund/** 和 /v3.0/stock/** 分别路由到 zhi3-external、zhi3-presale、zhi3-prefund 和 zhi3-stock。

## 本地依赖
- zhi3-prefund 在 Nacos 中于 192.168.1.129:9214、DEFAULT_GROUP@@zhi3-prefund 下健康。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "service",
  "name": "common_gateway",
  "source_extraction_id": "e2bb7c00c65a4dae84441dfe1b6a81e2",
  "version": 1,
  "memory_type": "entities"
}
-->