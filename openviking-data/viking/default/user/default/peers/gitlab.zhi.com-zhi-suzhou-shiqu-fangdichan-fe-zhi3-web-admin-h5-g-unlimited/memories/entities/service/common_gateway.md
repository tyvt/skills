# common-gateway
The common gateway is the gateway service used by the Suzhou real estate monitoring V3 local stack.

## Runtime
- On 2026-12-09, the local common-gateway instance was healthy in Nacos at 192.168.1.129:8080 under DEFAULT_GROUP@@common-gateway.
- A second common-gateway instance was healthy in Nacos at 192.168.1.134:8080 under DEFAULT_GROUP@@common-gateway.
- The gateway subscribed to Nacos configs common-gateway.yml, common-gateway-dev.yml, and common-gateway in tenant suzhou-shiqu-fangchanzonghe, group DEFAULT_GROUP, through nacos.dev.zhi.com:8848.

## Routing
- Gateway route predicates are defined with /v3.0/ prefixes.
- /v3.0/security/**, /v3.0/system/**, /v3.0/print/**, /v3.0/msg/**, /v3.0/file/**, and /v3.0/portal/** route to common-framework.
- /v3.0/flowable/** routes to common-flowable.
- /v3.0/building/**, /v3.0/company/**, /v3.0/dataProperty/**, and /v3.0/surveyingMapping/** route to data-property.
- /v3.0/external/**, /v3.0/presale/**, /v3.0/prefund/**, and /v3.0/stock/** route to zhi3-external, zhi3-presale, zhi3-prefund, and zhi3-stock respectively.

## Local Dependencies
- zhi3-prefund was healthy in Nacos at 192.168.1.129:9214 under DEFAULT_GROUP@@zhi3-prefund.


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