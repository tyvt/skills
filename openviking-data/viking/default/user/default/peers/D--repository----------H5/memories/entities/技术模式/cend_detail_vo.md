# CendDetailVo
com.zhishu.presale.leaseContract.contract.domain.cend.CendDetailVo 是 Story1546 3.5 的 C端备案详情 VO，含 4 节点办理进度。

## 来源与定义
- 文件：D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\contract\domain\cend\CendDetailVo.java（共 80 行）。
- Javadoc：C端备案详情VO(Story1546 3.5):含办理进度节点；@author zhishu；@date 2026-12-09。
- 类使用 @Data，实现 Serializable，serialVersionUID = 1L；导入 io.swagger.annotations.ApiModelProperty、lombok.Data、java.io.Serializable、java.util.Date、java.util.List。

## 字段
- 状态与进度：Long leaseContractId（单据ID）、String bizState（业务状态）、String approveState（审核状态）、String statusLabel（状态文案:待提交/审核中/已备案/已驳回）、List<CendProgressNode> progress（办理进度(4节点)）。
- 房屋与人员：String houseAddress（房屋坐落）、String administrativeArea（行政区划）、String lessorNames（出租方姓名(脱敏)）、String lesseeNames（承租方姓名(脱敏)）。
- 日期与备案：Date signDate（合同签订日期）、Date leaseStartDate（租赁开始日期）、Date leaseEndDate（租赁结束日期）、String recordContractCode（备案编号）、String rejectReason（驳回原因）、Long sourceLeaseContractId（延续登记来源ID）。

## 接口标注
- 字段均带 @ApiModelProperty，value 采用括号前的中文字段说明。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "技术模式",
  "name": "cend_detail_vo",
  "source_extraction_id": "6aab201f317d4d8893bb8a4d07d15bd0",
  "version": 1,
  "memory_type": "entities"
}
-->