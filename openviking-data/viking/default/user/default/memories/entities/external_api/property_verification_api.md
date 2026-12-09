# Property Verification API
The property-verification API is an external interface used by the rental workflow to validate ownership certificates and retrieve house and rights details.

## Request
- The user-provided screenshot request includes `resourceId=3168b421da1d4bc488394cedc43c8e3e`, `username=xxx`, `propertyCertificate=20250013193`, `region=R0002`, `generateKey=7894592cb42f148a1f9f4f2ee3b8d764`, and `searchType=cqzh`.
- V0 uses `QSHY_URL = http://spf.szfcweb.com/fymfb/fyhy_1.ashx` and `shiqu.qlrUrl = http://221.224.132.158:8763/data-open-platform/serviceInterface/remoteData`.
- V1 common utilities build `generateKey` with TreeMap plus `md5(key)`.

## Response
- The response includes uppercase Chinese field blocks `SuoYouQuanZheng` and `FangWu`.
- `SuoYouQuanZheng` fields are `SuoYouQuanZH`, `SuoYouQuanRen`, `SuoYouQuanRenZjh`, `ZuoLuo`, `QuanHao`, `FuJi`, and `QiuHao`.
- `FangWu` fields are `RightsID`, `ZhuangHao`, `FaZhengMJ`, `bdcdyh`, `JieGou`, `FangHao`, and `YongTu`.
- Park response data structures are inconsistent across sources and need a unified mapping.

## References
- The normalized attachment copy is at `C:\Users\Administrator\.dsh\attachments\v1\objects\0b\0b1f93fe2765783a30f4b5b21947d52127a59082507f57369e78991cc1fcf551`.


<!-- MEMORY_FIELDS
{
  "category": "external_api",
  "name": "property_verification_api",
  "source_extraction_id": "bc1e1969e82f40d8ac13201b598fa767",
  "version": 1,
  "memory_type": "entities"
}
-->