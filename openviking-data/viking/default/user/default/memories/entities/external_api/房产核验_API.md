# 房产核验 API
property-verification API 是租赁流程使用的外部接口，用于验证所有权证并获取房屋和权利详情。

## 请求
- 用户提供的截图请求包含 `resourceId=3168b421da1d4bc488394cedc43c8e3e`、`username=xxx`、`propertyCertificate=20250013193`、`region=R0002`、`generateKey=7894592cb42f148a1f9f4f2ee3b8d764` 和 `searchType=cqzh`。
- V0 使用 `QSHY_URL = http://spf.szfcweb.com/fymfb/fyhy_1.ashx` 和 `shiqu.qlrUrl = http://221.224.132.158:8763/data-open-platform/serviceInterface/remoteData`。
- V1 公共工具使用 TreeMap 加 `md5(key)` 构造 `generateKey`。

## 响应
- 响应包含大写的中文字段块 `SuoYouQuanZheng` 和 `FangWu`。
- `SuoYouQuanZheng` 字段为 `SuoYouQuanZH`、`SuoYouQuanRen`、`SuoYouQuanRenZjh`、`ZuoLuo`、`QuanHao`、`FuJi` 和 `QiuHao`。
- `FangWu` 字段为 `RightsID`、`ZhuangHao`、`FaZhengMJ`、`bdcdyh`、`JieGou`、`FangHao` 和 `YongTu`。
- Park 响应数据结构在不同来源之间不一致，需要统一映射。

## 参考
- 规范化后的附件副本位于 `C:\Users\Administrator\.dsh\attachments\v1\objects\0b\0b1f93fe2765783a30f4b5b21947d52127a59082507f57369e78991cc1fcf551`。

<!-- MEMORY_FIELDS
{
  "category": "external_api",
  "name": "property_verification_api",
  "source_extraction_id": "bc1e1969e82f40d8ac13201b598fa767",
  "version": 1,
  "memory_type": "entities"
}
-->