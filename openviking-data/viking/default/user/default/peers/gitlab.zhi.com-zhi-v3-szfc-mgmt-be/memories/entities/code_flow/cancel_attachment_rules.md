
# 租赁合同取消附件规则
租赁合同取消模块对 Flowable 和附件配置都使用 busCode zlhtzxaq。

## 配置
- LeaseContractCancelConstant.FLOW_BUS_CODE 为 zlhtzxaq。
- 流程使用 SYS_FLOW_CONFIG.BUS_CODE = zlhtzxaq，审批通过会把租赁合同置为 invalid。
- 附件配置对取消材料使用 T_APPENDIX_CONFIG.BUS_CODE = zlhtzxaq，配置 ID 21005，busId = 取消申请 ID。
- 注释说明流程与附件共用同一个 busCode，与备案模块 zlhtba 一致。

## 上传与绑定
- LeaseContractCancelSaveDto 说明前端通过 t_appendix 用 busCode zlhtzxaq 上传附件 ID。
- LeaseContractCancelController 说明随表单提交的附件会在保存时由服务端重新绑定到取消申请 ID。
- LeaseContractCancelServiceImpl 说明材料通过平台通用接口即时维护，采用 busCode+busId 上传绑定和 removeBatch 删除。

## 响应行为
- LeaseContractCancelPageVo 说明详情响应返回取消材料附件，busCode=zlhtzxaq，busId=申请 ID。
- LeaseContractCancelPageVo 说明列表响应返回空的附件集合。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "code_flow",
  "name": "cancel_attachment_rules",
  "source_extraction_id": "d3fd653b046c4b94896d3b12722c9030",
  "version": 1,
  "memory_type": "entities"
}
-->