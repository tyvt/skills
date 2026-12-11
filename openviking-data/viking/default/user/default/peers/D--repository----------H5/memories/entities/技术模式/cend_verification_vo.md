# CendVerificationVo
com.zhishu.presale.leaseContract.contract.domain.cend.CendVerificationVo 是 Story1546 3.2/3.3 的 C端产权核验结果/回填信息 VO。

## 来源与定义
- 文件：D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\contract\domain\cend\CendVerificationVo.java（共 65 行）。
- Javadoc：C端产权核验结果/回填信息(Story1546 3.2/3.3)；产权核验通过即建档(BIZ_STATE=0)；房源信息由外部 BDC 接口返回，供房源页回填；@author zhishu；@date 2026-12-09。
- 类使用 @Data，实现 Serializable，serialVersionUID = 1L；导入 io.swagger.annotations.ApiModelProperty、lombok.Data、java.io.Serializable、java.math.BigDecimal。

## 字段
- 建档与房屋：Long leaseContractId（建档主数据ID）、String houseAddress（房屋坐落）、BigDecimal houseArea（建筑面积(㎡)）、String designPurpose（房屋用途）。
- 产权与证件：String obligeeCardType（产权证类型）、String obligeeCardNo（产权证书编号）、String propertyOwner（产权人姓名）、String idType（证件类型）、String idNumber（证件号码）。
- 行政与状态：String administrativeArea（行政区域(字典值)）、String bizState（业务状态(固定0待提交)）。

## 接口标注
- 字段均带 @ApiModelProperty，value 采用括号前的中文字段说明。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "技术模式",
  "name": "cend_verification_vo",
  "source_extraction_id": "6aab201f317d4d8893bb8a4d07d15bd0",
  "version": 1,
  "memory_type": "entities"
}
-->