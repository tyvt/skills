# CendVerificationVo
`CendVerificationVo` 是 Story1546 后端 C 端产权核验结果与房源回填信息的 VO。

## 定义
- 位于 `com.zhishu.presale.leaseContract.contract.domain.cend`，文件为 `zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/domain/cend/CendVerificationVo.java`。
- 注释说明用于 C 端产权核验结果/回填信息（Story1546 3.2/3.3），产权核验通过即建档（BIZ_STATE=0），房源信息由外部 BDC 接口返回供房源页回填。
- `@author zhishu`，`@date 2026-12-09`；类实现 `Serializable`，含 `serialVersionUID = 1L`。

## 建档与房屋字段
- `leaseContractId`（Long）：建档主数据ID。
- `houseAddress`（String）：房屋坐落。
- `houseArea`（BigDecimal）：建筑面积（㎡）。
- `designPurpose`（String）：房屋用途。
- `bizState`（String）：业务状态（固定 0 待提交）。

## 产权与人员字段
- `obligeeCardType`（String）：产权证类型。
- `obligeeCardNo`（String）：产权证书编号。
- `propertyOwner`（String）：产权人姓名。
- `idType`（String）：证件类型。
- `idNumber`（String）：证件号码。

## 其他字段
- `administrativeArea`（String）：行政区域（字典值）。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "后端类",
  "name": "cend_verification_vo",
  "source_extraction_id": "ea52cbe9592749cb95a9c506d17e9373",
  "version": 1,
  "memory_type": "entities"
}
-->