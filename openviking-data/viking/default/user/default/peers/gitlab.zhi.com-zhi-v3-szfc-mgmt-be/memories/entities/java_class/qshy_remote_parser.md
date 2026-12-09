# QshyRemoteResultParser
Java Spring component that parses ownership-verification remote results into QSHYResponse objects.

## Description
- Located in ZS_StockHouse_Sale/src/main/java/com/zhishusz/modules/suqian/service.
- Compatible with the standard Xiangcheng district data.list schema and the Industrial Park SuoYouQuanZheng plus FangWu schema.
- Uses a copied ObjectMapper with DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES disabled.

## Schema Detection
- parse(String resStr) rejects blank text and missing, null, or missing-node JSON roots.
- A root with non-null SuoYouQuanZheng or FangWu is parsed as YuanquObligeeResponseVo.
- Other roots are parsed as ExternalObligeeResponseVo through a TypeReference.
- Parsing exceptions are logged with the response body and rethrown as an empty-query IllegalArgumentException.

## Yuanqu Mapping
- fromYuanqu requires SuoYouQuanRen on the certificate and Bdcdyh on the house.
- It reads FaZhengMj as area, ZuoLuo as address, YongTu as land use, and Bdcdyh from FangWu.

## Standard Mapping
- fromStandard maps an ExternalHouseVo into QSHYHouse fields including Bdcdyh, Jzmj, Jzjg, Fwxz, Szc, Zcs, Zl, Zdzhqlxz, and Sjyt.
- The mapped house is attached to a QSHYResponse fwxx list before returning the result list.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "java_class",
  "name": "qshy_remote_parser",
  "source_extraction_id": "0bc042264a98472bb6f77a5d385a1ab6",
  "version": 1,
  "memory_type": "entities"
}
-->