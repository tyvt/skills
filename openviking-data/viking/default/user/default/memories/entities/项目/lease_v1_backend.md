# 租赁一件事V1 后端 zhishu-api
租赁一件事V1 后端 zhishu-api 位于 `D:\repository\租赁一件事V1\zhishu-api`，本次探查重点是不动产/产权相关 Java 常量、接口与 VO。

## 目录与文件
- 后端根路径 `D:\repository\租赁一件事V1\zhishu-api\zhishu-api-system\src\main\java\com\zhishu`。
- 探查到 building.api.domain.vo 的 `ExternalHouseV…`、`TLpHouseVo`，building.api.domain 的 `TLpBuildland`，estate.api.domain 的 `TMfAccountVo`、`TMfMsysspecialVo`，estate.api.ksdomain 的 `OpenAccountVO`。
- external.api.estateplat 下看到 `ExternalEstatePlatService.java`、`PickUpOwnershipConstant.java`、`PickUpOwnershipDataApi.java`、`ExternalEstatePlatFallbackFactory.java`，以及 PickUpOwnershipFloorInfoApi、HouseholdInfoApi、HouseInfoApi、LogicBuildingInfoApi、MortgageInfoApi、PreRegistrationInfoApi、PropertyRightInfoApi、ResponseApi、SeizeInfoApi、SharerInfoApi 等文件。
- external.api.kunshan.ccb.bdtc、external.api.xinyi.estateplat.factory、external.api.yangzhou.bank.com 和 lease.api.constant 路径也被列出，其中包含 `RentRegexpConstant…`、`RentRegexpErrMsgCo…` 等文件。
- 用户查看 `PickUpOwnershipConstant.java` 时看到 539 行，作者注释为 liulijia，日期 2022/10/26 9:58。

## 字典常量
- 2026-12-12 用户列出的字典/常量名：businessTypes、CERT_TYPE、cyzt_lpgl_buildingProperty、cyzt_lpgl_purpose、DECORATE_TYPE、EDUCATION_C、EDUCATION_SOURCE、FIRST_PAY_METHOD、FUND_TYPE、HOSUE_STATUS、HOUSE ORIENTATION、HOUSE_ORIENTATION、HOUSE_STRUCTURE_TYPE、HOUTYPE_ROOM。
- 同批还列出 LIVE_ADDRESS_TYPE、MARTIAL_STATUS、PAYMENT_WAY、PERSON_TYPE、PLAN_PURPOSE、releaseStatus、scope_house_type、SEX、wq_presale_buildingStructure。
- `PickUpOwnershipConstant` 内部类区域包括 DYFS:11、BDCLX:28、CFLX:95、GYFS:122、QLLX:149、ZJZL:256、QSZT:313、FWJG:340、FWYT:397。
- DYFS 中 NORMAL_MORTGAGE="1"（一般抵押）、MAX_AMOUNT="2"（最高额抵押）；BDCLX 中 LAND="TD"（土地）、LAND_OR_HOUSE="TDFW"（土地、房屋）、LAND_OR_BUILDING="TDGZW"（土地、构筑物）。

## 证件类型映射
- `ZJZL` 映射：身份证 `IDENTITY_CARD="1"`、港澳台身份证 `HK_MC_TW_IDENTITY_CARD="2"`、护照 `PASSPORT="3"`、户口簿 `RESIDENCE_BOOKLET="4"`、军官证/士兵证 `OFFICIAL_CARD="5"`、组织机构代码 `ORGANIZATION_CODE="6"`。
- 同组还包括营业执照 `BUSINESS_LICENSE="7"`、统一社会信用代码 `UNIFIED_SOCIAL_CREDIT_CODE="8"`、港澳居民来往内地通行证号码 `HK_MC_TW_PASSPORT="98"`、其它 `OTHER="99"`。

## 数据模型字段
- `PickUpOwnershipHouseInfoApi` 的注释写“经过郭政林与苏总确认”，作者 liulijia，日期 2022/10/18 13:39；含 householdInfos、pickUpOwnershipMortgageInfos、floorInfos、preRegistrationInfos、sharerInfos 等列表字段，并保留 qlfqldyiq、qlffwfdcqqfsyq、qlffwfdcqdzxm、kttzdjbxx 等 Object 列表。
- `PickUpOwnershipHouseInfoApi` 的 JSON 字段包括 `ZTF_GY_QL_QLR_GX`、`QLT_QL_GJZWSYQ`、`KTT_FW_H`、`QLF_QL_DYAQ`、`KTT_FW_C`、`QLF_QL_YGDJ`、`QLF_QL_DYIQ`、`QLF_FW_FDCQ_QFSYQ`、`QLF_FW_FDCQ_DZ_XM`、`ZTT_GY_QLR`、`KTT_ZDJBXX`。
- `PickUpOwnershipPropertyRightInfoApi` 注释为“房地产权”，作者 liulijia，日期 2026/10/26 11:39；字段包括 ywh（业务号）、tdsyqr、szc（所在层）、tdsyqssj（土地使用起始日期）、ghyt、ftjzmj（分摊面积）、zcs（总层数）、fdcjyjg、fwxz、fj（附记）、zyjzmj（套内面积）、dytdmj。
- BDCDYH 出现在 `PickUpOwnershipFloorInfoApi.java:41-42`、`PickUpOwnershipHouseholdInfoApi.java:113-114`、`PickUpOwnershipLogicBuildingInfoApi.java:74-75`，均对应私有字段 `bdcdyh`。

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "lease_v1_backend",
  "source_extraction_id": "a44a39afad344478ae89d52664194464",
  "version": 1,
  "memory_type": "entities"
}
-->