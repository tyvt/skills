# QshyRemoteResultParser（实体记录）


# QshyRemoteResultParser
一个 Java Spring 组件，把权属核验远端结果解析为 QSHYResponse 对象。

## 描述
- 位于 ZS_StockHouse_Sale/src/main/java/com/zhishusz/modules/suqian/service。
- 兼容标准相城区 data.list schema 以及工业园区 SuoYouQuanZheng 加 FangWu schema。
- 使用复制的 ObjectMapper，并禁用 DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES。

## Schema 检测
- parse(String resStr) 拒绝空白文本以及 JSON 根节点缺失、为 null 或节点缺失的情况。
- 根节点含非 null 的 SuoYouQuanZheng 或 FangWu 时，按 YuanquObligeeResponseVo 解析。
- 其他根节点通过 TypeReference 解析为 ExternalObligeeResponseVo。
- 解析异常会连同响应体一起记录，并作为空查询的 IllegalArgumentException 重新抛出。

## 园区映射
- fromYuanqu 要求证书上有 SuoYouQuanRen、房屋上有 Bdcdyh。
- 它读取 FaZhengMj 作为面积、ZuoLuo 作为地址、YongTu 作为土地用途，并从 FangWu 读取 Bdcdyh。

## 标准映射
- fromStandard 把 ExternalHouseVo 映射为 QSHYHouse 字段，包括 Bdcdyh、Jzmj、Jzjg、Fwxz、Szc、Zcs、Zl、Zdzhqlxz 和 Sjyt。
- 映射后的房屋在返回结果列表前被附加到 QSHYResponse 的 fwxx 列表。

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